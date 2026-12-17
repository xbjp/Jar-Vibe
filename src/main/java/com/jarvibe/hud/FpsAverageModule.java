package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FpsAverageModule extends HudModule {
    private static final int SAMPLES = 10;
    private final int[] ring = new int[SAMPLES];
    private int index = 0;
    private int count = 0;
    private int tickCounter = 0;

    public FpsAverageModule() { super("FPS Average", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        tickCounter++;
        if (tickCounter >= 10) {
            tickCounter = 0;
            ring[index] = mc.getFps();
            index = (index + 1) % SAMPLES;
            if (count < SAMPLES) {
                count++;
            }
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (count == 0) {
            panel(g, mc, "FPS avg --", JarVibeClient.MUTED);
            return;
        }
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += ring[i];
        }
        panel(g, mc, "FPS avg " + sum / count, sum / count < 30 ? 0xFFFF6480 : 0xFFB6FF64);
    }
}
