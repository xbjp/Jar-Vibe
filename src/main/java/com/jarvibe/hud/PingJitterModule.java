package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class PingJitterModule extends HudModule {
    private int lastPing = -1;
    private int jitter = 0;

    public PingJitterModule() { super("Ping Jitter", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player == null || mc.getConnection() == null) { return; }
        for (PlayerInfo info : mc.getConnection().getOnlinePlayers()) {
            if (info.getProfile().id().equals(mc.player.getUUID())) {
                int ping = info.getLatency();
                if (lastPing >= 0) {
                    jitter = Math.abs(ping - lastPing);
                }
                lastPing = ping;
                break;
            }
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Jitter " + jitter + "ms", jitter > 50 ? 0xFFFF6480 : JarVibeClient.TEXT);
    }
}
