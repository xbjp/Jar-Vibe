package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;

public class XpOrbsModule extends HudModule {
    public XpOrbsModule() { super("XP Orbs", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        int count = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof ExperienceOrb && entity.distanceTo(mc.player) < 32.0D) {
                count++;
            }
        }
        panel(g, mc, "Orbs " + count, count > 0 ? 0xFFB6FF64 : JarVibeClient.MUTED);
    }
}
