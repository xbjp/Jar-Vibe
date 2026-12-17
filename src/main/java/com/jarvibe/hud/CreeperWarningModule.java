package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Creeper;

public class CreeperWarningModule extends HudModule {
    public CreeperWarningModule() { super("Creeper Warning", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null || mc.player == null) { return; }
        double best = Double.MAX_VALUE;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof Creeper && entity.distanceToSqr(mc.player) < best) {
                best = entity.distanceToSqr(mc.player);
            }
        }
        if (best < 25.0D) {
            panel(g, mc, String.format("CREEPER %.0fm!", Math.sqrt(best)), 0xFFFF6480);
        } else {
            panel(g, mc, "No creepers", JarVibeClient.MUTED);
        }
    }
}
