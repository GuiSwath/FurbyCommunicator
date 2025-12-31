package com.github.guiswath.furby.sender;

import org.jetbrains.annotations.NotNull;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import java.util.Map;
import java.util.stream.IntStream;

public class FurbyAudio {

    private static final Map<Character, Double> BASE_FREQ = Map.of(
            '0', 16386.0,
            '1', 16943.0,
            'X', 17500.0,
            '3', 18057.0,
            '2', 18614.0
    );

    private static final float SAMPLE_RATE = 44100f;
    private static final int BITS = 16;
    private static final int CHANNELS = 1;
    private static final boolean SIGNED = true;
    private static final boolean BIG_ENDIAN = true;

    private static final AudioFormat FORMAT = new AudioFormat(SAMPLE_RATE, BITS, CHANNELS, SIGNED, BIG_ENDIAN);

    private static final double BASE_LEN = 0.016;
    private static final double XFADE_LEN = 0.004;
    private static final double LEAD_LEN = 0.005;
    private static final double SILENCE_BETWEEN = 0.49;

    private static final double TWO_PI = Math.PI * 2;

    public static void playCommand(int command) throws Exception {
        String[] parts = FurbyPacket.make(command).split(" ");

        SourceDataLine line = AudioSystem.getSourceDataLine(FORMAT);
        line.open(FORMAT);
        line.start();

        addSilence(line, LEAD_LEN);
        playPacket(line, parts[0]);
        addSilence(line, SILENCE_BETWEEN);
        playPacket(line, parts[1]);
        addSilence(line, LEAD_LEN);

        line.drain();
        line.stop();
        line.close();
    }

    private static void playPacket(SourceDataLine line, @NotNull String packet) {
        StringBuilder seq = new StringBuilder("X");
        for (char c : packet.replaceAll("[^0123]", "").toCharArray()) {
            seq.append(c).append("X");
        }

        char[] symbols = seq.toString().toCharArray();

        playSweep(line, SAMPLE_RATE / 2, BASE_FREQ.get(symbols[0]), LEAD_LEN);

        IntStream.range(0, symbols.length).forEach(i -> {
            double f = BASE_FREQ.get(symbols[i]);
            playTone(line, f);

            if (i < symbols.length - 1) {
                playSweep(line, f, BASE_FREQ.get(symbols[i + 1]), XFADE_LEN);
            }
        });

        playSweep(line, BASE_FREQ.get(symbols[symbols.length - 1]),
                SAMPLE_RATE / 2, LEAD_LEN);
    }

    private static void playTone(@NotNull SourceDataLine line, double freq) {
        int samples = (int) (FurbyAudio.BASE_LEN * SAMPLE_RATE);
        byte[] buffer = new byte[samples * 2];

        IntStream.range(0, samples).forEach(i -> {
            short pcm = (short) (Math.sin(TWO_PI * freq * i / SAMPLE_RATE) * Short.MAX_VALUE);
            buffer[i * 2] = (byte) (pcm >> 8);
            buffer[i * 2 + 1] = (byte) pcm;
        });

        line.write(buffer, 0, buffer.length);
    }

    private static void playSweep(@NotNull SourceDataLine line, double f1, double f2, double seconds) {
        int samples = (int) (seconds * SAMPLE_RATE);
        byte[] buffer = new byte[samples * 2];

        IntStream.range(0, samples).forEach(i -> {
            double freq = f1 + (f2 - f1) * (double) i / (samples - 1);
            short pcm = (short) (Math.sin(TWO_PI * freq * i / SAMPLE_RATE) * Short.MAX_VALUE);
            buffer[i * 2] = (byte) (pcm >> 8);
            buffer[i * 2 + 1] = (byte) pcm;
        });

        line.write(buffer, 0, buffer.length);
    }

    private static void addSilence(@NotNull SourceDataLine line, double seconds) {
        byte[] buffer = new byte[(int) (seconds * SAMPLE_RATE) * 2];
        line.write(buffer, 0, buffer.length);
    }
}
