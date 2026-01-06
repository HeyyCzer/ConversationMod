package com.heyyczer.conversation.events;

import com.heyyczer.conversation.chat.handlers.GlobalChatChannelHandler;
import com.heyyczer.conversation.commands.GlobalChatCommand;
import com.heyyczer.conversation.commands.LocalChatCommand;
import com.heyyczer.conversation.commands.TeamChatCommand;
import com.heyyczer.conversation.commands.TellCommand;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public class CommandEventHandler {

    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        var dispatcher = event.getDispatcher();

        new TellCommand().register(dispatcher);
        new LocalChatCommand().register(dispatcher);
        new GlobalChatCommand().register(dispatcher);
        new TeamChatCommand().register(dispatcher);
    }

}
