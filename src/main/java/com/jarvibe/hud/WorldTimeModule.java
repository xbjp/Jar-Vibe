package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class WorldTimeModule extends HudModule {
    public WorldTimeModule() {
        super("World Time", 6, 188);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) {
            return;
        }
        long dayTime = mc.level.getDayTime();
        long day = dayTime / 24000L + 1;
        long ticks = dayTime % 24000L;
        int hours = (int) ((ticks / 1000L + 6) % 24);
        int minutes = (int) (ticks % 1000L * 60L / 1000L);
        panel(g, mc, String.format("Day %d · %02d:%02d", day, hours, minutes), JarVibeClient.TEXT);
    }
}
