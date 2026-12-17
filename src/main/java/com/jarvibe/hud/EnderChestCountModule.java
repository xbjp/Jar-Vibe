package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class EnderChestCountModule extends HudModule {
    public EnderChestCountModule() { super("Ender Chests", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int count = 0;
        List<ItemStack> items = mc.player.getInventory().getNonEquipmentItems();
        for (ItemStack stack : items) {
            if (stack != null && !stack.isEmpty() && stack.is(net.minecraft.world.item.Items.ENDER_CHEST)) {
                count += stack.getCount();
            }
        }
        panel(g, mc, "Ender Chests: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }
}
