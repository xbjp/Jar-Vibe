package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FallDistModule extends HudModule {
    public FallDistModule() { super("Fall Distance", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int blocks = (int) mc.player.fallDistance;
        panel(g, mc, "Fall " + blocks + "b", blocks > 3 ? 0xFFFF6480 : JarVibeClient.TEXT);
    }
}
