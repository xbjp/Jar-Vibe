package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Monster;

public class MobCountModule extends HudModule {
    public MobCountModule() { super("Mob Count", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        int count = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof Monster && entity.distanceTo(mc.player) < 32.0D) {
                count++;
            }
        }
        panel(g, mc, "Mobs " + count, count > 0 ? 0xFFFF6480 : JarVibeClient.MUTED);
    }
}
