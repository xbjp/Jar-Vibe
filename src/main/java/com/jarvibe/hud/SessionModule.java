package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SessionModule extends HudModule {
    private long joinTime = 0L;

    public SessionModule() {
        super("Session", 6, 224);
    }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player != null && joinTime == 0L) {
            joinTime = System.currentTimeMillis();
        } else if (mc.player == null) {
            joinTime = 0L;
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (joinTime == 0L) {
            return;
        }
        long seconds = (System.currentTimeMillis() - joinTime) / 1000L;
        panel(g, mc, String.format("Session %02d:%02d:%02d",
                seconds / 3600L, seconds / 60L % 60L, seconds % 60L), JarVibeClient.TEXT);
    }
}
