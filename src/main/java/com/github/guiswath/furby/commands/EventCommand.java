package com.github.guiswath.furby.commands;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum EventCommand {

    EVENT_BORED_SLEEPY(700, "I'm bored / sleepy"),
    EVENT_BURP(701, "Burp"),
    EVENT_CHEW(702, "Chew-chew"),
    EVENT_TOUCHED_HEAD_SIDE(703, "Touched head or side"),
    EVENT_FART(704, "Fart"),
    EVENT_WAKE_UP(705, "I woke up"),
    EVENT_IDLE_706(706, "Idle / ping"),
    EVENT_IDLE_707(707, "Idle / ping"),
    EVENT_IDLE_708(708, "Idle song"),
    EVENT_IDLE_709(709, "Idle song"),
    EVENT_HAPPY(710, "Me happy"),
    EVENT_COUGH(711, "Cough"),
    EVENT_HUNGRY(712, "Me hungry"),
    EVENT_TUMMY_TOUCH(713, "Touched tummy"),
    EVENT_DISLIKE_1(714, "Dislike"),
    EVENT_DISLIKE_2(715, "Dislike"),
    EVENT_HAPPY_TOUCH(716, "Happy when touched"),
    EVENT_SNEEZE(717, "Achoo"),
    EVENT_YAWN(718, "Yawn"),
    EVENT_WHISPER(719, "Whisper"),
    EVENT_DISLIKE_3(720, "Dislike"),

    EVENT_HANDSHAKE_706(721, "Handshake response 706"),
    EVENT_HANDSHAKE_707(722, "Handshake response 707"),
    EVENT_HANDSHAKE_708(723, "Handshake response 708"),
    EVENT_HANDSHAKE_709(724, "Handshake response 709");

    private final int code;
    private final String description;

    EventCommand(int code, String description) {
        this.code = code;
        this.description = description;
    }
}
