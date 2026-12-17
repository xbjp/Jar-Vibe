package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Monster;

public class RangedHostilesModule extends HudModule {
    public RangedHostilesModule() { super("Ranged Hostiles", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null || mc.player == null) { return; }
        int count = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof Monster) || entity.distanceTo(mc.player) > 24.0D) { continue; }
            String type = entity.getType().toShortString().toLowerCase();
            if (type.contains("skeleton") || type.contains("stray") || type.contains("pillager")
                    || type.contains("witch") || type.contains("drowned") || type.contains("bogged")
                    || type.contains("blaze") || type.contains("ghast")) {
                count++;
            }
        }
        panel(g, mc, "Ranged " + count, count > 0 ? 0xFFFF6480 : JarVibeClient.MUTED);
    }
}
