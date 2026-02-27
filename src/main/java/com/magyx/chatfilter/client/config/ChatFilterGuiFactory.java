package com.magyx.chatfilter.client.config;

import java.util.Collections;
import java.util.Set;

import com.magyx.chatfilter.ChatHiderMod;
import com.magyx.chatfilter.config.ChatFilterConfig;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Configuration;
import cpw.mods.fml.client.IModGuiFactory;
import cpw.mods.fml.client.config.GuiConfig;

public class ChatFilterGuiFactory implements IModGuiFactory {

    @Override
    public void initialize(final Minecraft minecraftInstance) {
    }

    @Override
    public Class<? extends GuiScreen> mainConfigGuiClass() {
        return ChatFilterGui.class;
    }

    @Override
    public Set<RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return Collections.emptySet();
    }

    @Override
    public RuntimeOptionGuiHandler getHandlerFor(final RuntimeOptionCategoryElement element) {
        return null;
    }

    public static class ChatFilterGui extends GuiConfig {

        public ChatFilterGui(final GuiScreen parentScreen) {
            super(
                    parentScreen,
                    new ConfigElement(ChatFilterConfig.getConfiguration().getCategory(Configuration.CATEGORY_GENERAL))
                            .getChildElements(),
                    ChatHiderMod.MODID,
                    false,
                    false,
                    GuiConfig.getAbridgedConfigPath(ChatFilterConfig.getConfigPath()));
        }
    }
}
