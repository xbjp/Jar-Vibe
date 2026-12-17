package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class OverworldTimeModule extends HudModule {
    private int ticks = 0;

    public OverworldTimeModule() { super("Overworld Time", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        if (mc.level != null && mc.level.dimension().identifier().getPath().equals("overworld")) {
            ticks++;
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        int secs = ticks / 20;
        panel(g, mc, String.format("Overworld Time %d:%02d", secs / 60, secs % 60), JarVibeClient.TEXT);
    }
}
