package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;

public class EntitiesModule extends HudModule {
    public EntitiesModule() {
        super("Entities", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        int count = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity != mc.player && entity.distanceTo(mc.player) < 32.0) {
                count++;
            }
        }
        panel(g, mc, "Entities: " + count, JarVibeClient.TEXT);
    }
}
