package com.heyyczer.conversation.chat;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ChatChannelManager {

    private static final Map<UUID, ChatChannel> playerChannels = new ConcurrentHashMap<>();

    public static ChatChannel getChannelForPlayer(UUID playerUUID) {
        return playerChannels.getOrDefault(playerUUID, ChatChannel.LOCAL);
    }

    public static void setChannelForPlayer(UUID playerUUID, ChatChannel channel) {
        playerChannels.put(playerUUID, channel);
    }

}
