package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Locale;

public class SaturationModule extends HudModule {
    public SaturationModule() {
        super("Saturation", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        panel(g, mc, String.format(Locale.ROOT, "Sat %.1f", mc.player.getFoodData().getSaturationLevel()),
                JarVibeClient.TEXT);
    }
}
