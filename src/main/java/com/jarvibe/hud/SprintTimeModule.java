package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SprintTimeModule extends HudModule {
    private int ticks = 0;

    public SprintTimeModule() { super("Sprint Time", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player != null && (mc.player.isSprinting())) {
            ticks++;
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        int secs = ticks / 20;
        panel(g, mc, String.format("Sprint Time %d:%02d", secs / 60, secs % 60), JarVibeClient.TEXT);
    }
}
