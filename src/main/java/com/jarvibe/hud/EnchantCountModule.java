package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public class EnchantCountModule extends HudModule {
    public EnchantCountModule() { super("Enchant Count", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        ItemEnchantments ench = mc.player.getItemInHand(InteractionHand.MAIN_HAND).get(DataComponents.ENCHANTMENTS);
        int count = ench == null ? 0 : ench.keySet().size();
        panel(g, mc, "Enchants " + count, count > 0 ? 0xFFC08CFF : JarVibeClient.MUTED);
    }
}
