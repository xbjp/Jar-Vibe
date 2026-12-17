package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class TimeOfDayModule extends HudModule {
    public TimeOfDayModule() { super("Time of Day", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        long t = mc.level.getDayTime() % 24000L;
        int hours = (int) ((t / 1000L + 6L) % 24L);
        int mins = (int) ((t % 1000L) * 60L / 1000L);
        panel(g, mc, String.format("Time %02d:%02d", hours, mins), JarVibeClient.TEXT);
    }
}
