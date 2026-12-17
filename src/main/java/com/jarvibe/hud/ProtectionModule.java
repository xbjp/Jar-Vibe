package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public class ProtectionModule extends HudModule {
    public ProtectionModule() { super("Protection", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int total = 0;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST,
                EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemEnchantments ench = mc.player.getItemBySlot(slot).get(DataComponents.ENCHANTMENTS);
            if (ench == null) { continue; }
            for (var e : ench.entrySet()) {
                if (e.getKey().unwrapKey().get().identifier().getPath().contains("protection")) {
                    total += e.getIntValue();
                }
            }
        }
        panel(g, mc, "Protection " + total, total > 0 ? 0xFF64D7FF : JarVibeClient.MUTED);
    }
}
