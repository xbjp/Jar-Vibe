package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.PlayerInfo;

public class GameModeModule extends HudModule {
    public GameModeModule() {
        super("Game Mode", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.getConnection() == null) {
            return;
        }
        String mode = "unknown";
        for (PlayerInfo info : mc.getConnection().getOnlinePlayers()) {
            if (info.getProfile().id().equals(mc.player.getUUID()) && info.getGameMode() != null) {
                mode = info.getGameMode().getName();
                break;
            }
        }
        panel(g, mc, "Mode: " + mode, JarVibeClient.TEXT);
    }
}
