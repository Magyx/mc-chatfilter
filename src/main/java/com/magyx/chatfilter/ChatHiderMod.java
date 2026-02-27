package com.magyx.chatfilter;

import com.magyx.chatfilter.config.ChatFilterConfig;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = ChatHiderMod.MODID,
    name = ChatHiderMod.MODNAME,
    version = Tags.VERSION,
    acceptableRemoteVersions = "*",
    guiFactory = ChatHiderMod.GUI_FACTORY)
public class ChatHiderMod {

    public static final String MODID = "chatfilter";
    public static final String MODNAME = "Chat Filter";

    public static final String COMMON_PROXY = "com.magyx.chatfilter.CommonProxy";
    public static final String CLIENT_PROXY = "com.magyx.chatfilter.ClientProxy";
    public static final String GUI_FACTORY = "com.magyx.chatfilter.client.config.ChatFilterGuiFactory";

    @Mod.Instance(ChatHiderMod.MODID)
    public static ChatHiderMod instance;

    @SidedProxy(clientSide = ChatHiderMod.CLIENT_PROXY, serverSide = ChatHiderMod.COMMON_PROXY)
    public static CommonProxy proxy;

    @EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ChatFilterConfig.init(event.getSuggestedConfigurationFile());
        proxy.preInit();
    }

    @EventHandler
    public void init(final FMLInitializationEvent event) {
        proxy.init();
    }
}
