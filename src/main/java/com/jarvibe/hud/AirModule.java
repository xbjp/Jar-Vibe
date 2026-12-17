package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class AirModule extends HudModule {
    public AirModule() {
        super("Air", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        int air = mc.player.getAirSupply();
        int bubbles = Math.round(air / 30.0F);
        if (air >= 300) {
            panel(g, mc, "Air: Full", JarVibeClient.MUTED);
        } else {
            panel(g, mc, "Air: " + bubbles + "/10", air < 60 ? 0xFF64D7FF : JarVibeClient.TEXT);
        }
    }
}
