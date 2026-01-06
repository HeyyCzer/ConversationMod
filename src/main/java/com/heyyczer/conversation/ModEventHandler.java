package com.heyyczer.conversation;

import lombok.NoArgsConstructor;
import net.neoforged.neoforge.common.NeoForge;

@NoArgsConstructor
public class ModEventHandler {

    public void registerEvents() {
        NeoForge.EVENT_BUS.register(new com.heyyczer.conversation.events.ChatEventHandler());
        NeoForge.EVENT_BUS.register(new com.heyyczer.conversation.events.CommandEventHandler());
    }

}
