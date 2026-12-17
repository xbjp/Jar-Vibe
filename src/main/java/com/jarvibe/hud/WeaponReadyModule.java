package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class WeaponReadyModule extends HudModule {
    public WeaponReadyModule() { super("Weapon Check", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        ItemStack held = mc.player.getItemInHand(InteractionHand.MAIN_HAND);
        boolean weapon = held.get(DataComponents.WEAPON) != null || held.get(DataComponents.TOOL) != null;
        panel(g, mc, weapon ? "WEAPON READY" : "No weapon", weapon ? 0xFFB6FF64 : 0xFFFF6480);
    }
}
