package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class DayNumberModule extends HudModule {
    public DayNumberModule() { super("Day Number", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        long day = mc.level.getDayTime() / 24000L + 1L;
        panel(g, mc, "Day " + day, JarVibeClient.TEXT);
    }
}
