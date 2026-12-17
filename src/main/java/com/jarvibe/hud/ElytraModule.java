package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ElytraModule extends HudModule {
    public ElytraModule() { super("Elytra", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        ItemStack chest = mc.player.getItemBySlot(EquipmentSlot.CHEST);
        boolean elytra = chest.is(Items.ELYTRA);
        panel(g, mc, elytra ? "Elytra ON" : "Elytra OFF", elytra ? 0xFFB6FF64 : JarVibeClient.MUTED);
    }
}
