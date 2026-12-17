package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Locale;

public class BiomeTempModule extends HudModule {
    public BiomeTempModule() { super("Biome Temp", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) { return; }
        float temp = mc.level.getBiome(mc.player.blockPosition()).value().getBaseTemperature();
        panel(g, mc, String.format(Locale.ROOT, "Temp %.1f", temp * 100.0F), JarVibeClient.TEXT);
    }
}
