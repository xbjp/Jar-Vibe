package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.villager.Villager;

public class VillagerCountModule extends HudModule {
    public VillagerCountModule() { super("Villagers", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null || mc.player == null) { return; }
        int count = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof Villager && entity.distanceTo(mc.player) < 48.0D) {
                count++;
            }
        }
        panel(g, mc, "Villagers: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }
}
