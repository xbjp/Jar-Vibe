package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class PingAverageModule extends HudModule {
    public PingAverageModule() { super("Ping Average", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.getConnection() == null) {
            panel(g, mc, "Ping avg --", JarVibeClient.MUTED);
            return;
        }
        int sum = 0;
        int count = 0;
        for (PlayerInfo info : mc.getConnection().getOnlinePlayers()) {
            if (info.getLatency() >= 0) {
                sum += info.getLatency();
                count++;
            }
        }
        if (count == 0) {
            panel(g, mc, "Ping avg --", JarVibeClient.MUTED);
            return;
        }
        panel(g, mc, "Ping avg " + sum / count + "ms", JarVibeClient.TEXT);
    }
}
