package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class HealthPctModule extends HudModule {
    public HealthPctModule() { super("Health Percent", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int pct = (int) (mc.player.getHealth() / mc.player.getMaxHealth() * 100.0F);
        panel(g, mc, "HP " + pct + "%", pct > 50 ? 0xFFB6FF64 : (pct > 25 ? 0xFFFFD764 : 0xFFFF6480));
    }
}
