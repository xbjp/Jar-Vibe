package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class MaxFpsSettingModule extends HudModule {
    public MaxFpsSettingModule() { super("Max FPS", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Max fps " + mc.options.framerateLimit().get(), JarVibeClient.TEXT);
    }
}
