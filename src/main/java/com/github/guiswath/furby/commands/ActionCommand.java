package com.github.guiswath.furby.commands;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum ActionCommand {

    ACTION_SLEEP(862, "Sleep"),
    ACTION_LAUGH(863, "Laugh"),
    ACTION_BURP(864, "Burp"),
    ACTION_FART(865, "Fart"),
    ACTION_PURR(866, "Purr"),
    ACTION_SNEEZE(867, "Sneeze"),
    ACTION_SING(868, "Sing"),
    ACTION_TALK(869, "Talk"),

    ACTION_HYPNOTIZE(820, "Hypnotize for 1 minute");

    private final int code;
    private final String description;

    ActionCommand(int code, String description) {
        this.code = code;
        this.description = description;
    }

}
