package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;

public class BlazesNearModule extends HudModule {
    public BlazesNearModule() { super("Blazes", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null || mc.player == null) { return; }
        int count = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity.distanceTo(mc.player) > 48.0D) { continue; }
            if (entity.getType().toShortString().toLowerCase().equals("blaze")) {
                count++;
            }
        }
        panel(g, mc, "Blazes: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }
}
