package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Locale;

public class HealthModule extends HudModule {
    public HealthModule() {
        super("Health", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        float health = mc.player.getHealth();
        float max = mc.player.getMaxHealth();
        int color = health / max > 0.5F ? JarVibeClient.TEXT
                : (health / max > 0.25F ? 0xFFFFD764 : 0xFFFF6480);
        panel(g, mc, String.format(Locale.ROOT, "HP %.1f / %.1f", health, max), color);
    }
}
