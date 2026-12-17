package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;

public class ElytraDurabilityModule extends HudModule {
    public ElytraDurabilityModule() { super("Elytra Durability", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        var stack = mc.player.getItemBySlot(EquipmentSlot.CHEST);
        if (!stack.is(Items.ELYTRA) || stack.getMaxDamage() == 0) {
            panel(g, mc, "No elytra", JarVibeClient.MUTED);
            return;
        }
        int left = stack.getMaxDamage() - stack.getDamageValue();
        int pct = left * 100 / stack.getMaxDamage();
        panel(g, mc, "Elytra " + pct + "%", pct > 30 ? 0xFFB6FF64 : 0xFFFF6480);
    }
}
