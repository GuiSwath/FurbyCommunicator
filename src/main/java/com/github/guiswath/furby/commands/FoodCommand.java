package com.github.guiswath.furby.commands;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum FoodCommand {

    FOOD_TASTY_GENERIC(350, "food, tasty (\"mmm, yum\")"),
    FOOD_TASTY_SMALL(352, "Any small eatable tasty stuff (like peanut)"),
    FOOD_TASTY_SOFT_BIG(353, "Any bigger soft eatable tasty stuff (like banana)"),
    FOOD_TASTY_SUCKABLE(354, "Any suckable tasty stuff (like oysters, spaghetti)"),
    FOOD_TASTY_DRINKABLE(355, "Any drinkable tasty stuff"),
    FOOD_NOT_TASTY_HARD(356, "Any hard eatable but not tasty stuff (like chicken bone)"),

    FOOD_NOT_TASTY_SMALL(358, "Any small not tasty stuff (like pepperoni)"),
    FOOD_NOT_TASTY_SOFT_BIG(359, "Any bigger soft not tasty stuff (like asparagus)"),
    FOOD_NOT_TASTY_SUCKABLE(360, "Any suckable not tasty stuff"),

    FOOD_NON_EATABLE(417, "Any non-eatable stuff (toilet paper, pillow, etc)");

    private final int code;
    private final String description;

    FoodCommand(int code, String description) {
        this.code = code;
        this.description = description;
    }
}
