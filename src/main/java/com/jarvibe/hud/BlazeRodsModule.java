package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public class BlazeRodsModule extends HudModule {
    public BlazeRodsModule() { super("Blaze Rods", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int count = 0;
        List<ItemStack> items = mc.player.getInventory().getNonEquipmentItems();
        for (ItemStack stack : items) {
            if (stack != null && !stack.isEmpty() && stack.is(Items.BLAZE_ROD)) {
                count += stack.getCount();
            }
        }
        panel(g, mc, "Blaze Rods: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }
}
