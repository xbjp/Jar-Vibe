package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public class PearlCountModule extends HudModule {
    public PearlCountModule() { super("Pearls", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int count = 0;
        List<ItemStack> items = mc.player.getInventory().getNonEquipmentItems();
        for (ItemStack stack : items) {
            if (stack != null && !stack.isEmpty() && stack.is(Items.ENDER_PEARL)) {
                count += stack.getCount();
            }
        }
        ItemStack off = mc.player.getOffhandItem();
        if (off != null && !off.isEmpty() && off.is(Items.ENDER_PEARL)) {
            count += off.getCount();
        }
        panel(g, mc, "Pearls: " + count, count > 0 ? JarVibeClient.TEXT : 0xFFFF6480);
    }
}
