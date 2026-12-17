package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ShieldDurabilityModule extends HudModule {
    public ShieldDurabilityModule() { super("Shield Durability", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        ItemStack stack = mc.player.getItemInHand(InteractionHand.OFF_HAND);
        if (!stack.is(Items.SHIELD)) {
            stack = mc.player.getItemInHand(InteractionHand.MAIN_HAND);
        }
        if (!stack.is(Items.SHIELD) || stack.getMaxDamage() == 0) {
            panel(g, mc, "No shield held", JarVibeClient.MUTED);
            return;
        }
        int left = stack.getMaxDamage() - stack.getDamageValue();
        int pct = left * 100 / stack.getMaxDamage();
        panel(g, mc, "Shield " + pct + "%", pct > 50 ? 0xFFB6FF64 : 0xFFFF6480);
    }
}
