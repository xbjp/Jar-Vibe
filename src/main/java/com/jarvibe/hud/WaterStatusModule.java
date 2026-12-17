package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class WaterStatusModule extends HudModule {
    public WaterStatusModule() { super("Water Status", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        String status = mc.player.isInWater() ? "IN WATER" : (mc.player.isInWaterOrRain() ? "WET" : "DRY");
        panel(g, mc, status, mc.player.isInWater() ? 0xFF64D7FF : JarVibeClient.MUTED);
    }
}
