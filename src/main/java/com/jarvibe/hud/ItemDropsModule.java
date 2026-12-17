package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;

public class ItemDropsModule extends HudModule {
    public ItemDropsModule() { super("Item Drops", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        int count = 0;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity instanceof ItemEntity && entity.distanceTo(mc.player) < 32.0D) {
                count++;
            }
        }
        panel(g, mc, "Drops " + count, count > 0 ? 0xFFFFD764 : JarVibeClient.MUTED);
    }
}
