package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class MoonPhaseModule extends HudModule {
    public MoonPhaseModule() { super("Moon Phase", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        String[] phases = {"Full", "Waning Gibbous", "Last Quarter", "Waning Crescent",
                "New", "Waxing Crescent", "First Quarter", "Waxing Gibbous"};
        int phase = (int) ((mc.level.getDayTime() / 24000L) % 8L);
        panel(g, mc, "Moon: " + phases[phase], JarVibeClient.TEXT);
    }
}
