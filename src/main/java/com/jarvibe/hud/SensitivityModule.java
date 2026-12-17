package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SensitivityModule extends HudModule {
    public SensitivityModule() { super("Sensitivity", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Sens " + (int) (mc.options.sensitivity().get() * 200.0D) + "%", JarVibeClient.TEXT);
    }
}
