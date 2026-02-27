package com.magyx.chatfilter;

import net.minecraftforge.common.MinecraftForge;

import com.magyx.chatfilter.client.ChatMessageFilterHandler;
import com.magyx.chatfilter.client.config.ConfigChangeHandler;

import cpw.mods.fml.common.FMLCommonHandler;

public class ClientProxy extends CommonProxy {

    @Override
    public void init() {
        MinecraftForge.EVENT_BUS.register(new ChatMessageFilterHandler());
        FMLCommonHandler.instance()
            .bus()
            .register(new ConfigChangeHandler());
    }
}
