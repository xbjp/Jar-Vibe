package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public class EnchantsModule extends HudModule {
    public EnchantsModule() { super("Enchants", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        ItemEnchantments ench = mc.player.getItemInHand(InteractionHand.MAIN_HAND).get(DataComponents.ENCHANTMENTS);
        if (ench == null || ench.isEmpty()) {
            panel(g, mc, "Enchants: none", JarVibeClient.MUTED);
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (var e : ench.entrySet()) {
            if (sb.length() > 0) { sb.append(" "); }
            String path = e.getKey().unwrapKey().get().identifier().getPath();
            sb.append(path, 0, Math.min(5, path.length())).append(e.getIntValue());
            if (sb.length() > 22) { break; }
        }
        panel(g, mc, sb.toString(), 0xFFC08CFF);
    }
}
