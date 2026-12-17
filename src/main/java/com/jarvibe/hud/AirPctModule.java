package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class AirPctModule extends HudModule {
    public AirPctModule() { super("Air Percent", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int pct = mc.player.getAirSupply() * 100 / mc.player.getMaxAirSupply();
        panel(g, mc, "Air " + pct + "%", pct < 100 ? 0xFF64D7FF : JarVibeClient.MUTED);
    }
}
