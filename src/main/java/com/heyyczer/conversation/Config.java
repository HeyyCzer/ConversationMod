package com.heyyczer.conversation;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
@EventBusSubscriber(modid = Conversation.MODID)
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    private static final ModConfigSpec.IntValue LOCAL_CHAT_RANGE = BUILDER
            .comment("The range (in blocks) for local chat messages.")
            .defineInRange("localChatRange", 100, 0, 10000);

    private static final ModConfigSpec.BooleanValue GLOBAL_CHAT_ENABLED = BUILDER
            .comment("Whether global chat is enabled.")
            .define("globalChatEnabled", true);

    static final ModConfigSpec SPEC = BUILDER.build();

    public static int localChatRange;
    public static boolean globalChatEnabled;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        if (event.getConfig().getSpec() != SPEC) return;

        localChatRange = LOCAL_CHAT_RANGE.get();
        globalChatEnabled = GLOBAL_CHAT_ENABLED.get();
    }
}
