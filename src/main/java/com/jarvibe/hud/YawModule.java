package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class YawModule extends HudModule {
    public YawModule() { super("Yaw", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        float yaw = ((mc.player.getYRot() % 360.0F) + 360.0F) % 360.0F;
        panel(g, mc, String.format("Yaw %.1f°", yaw), JarVibeClient.TEXT);
    }
}
