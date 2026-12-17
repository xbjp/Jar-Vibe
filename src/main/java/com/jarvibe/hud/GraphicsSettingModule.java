package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class GraphicsSettingModule extends HudModule {
    public GraphicsSettingModule() { super("Graphics", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Graphics: " + mc.options.graphicsPreset().get().name().toLowerCase(), JarVibeClient.TEXT);
    }
}
