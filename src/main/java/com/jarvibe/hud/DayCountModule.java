package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class DayCountModule extends HudModule {
    public DayCountModule() { super("Day Count", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        long day = mc.level.getDayTime() / 24000L + 1;
        panel(g, mc, "Day " + day, JarVibeClient.TEXT);
    }
}
