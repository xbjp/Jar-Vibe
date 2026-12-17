package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class RegionCoordsModule extends HudModule {
    public RegionCoordsModule() { super("Region Coords", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int rx = (int) mc.player.getX() >> 9;
        int rz = (int) mc.player.getZ() >> 9;
        panel(g, mc, "Region " + rx + ", " + rz, JarVibeClient.TEXT);
    }
}
