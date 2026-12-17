package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class YSpeedModule extends HudModule {
    private double lastY = 0;
    private double ySpeed = 0;

    public YSpeedModule() { super("Y Speed", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player != null) {
            ySpeed = (mc.player.getY() - lastY) * 20.0D;
            lastY = mc.player.getY();
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        String dir = ySpeed > 0.01 ? "up" : (ySpeed < -0.01 ? "down" : "flat");
        panel(g, mc, String.format("Y %.1f m/s %s", ySpeed, dir), JarVibeClient.TEXT);
    }
}
