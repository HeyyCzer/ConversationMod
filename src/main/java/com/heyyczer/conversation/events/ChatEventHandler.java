package com.heyyczer.conversation.events;

import com.heyyczer.conversation.chat.ChatChannelManager;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.ServerChatEvent;

public class ChatEventHandler {

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onServerChat(ServerChatEvent event) {
        event.setCanceled(true);

        var sender = event.getPlayer();
        var message = event.getMessage();
        var mode = ChatChannelManager.getChannelForPlayer(sender.getUUID());

        var channelHandler = mode.getHandler();
        channelHandler.handleMessage(sender, message);
    }

}
