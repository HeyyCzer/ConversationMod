package com.heyyczer.conversation.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.MessageArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class TellCommand implements CommandHandler {

    @Override
    public void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var commandLogic = buildCommand();

        dispatcher.register(Commands.literal("tell").redirect(commandLogic.build()));
        dispatcher.register(Commands.literal("w").redirect(commandLogic.build()));
    }

    @Override
    public LiteralArgumentBuilder<CommandSourceStack> buildCommand() {
        // Executar comando
        return Commands.literal("tell")
                .then(Commands.argument("player", EntityArgument.player())
                        .then(Commands.argument("message", MessageArgument.message())
                                .executes(this::executeTell)
                        )
                );
    }

    private int executeTell(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        var source = context.getSource();
        var sender = source.getPlayerOrException();
        var target = EntityArgument.getPlayer(context, "player");
        var message = MessageArgument.getMessage(context, "message");

        var senderMessage = Component.literal("You -> " + target.getName().getString() + ": ").append(message);
        var targetMessage = Component.literal(sender.getName().getString() + " -> You: ").append(message);

        sender.sendSystemMessage(senderMessage);
        target.sendSystemMessage(targetMessage);

        return Command.SINGLE_SUCCESS;
    }

}
