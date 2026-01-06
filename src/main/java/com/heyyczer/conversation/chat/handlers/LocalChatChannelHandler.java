package com.heyyczer.conversation.chat.handlers;

import com.heyyczer.conversation.Config;
import com.heyyczer.conversation.chat.ChatChannelHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class LocalChatChannelHandler implements ChatChannelHandler {

    @Override
    public void handleMessage(ServerPlayer sender, Component message) {
        var localChatRadius = Config.localChatRange;
        try {
            var level = sender.level();
            var location = sender.blockPosition();
            var players = level.getEntitiesOfClass(ServerPlayer.class,
                    new net.minecraft.world.phys.AABB(
                            location.getX() - localChatRadius, location.getY() - localChatRadius, location.getZ() - localChatRadius,
                            location.getX() + localChatRadius, location.getY() + localChatRadius, location.getZ() + localChatRadius
                    )
            );

            // If no players are nearby, inform the sender
            if (players.stream().allMatch(player -> player.getUUID().equals(sender.getUUID()))) {
                sender.sendSystemMessage(
                        Component.literal("No players nearby to receive your local message.")
                                .withColor(ChatFormatting.YELLOW.getColor())
                );
                return;
            }

            for (var player : players) {
                player.sendSystemMessage(
                        Component.literal("[Local] ")
                                .append(sender.getDisplayName())
                                .append(Component.literal(": "))
                                .append(message)
                );
            }
        } catch (Exception e) {
            LOGGER.error("Error while handling local chat message", e);
        }
    }

}
