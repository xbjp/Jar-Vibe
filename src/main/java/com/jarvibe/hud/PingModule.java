package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class PingModule extends HudModule {
    public PingModule() {
        super("Ping", 6, 62);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        int latency = 0;
        if (mc.getConnection() != null) {
            for (PlayerInfo info : mc.getConnection().getOnlinePlayers()) {
                if (info.getProfile().id().equals(mc.player.getUUID())) {
                    latency = info.getLatency();
                    break;
                }
            }
        }
        String text = "Ping " + latency + "ms";
        panel(g, mc, text, JarVibeClient.TEXT);
    }
}
