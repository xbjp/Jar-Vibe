package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class BrightnessSettingModule extends HudModule {
    public BrightnessSettingModule() { super("Brightness", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Gamma " + (int) (mc.options.gamma().get() * 100.0D) + "%", JarVibeClient.TEXT);
    }
}
