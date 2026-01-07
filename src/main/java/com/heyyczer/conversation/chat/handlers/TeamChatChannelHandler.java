package com.heyyczer.conversation.chat.handlers;

import com.heyyczer.conversation.chat.ChatChannelHandler;
import dev.ftb.mods.ftbteams.api.FTBTeamsAPI;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import java.util.Objects;

public class TeamChatChannelHandler implements ChatChannelHandler {

    @Override
    public void handleMessage(ServerPlayer sender, Component message) {
        var team = FTBTeamsAPI.api().getManager().getTeamForPlayer(sender);
        if (team.isEmpty()) {
            sender.sendSystemMessage(
                    Component
                            .literal("You need to be in a team to use team chat.")
                            .withColor(ChatFormatting.RED.getColor())
            );
            return;
        }

        var players = team.get().getMembers().stream()
                .map(member -> sender.getServer().getPlayerList().getPlayer(member))
                .filter(Objects::nonNull)
                .toList();

        for (var player : players) {
            player.sendSystemMessage(
                    Component
                            .literal("[T] ")
                            .withColor(ChatFormatting.AQUA.getColor())
                            .append(sender.getDisplayName().copy().withColor(
                                    ChatFormatting.WHITE.getColor()
                            ))
                            .append(
                                    Component.literal(": ")
                                            .withColor(ChatFormatting.AQUA.getColor())
                            )
                            .append(message.copy().withColor(ChatFormatting.AQUA.getColor()))
            );
        }
    }

}
