package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class MemPercentModule extends HudModule {
    public MemPercentModule() { super("Mem %", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        Runtime rt = Runtime.getRuntime();
        long used = rt.totalMemory() - rt.freeMemory();
        long max = rt.maxMemory();
        int pct = (int) (used * 100L / max);
        panel(g, mc, "Mem " + pct + "%", pct > 90 ? 0xFFFF6480 : JarVibeClient.TEXT);
    }
}
