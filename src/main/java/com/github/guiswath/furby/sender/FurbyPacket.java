package com.github.guiswath.furby.sender;

import org.jetbrains.annotations.NotNull;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FurbyPacket {

    private static final String[] CHECKSUMS = {
            "0000","0110","0210","0300","1023","1133","1233","1323",
            "0120","0201","0330","1021","1103","1222","1313","2021",
            "0220","0330","1000","1110","1203","1313","2000","2110",
            "0300","1011","1120","1201","1323","2011","2120","2201",

            "1033","1123","1223","1333","2033","2123","2223","2333",
            "1113","1232","1303","2031","2113","2232","2303","3012",
            "1213","1303","2010","2100","2213","2303","3033","3123",
            "1333","2001","2130","2211","2333","3022","3113","3232"
    };

    public static @NotNull String make(int command) {
        return buildPacket(command >> 5) + " " + buildPacket((command & 31) + 32);
    }

    private static @NotNull String buildPacket(int value) {
        return binToQuad("11" + to6BitBinary(value)) + "-" + CHECKSUMS[value] + "-1032";
    }

    private static @NotNull String to6BitBinary(int v) {
        return String.format("%6s", Integer.toBinaryString(v))
                .replace(' ', '0');
    }

    private static @NotNull String binToQuad(@NotNull String bin) {
        return IntStream.iterate(0, i -> i < bin.length(), i -> i + 2).mapToObj(i -> bin.substring(i, i + 2))
                .map(pair -> String.valueOf(Integer.parseInt(pair, 2))).collect(Collectors.joining());
    }
}
