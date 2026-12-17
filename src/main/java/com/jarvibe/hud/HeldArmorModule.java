package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class HeldArmorModule extends HudModule {
    public HeldArmorModule() { super("Armor Set", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int pieces = 0;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST,
                EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = mc.player.getItemBySlot(slot);
            if (!stack.isEmpty()) {
                pieces++;
            }
        }
        panel(g, mc, "Set " + pieces + "/4", pieces == 4 ? 0xFFB6FF64 : JarVibeClient.TEXT);
    }
}
