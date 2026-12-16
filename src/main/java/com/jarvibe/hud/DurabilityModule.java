package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class DurabilityModule extends HudModule {
    public DurabilityModule() {
        super("Durability", 6, 206);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        ItemStack stack = mc.player.getMainHandItem();
        if (stack == null || stack.isEmpty() || !stack.isDamageableItem()) {
            panel(g, mc, "Durability: -", JarVibeClient.MUTED);
            return;
        }
        int max = stack.getMaxDamage();
        int left = max - stack.getDamageValue();
        int percent = (int) (left * 100L / max);
        int color = percent > 50 ? JarVibeClient.TEXT
                : (percent > 20 ? 0xFFFFD764 : 0xFFFF6480);
        panel(g, mc, "Durability: " + left + " (" + percent + "%)", color);
    }
}
