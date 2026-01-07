package com.heyyczer.conversation.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;

public interface CommandHandler {

    default void removeVanillaCommand(CommandDispatcher<CommandSourceStack> dispatcher, String name) {
        var commands = dispatcher.getRoot().getChildren();
        commands.removeIf(node -> node.getName().equals(name));
    }

    void register(CommandDispatcher<CommandSourceStack> dispatcher);

    default LiteralArgumentBuilder<CommandSourceStack> buildCommand(String name) {
        return LiteralArgumentBuilder.literal(name);
    }

}
