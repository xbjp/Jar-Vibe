package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class TeamModule extends HudModule {
    public TeamModule() {
        super("Team", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        if (mc.player.getTeam() == null) {
            panel(g, mc, "Team: none", JarVibeClient.MUTED);
            return;
        }
        String name = mc.player.getTeam().getName();
        if (name.length() > 18) {
            name = name.substring(0, 18);
        }
        panel(g, mc, "Team: " + name, JarVibeClient.TEXT);
    }
}
