package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public class EnchantingTablesModule extends HudModule {
    public EnchantingTablesModule() { super("Enchanting Tables", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        int count = 0;
        List<ItemStack> items = mc.player.getInventory().getNonEquipmentItems();
        for (ItemStack stack : items) {
            if (stack != null && !stack.isEmpty() && match(stack)) {
                count += stack.getCount();
            }
        }
        ItemStack offhand = mc.player.getOffhandItem();
        if (offhand != null && !offhand.isEmpty() && match(offhand)) {
            count += offhand.getCount();
        }
        panel(g, mc, "Enchanting Tables: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }

    private boolean match(ItemStack stack) {
        return stack.is(Items.ENCHANTING_TABLE);
    }
}
