package com.heyyczer.conversation.chat.handlers;

import com.heyyczer.conversation.Config;
import com.heyyczer.conversation.chat.ChatChannelHandler;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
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

            for (var player : players) {
                player.sendSystemMessage(
                        Component
                                .literal("[L] ")
                                .withColor(ChatFormatting.YELLOW.getColor())
                                .append(sender.getDisplayName().copy().withColor(
                                        ChatFormatting.WHITE.getColor()
                                ))
                                .append(
                                        Component.literal(": ")
                                                .withColor(ChatFormatting.GRAY.getColor())
                                )
                                .append(message.copy().withColor(ChatFormatting.YELLOW.getColor()))
                );
            }

            // If no players are nearby, inform the sender
            if (players.stream().allMatch(player -> player.getUUID().equals(sender.getUUID()))) {
                sender.sendSystemMessage(
                        Component.literal("No players nearby to receive your local message.")
                                .withColor(ChatFormatting.YELLOW.getColor())
                                .append(Component.literal("\nTo send to Global Chat instead, "))
                                .append(Component.literal("[Click here]").withStyle(style ->
                                        style.withClickEvent(
                                                new ClickEvent(
                                                        ClickEvent.Action.SUGGEST_COMMAND,
                                                        "/g " + message.getString()
                                                )
                                        ).withHoverEvent(
                                                new HoverEvent(
                                                        HoverEvent.Action.SHOW_TEXT,
                                                        Component.literal("Click to send this message to Global Chat")
                                                )
                                        )
                                        .withColor(ChatFormatting.GREEN.getColor())
                                ))
                );
            }
        } catch (Exception e) {
            LOGGER.error("Error while handling local chat message", e);
        }
    }

}
