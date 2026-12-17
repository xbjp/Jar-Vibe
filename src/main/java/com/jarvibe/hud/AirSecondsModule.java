package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class AirSecondsModule extends HudModule {
    public AirSecondsModule() { super("Air Seconds", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int secs = mc.player.getAirSupply() / 20;
        panel(g, mc, "Air " + secs + "s", secs < 10 ? 0xFFFF6480 : 0xFF64D7FF);
    }
}
