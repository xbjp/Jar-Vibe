package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class MaxHealthModule extends HudModule {
    public MaxHealthModule() { super("Max Health", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, "Max HP " + String.format("%.0f", mc.player.getMaxHealth()), JarVibeClient.TEXT);
    }
}
