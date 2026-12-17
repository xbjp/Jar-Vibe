package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;

public class PillagersNearModule extends HudModule {
    public PillagersNearModule() { super("Pillagers", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null || mc.player == null) { return; }
        int count = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity.distanceTo(mc.player) > 48.0D) { continue; }
            if (entity.getType().toShortString().toLowerCase().equals("pillager")) {
                count++;
            }
        }
        panel(g, mc, "Pillagers: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }
}
