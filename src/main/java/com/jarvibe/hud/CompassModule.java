package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class CompassModule extends HudModule {
    public CompassModule() {
        super("Compass", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        float yaw = mc.player.getYRot();
        float degrees = ((yaw % 360.0F) + 360.0F) % 360.0F;
        String cardinal;
        if (degrees >= 315 || degrees < 45) {
            cardinal = "S";
        } else if (degrees < 135) {
            cardinal = "W";
        } else if (degrees < 225) {
            cardinal = "N";
        } else {
            cardinal = "E";
        }
        panel(g, mc, String.format("%s %.0f°", cardinal, degrees), JarVibeClient.TEXT);
    }
}
