package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class LookModule extends HudModule {
    public LookModule() {
        super("Look", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        panel(g, mc, String.format("Yaw %.0f · Pitch %.0f", mc.player.getYRot(), mc.player.getXRot()),
                JarVibeClient.TEXT);
    }
}
