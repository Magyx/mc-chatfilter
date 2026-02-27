package com.magyx.chatfilter.client;

import net.minecraftforge.client.event.ClientChatReceivedEvent;

import com.magyx.chatfilter.config.ChatFilterConfig;

import cpw.mods.fml.common.eventhandler.EventPriority;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;

public class ChatMessageFilterHandler {

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onClientChatReceived(final ClientChatReceivedEvent event) {
        if (!ChatFilterConfig.enabled || event == null || event.message == null) {
            return;
        }

        final String raw = event.message.getUnformattedText();
        final String formatted = event.message.getFormattedText();

        if (ChatFilterConfig.matches(raw, formatted)) {
            event.setCanceled(true);
        }
    }
}
