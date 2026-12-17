package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SessionDistanceModule extends HudModule {
    private double lastX = 0;
    private double lastZ = 0;
    private double total = 0;

    public SessionDistanceModule() { super("Session Distance", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player != null) {
            if (lastX != 0 || lastZ != 0) {
                double dx = mc.player.getX() - lastX;
                double dz = mc.player.getZ() - lastZ;
                total += Math.sqrt(dx * dx + dz * dz);
            }
            lastX = mc.player.getX();
            lastZ = mc.player.getZ();
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, String.format("Walked %.0fm", total), JarVibeClient.TEXT);
    }
}
