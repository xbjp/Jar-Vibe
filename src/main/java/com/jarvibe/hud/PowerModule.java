package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public class PowerModule extends HudModule {
    public PowerModule() { super("Power", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        ItemEnchantments ench = mc.player.getItemInHand(InteractionHand.MAIN_HAND).get(DataComponents.ENCHANTMENTS);
        int lvl = 0;
        if (ench != null) {
            for (var e : ench.entrySet()) {
                if (e.getKey().unwrapKey().get().identifier().getPath().equals("power")) {
                    lvl = e.getIntValue();
                }
            }
        }
        panel(g, mc, "Power " + lvl, lvl > 0 ? 0xFFFFB84C : JarVibeClient.MUTED);
    }
}
