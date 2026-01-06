package com.heyyczer.conversation.chat.handlers;

import com.heyyczer.conversation.chat.ChatChannelHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class GlobalChatChannelHandler implements ChatChannelHandler {

    @Override
    public void handleMessage(ServerPlayer sender, Component message) {
        var players = sender.getServer().getPlayerList().getPlayers();
        for (var player : players) {
            player.sendSystemMessage(
                    Component.literal("[Global] ")
                            .append(sender.getDisplayName())
                            .append(Component.literal(": "))
                            .append(message)
            );
        }
    }

}
