package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class PingMaxModule extends HudModule {
    public PingMaxModule() { super("Ping Max", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.getConnection() == null) {
            panel(g, mc, "Ping max --", JarVibeClient.MUTED);
            return;
        }
        int max = 0;
        for (PlayerInfo info : mc.getConnection().getOnlinePlayers()) {
            if (info.getLatency() > max) {
                max = info.getLatency();
            }
        }
        panel(g, mc, "Ping max " + max + "ms", max > 150 ? 0xFFFF6480 : JarVibeClient.TEXT);
    }
}
