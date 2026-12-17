package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.tags.ItemTags;

import java.util.List;

public class BedCountModule extends HudModule {
    public BedCountModule() { super("Beds", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int count = 0;
        List<ItemStack> items = mc.player.getInventory().getNonEquipmentItems();
        for (ItemStack stack : items) {
            if (stack != null && !stack.isEmpty() && stack.is(ItemTags.BEDS)) {
                count += stack.getCount();
            }
        }
        panel(g, mc, "Beds: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }
}
