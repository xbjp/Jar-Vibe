package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Locale;

public class SpeedModule extends HudModule {
    private double lastX;
    private double lastZ;
    private boolean hasLast = false;
    private double speed = 0.0;

    public SpeedModule() {
        super("Speed", 6, 134);
    }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player == null) {
            hasLast = false;
            speed = 0.0;
            return;
        }
        if (hasLast) {
            double dx = mc.player.getX() - lastX;
            double dz = mc.player.getZ() - lastZ;
            speed = Math.sqrt(dx * dx + dz * dz) * 20.0;
        }
        lastX = mc.player.getX();
        lastZ = mc.player.getZ();
        hasLast = true;
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, String.format(Locale.ROOT, "Speed %.1f m/s", speed), JarVibeClient.TEXT);
    }
}
