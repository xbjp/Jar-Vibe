package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class PingMinModule extends HudModule {
    public PingMinModule() { super("Ping Min", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.getConnection() == null) {
            panel(g, mc, "Ping min --", JarVibeClient.MUTED);
            return;
        }
        int min = Integer.MAX_VALUE;
        for (PlayerInfo info : mc.getConnection().getOnlinePlayers()) {
            if (info.getLatency() < min) {
                min = info.getLatency();
            }
        }
        if (min == Integer.MAX_VALUE) { min = 0; }
        panel(g, mc, "Ping min " + min + "ms", JarVibeClient.TEXT);
    }
}
