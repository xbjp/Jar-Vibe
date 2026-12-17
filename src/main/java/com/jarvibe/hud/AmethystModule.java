package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public class AmethystModule extends HudModule {
    public AmethystModule() { super("Amethyst", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int count = 0;
        List<ItemStack> items = mc.player.getInventory().getNonEquipmentItems();
        for (ItemStack stack : items) {
            if (stack != null && !stack.isEmpty() && stack.is(Items.AMETHYST_SHARD)) {
                count += stack.getCount();
            }
        }
        panel(g, mc, "Amethyst: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }
}
