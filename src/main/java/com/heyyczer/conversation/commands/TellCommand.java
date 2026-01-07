package com.heyyczer.conversation.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.MessageArgument;
import net.minecraft.network.chat.Component;

public class TellCommand implements CommandHandler {

    @Override
    public void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        removeVanillaCommand(dispatcher, "tell");
        removeVanillaCommand(dispatcher, "msg");

        dispatcher.register(buildCommand("tell"));
        dispatcher.register(buildCommand("w"));
        dispatcher.register(buildCommand("msg"));
    }

    public LiteralArgumentBuilder<CommandSourceStack> buildCommand(String name) {
        // Executar comando
        return Commands.literal(name)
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
        var message = MessageArgument.getMessage(context, "message")
                .copy()
                .withColor(ChatFormatting.GRAY.getColor());

        var prefix = Component.literal("§d[✉] §f");
        var senderMessage = prefix.copy()
                .append("You §d→ §f")
                .append(target.getDisplayName().copy().withColor(ChatFormatting.WHITE.getColor()))
                .append("§7: ")
                .append(message);
        var targetMessage = prefix.copy()
                .append(sender.getDisplayName().copy().withColor(ChatFormatting.WHITE.getColor()))
                .append(" §d→ §fYou§7: ")
                .append(message);

        sender.sendSystemMessage(senderMessage);
        target.sendSystemMessage(targetMessage);

        target.playNotifySound(
                net.minecraft.sounds.SoundEvents.EXPERIENCE_ORB_PICKUP,  // Som
                net.minecraft.sounds.SoundSource.PLAYERS,                // Categoria
                0.5f,                                                     // Volume
                1.0f                                                      // Pitch (tom)
        );

        return Command.SINGLE_SUCCESS;
    }

}
