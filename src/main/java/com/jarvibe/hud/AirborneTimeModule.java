package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class AirborneTimeModule extends HudModule {
    private int ticks = 0;

    public AirborneTimeModule() { super("Airborne Time", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player != null && (!mc.player.onGround())) {
            ticks++;
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        int secs = ticks / 20;
        panel(g, mc, String.format("Airborne Time %d:%02d", secs / 60, secs % 60), JarVibeClient.TEXT);
    }
}
