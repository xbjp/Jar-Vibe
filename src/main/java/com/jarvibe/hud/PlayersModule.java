package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class PlayersModule extends HudModule {
    public PlayersModule() {
        super("Players", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        int count = mc.getConnection() != null ? mc.getConnection().getOnlinePlayers().size() : 1;
        panel(g, mc, "Players: " + count, JarVibeClient.TEXT);
    }
}
