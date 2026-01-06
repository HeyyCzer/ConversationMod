package com.heyyczer.conversation.commands;

import com.heyyczer.conversation.chat.ChatChannel;
import com.heyyczer.conversation.chat.ChatChannelManager;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.MessageArgument;
import net.minecraft.network.chat.Component;

public class GlobalChatCommand implements CommandHandler {

    @Override
    public void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var commandLogic = buildCommand();

        dispatcher.register(Commands.literal("g").redirect(commandLogic.build()));
        dispatcher.register(Commands.literal("global").redirect(commandLogic.build()));
        dispatcher.register(Commands.literal("gchat").redirect(commandLogic.build()));
    }

    @Override
    public LiteralArgumentBuilder<CommandSourceStack> buildCommand() {
        return Commands.literal("g")
                // Com mensagem: envia para o canal
                .then(Commands.argument("message", MessageArgument.message())
                        .executes(this::executeSendMessage)
                )
                // Sem mensagem: alterna para o canal global
                .executes(this::executeSwitchChannel);
    }

    private int executeSendMessage(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        var message = MessageArgument.getMessage(context, "message");
        var sender = context.getSource().getPlayerOrException();
        ChatChannel.GLOBAL.getHandler().handleMessage(sender, message);

        return Command.SINGLE_SUCCESS;
    }

    private int executeSwitchChannel(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        var source = context.getSource();
        var sender = source.getPlayerOrException();
        ChatChannelManager.setChannelForPlayer(sender.getUUID(), ChatChannel.GLOBAL);
        sender.sendSystemMessage(
                Component.literal(
                        "You have switched to Global Chat channel as your default chat channel."
                ).withColor(ChatFormatting.YELLOW.getColor())
        );
        return Command.SINGLE_SUCCESS;
    }

}
