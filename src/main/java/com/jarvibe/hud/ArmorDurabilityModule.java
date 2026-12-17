package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class ArmorDurabilityModule extends HudModule {
    public ArmorDurabilityModule() { super("Armor Durability", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int worst = -1;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST,
                EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = mc.player.getItemBySlot(slot);
            if (!stack.isEmpty() && stack.getMaxDamage() > 0) {
                int pct = (int) (100.0F * (stack.getMaxDamage() - stack.getDamageValue()) / stack.getMaxDamage());
                if (worst < 0 || pct < worst) {
                    worst = pct;
                }
            }
        }
        if (worst < 0) {
            panel(g, mc, "Armor Dur: none", JarVibeClient.MUTED);
        } else {
            panel(g, mc, "Armor Dur " + worst + "%", worst < 20 ? 0xFFFF6480 : (worst < 50 ? 0xFFFFD764 : 0xFFB6FF64));
        }
    }
}
