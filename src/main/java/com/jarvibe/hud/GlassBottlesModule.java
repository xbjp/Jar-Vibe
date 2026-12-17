package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public class GlassBottlesModule extends HudModule {
    public GlassBottlesModule() { super("Glass Bottles", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int count = 0;
        List<ItemStack> items = mc.player.getInventory().getNonEquipmentItems();
        for (ItemStack stack : items) {
            if (stack != null && !stack.isEmpty() && stack.is(Items.GLASS_BOTTLE)) {
                count += stack.getCount();
            }
        }
        panel(g, mc, "Glass Bottles: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }
}
