package com.github.guiswath.furby;

import com.github.guiswath.furby.commands.ActionCommand;
import com.github.guiswath.furby.commands.EventCommand;
import com.github.guiswath.furby.commands.FoodCommand;
import com.github.guiswath.furby.commands.PersonalityCommand;
import com.github.guiswath.furby.sender.FurbyAudio;
import lombok.SneakyThrows;
import org.jetbrains.annotations.NotNull;

public class FurbyCommunicator {

    @SneakyThrows
    public static void sendEventCommand(@NotNull EventCommand eventCommand) {
        FurbyAudio.playCommand(eventCommand.getCode());
    }

    @SneakyThrows
    public static void sendFoodCommand(@NotNull FoodCommand foodCommand) {
        FurbyAudio.playCommand(foodCommand.getCode());
    }

    @SneakyThrows
    public static void sendActionCommand(@NotNull ActionCommand actionCommand) {
        FurbyAudio.playCommand(actionCommand.getCode());
    }

    @SneakyThrows
    public static void sendPersonalityCommand(@NotNull PersonalityCommand personalityCommand) {
        FurbyAudio.playCommand(personalityCommand.getCode());
    }
}
