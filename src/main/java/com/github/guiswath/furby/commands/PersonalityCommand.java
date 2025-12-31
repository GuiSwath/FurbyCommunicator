package com.github.guiswath.furby.commands;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum PersonalityCommand {

    PERSONALITY_NONE(900, "No personality"),
    PERSONALITY_PRINCESS(901, "Princess"),
    PERSONALITY_DIVA(902, "Diva"),
    PERSONALITY_WARRIOR(903, "Warrior"),
    PERSONALITY_JOKER(904, "Joker"),
    PERSONALITY_GOSSIP(905, "Gossip Queen"),
    PERSONALITY_SNUGGLEBY(906, "SNUGGLEBY"),
    PERSONALITY_SASSBY(907, "SASSBY"),
    PERSONALITY_SCOFFBY(908, "SCOFFBY"),
    PERSONALITY_CHUCKLEBY(909, "CHUCKLEBY"),
    PERSONALITY_GASSBY(910, "GASSBY"),
    PERSONALITY_LATEBY(911, "LATEBY");

    private final int code;
    private final String description;

    PersonalityCommand(int code, String description) {
        this.code = code;
        this.description = description;
    }
}
