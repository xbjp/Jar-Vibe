package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.tags.ItemTags;

import java.util.List;

public class PickaxesModule extends HudModule {
    public PickaxesModule() { super("Pickaxes", 0, 0); }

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
        panel(g, mc, "Pickaxes: " + count, count > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED);
    }

    private boolean match(ItemStack stack) {
        return stack.is(ItemTags.PICKAXES);
    }
}
