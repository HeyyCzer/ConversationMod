package com.heyyczer.conversation.chat;

import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.slf4j.Logger;

public interface ChatChannelHandler {

    Logger LOGGER = LogUtils.getLogger();

    void handleMessage(ServerPlayer sender, Component message);

}
