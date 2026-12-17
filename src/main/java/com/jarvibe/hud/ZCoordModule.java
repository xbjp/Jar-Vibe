package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ZCoordModule extends HudModule {
    public ZCoordModule() { super("Z Coord", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, "Z " + String.format("%.1f", mc.player.getZ()), 0xFF64D7FF);
    }
}
