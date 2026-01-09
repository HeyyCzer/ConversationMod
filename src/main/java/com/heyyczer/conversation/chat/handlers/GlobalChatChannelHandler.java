package com.heyyczer.conversation.chat.handlers;

import com.heyyczer.conversation.chat.ChatChannelHandler;
import com.heyyczer.conversation.integration.DiscordChatModIntegration;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class GlobalChatChannelHandler implements ChatChannelHandler {

    @Override
    public void handleMessage(ServerPlayer sender, Component message) {
        var players = sender.getServer().getPlayerList().getPlayers();
        for (var player : players) {
            player.sendSystemMessage(
                    Component
                            .literal("[G] ")
                            .withColor(ChatFormatting.GRAY.getColor())
                            .append(sender.getDisplayName().copy().withColor(
                                    ChatFormatting.WHITE.getColor()
                            ))
                            .append(
                                    Component.literal(": ")
                                            .withColor(ChatFormatting.GRAY.getColor())
                            )
                            .append(message.copy().withColor(ChatFormatting.GRAY.getColor()))
            );
        }
        
        // Forward to Discord if Discord Chat Mod is present
        if (DiscordChatModIntegration.isPresent()) {
            DiscordChatModIntegration.sendToDiscord(sender, message);
        }
    }

}
