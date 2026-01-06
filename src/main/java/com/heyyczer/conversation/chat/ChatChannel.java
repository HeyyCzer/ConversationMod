package com.heyyczer.conversation.chat;

import com.heyyczer.conversation.chat.handlers.GlobalChatChannelHandler;
import com.heyyczer.conversation.chat.handlers.LocalChatChannelHandler;
import com.heyyczer.conversation.chat.handlers.TeamChatChannelHandler;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ChatChannel {

    LOCAL("Local", new LocalChatChannelHandler()),
    GLOBAL("Global", new GlobalChatChannelHandler()),
    TEAM("Team", new TeamChatChannelHandler()),
    ;

    private final String displayName;
    private final ChatChannelHandler handler;

}
