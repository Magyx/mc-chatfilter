package com.magyx.chatfilter.client.config;

import com.magyx.chatfilter.ChatHiderMod;
import com.magyx.chatfilter.config.ChatFilterConfig;

import cpw.mods.fml.client.event.ConfigChangedEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;

public class ConfigChangeHandler {

    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event != null && ChatHiderMod.MODID.equals(event.modID)) {
            ChatFilterConfig.sync();
        }
    }
}
