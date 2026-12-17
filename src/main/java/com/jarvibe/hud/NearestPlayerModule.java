package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class NearestPlayerModule extends HudModule {
    public NearestPlayerModule() { super("Nearest Player", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null || mc.player == null) { return; }
        Player nearest = null;
        double best = Double.MAX_VALUE;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof Player && entity != mc.player && entity.distanceToSqr(mc.player) < best) {
                nearest = (Player) entity;
                best = entity.distanceToSqr(mc.player);
            }
        }
        if (nearest == null) {
            panel(g, mc, "No players near", JarVibeClient.MUTED);
            return;
        }
        String name = nearest.getName().getString();
        name = name.length() > 12 ? name.substring(0, 12) : name;
        panel(g, mc, name + " " + String.format("%.0fm", Math.sqrt(best)), JarVibeClient.TEXT);
    }
}
