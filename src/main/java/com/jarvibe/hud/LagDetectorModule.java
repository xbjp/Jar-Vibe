package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class LagDetectorModule extends HudModule {
    private long lastGameTime = -1;
    private long spikes = 0;
    private long ticks = 0;

    public LagDetectorModule() { super("Lag Detector", 0, 0); }

    @Override
    protected void onEnabled() {
        lastGameTime = -1;
        spikes = 0;
        ticks = 0;
    }

    @Override
    public void tick(Minecraft mc) {
        if (mc.level == null) {
            lastGameTime = -1;
            return;
        }
        long now = mc.level.getGameTime();
        if (lastGameTime >= 0) {
            long delta = now - lastGameTime;
            ticks++;
            if (delta > 1) {
                spikes += delta - 1;
            }
        }
        lastGameTime = now;
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (ticks == 0) {
            panel(g, mc, "Lag: measuring...", JarVibeClient.MUTED);
            return;
        }
        long pct = spikes * 100 / Math.max(1, ticks + spikes);
        panel(g, mc, "Lag " + pct + "% (" + spikes + " skips)", pct > 5 ? 0xFFFF6480 : 0xFFB6FF64);
    }
}
