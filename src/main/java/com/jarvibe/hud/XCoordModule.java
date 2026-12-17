package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class XCoordModule extends HudModule {
    public XCoordModule() { super("X Coord", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, "X " + String.format("%.1f", mc.player.getX()), 0xFFFF6480);
    }
}
