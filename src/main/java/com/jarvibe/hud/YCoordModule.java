package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class YCoordModule extends HudModule {
    public YCoordModule() { super("Y Coord", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, "Y " + String.format("%.1f", mc.player.getY()), 0xFFB6FF64);
    }
}
