package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;

public class NearestMobHpModule extends HudModule {
    public NearestMobHpModule() { super("Nearest Mob HP", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null || mc.player == null) { return; }
        LivingEntity nearest = null;
        double best = Double.MAX_VALUE;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof Monster && entity.distanceToSqr(mc.player) < best) {
                nearest = (LivingEntity) entity;
                best = entity.distanceToSqr(mc.player);
            }
        }
        if (nearest == null) {
            panel(g, mc, "No mobs near", JarVibeClient.MUTED);
            return;
        }
        String name = nearest.getName().getString();
        name = name.length() > 12 ? name.substring(0, 12) : name;
        panel(g, mc, name + " " + String.format("%.0f", nearest.getHealth()) + " hp",
                nearest.getHealth() < 10.0F ? 0xFFB6FF64 : 0xFFFF6480);
    }
}
