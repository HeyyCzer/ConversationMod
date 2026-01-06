package com.heyyczer.conversation.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;

public interface CommandHandler {

    void register(CommandDispatcher<CommandSourceStack> dispatcher);

    LiteralArgumentBuilder<CommandSourceStack> buildCommand();

}
