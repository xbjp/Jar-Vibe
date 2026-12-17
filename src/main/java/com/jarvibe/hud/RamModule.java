package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class RamModule extends HudModule {
    public RamModule() {
        super("RAM", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        Runtime rt = Runtime.getRuntime();
        long usedMb = (rt.totalMemory() - rt.freeMemory()) / (1024L * 1024L);
        long maxMb = rt.maxMemory() / (1024L * 1024L);
        panel(g, mc, "RAM " + usedMb + "/" + maxMb + "MB", JarVibeClient.TEXT);
    }
}
