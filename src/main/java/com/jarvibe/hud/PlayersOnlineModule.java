package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class PlayersOnlineModule extends HudModule {
    public PlayersOnlineModule() { super("Players Online", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.getConnection() == null) {
            panel(g, mc, "Players 1", JarVibeClient.MUTED);
            return;
        }
        panel(g, mc, "Players " + mc.getConnection().getOnlinePlayers().size(), JarVibeClient.TEXT);
    }
}
