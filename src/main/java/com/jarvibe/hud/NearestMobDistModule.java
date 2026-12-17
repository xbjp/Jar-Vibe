package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Monster;

public class NearestMobDistModule extends HudModule {
    public NearestMobDistModule() { super("Nearest Mob Dist", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null || mc.player == null) { return; }
        double best = Double.MAX_VALUE;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof Monster && entity.distanceToSqr(mc.player) < best) {
                best = entity.distanceToSqr(mc.player);
            }
        }
        if (best == Double.MAX_VALUE) {
            panel(g, mc, "No mobs near", JarVibeClient.MUTED);
        } else {
            panel(g, mc, String.format("Mob %.0fm", Math.sqrt(best)), best < 64.0D ? 0xFFFF6480 : JarVibeClient.TEXT);
        }
    }
}
