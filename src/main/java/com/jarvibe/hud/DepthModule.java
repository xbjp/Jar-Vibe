package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class DepthModule extends HudModule {
    public DepthModule() { super("Depth", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int depth = 63 - (int) mc.player.getY();
        panel(g, mc, depth > 0 ? depth + "m below sea" : depth + "m vs sea", 0xFF8A857C);
    }
}
