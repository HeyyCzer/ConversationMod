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

public class TeamChatCommand implements CommandHandler {

    @Override
    public void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(buildCommand("t"));
        dispatcher.register(buildCommand("team"));
        dispatcher.register(buildCommand("tchat"));
    }

    public LiteralArgumentBuilder<CommandSourceStack> buildCommand(String name) {
        return Commands.literal(name)
                // Com mensagem: envia para o canal
                .then(Commands.argument("message", MessageArgument.message())
                        .executes(this::executeSendMessage)
                )
                // Sem mensagem: alterna para o canal de time
                .executes(this::executeSwitchChannel);
    }

    private int executeSendMessage(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        var message = MessageArgument.getMessage(context, "message");
        var sender = context.getSource().getPlayerOrException();
        ChatChannel.TEAM.getHandler().handleMessage(sender, message);

        return Command.SINGLE_SUCCESS;
    }

    private int executeSwitchChannel(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        var source = context.getSource();
        var sender = source.getPlayerOrException();
        ChatChannelManager.setChannelForPlayer(sender.getUUID(), ChatChannel.TEAM);
        sender.sendSystemMessage(
                Component.literal(
                        "You have switched to Team Chat channel as your default chat channel."
                ).withColor(ChatFormatting.YELLOW.getColor())
        );
        return Command.SINGLE_SUCCESS;
    }

}
