package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class BowChargeModule extends HudModule {
    public BowChargeModule() { super("Bow Charge", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        if (mc.player.isUsingItem()) {
            ItemStack use = mc.player.getUseItem();
            if (use.is(Items.BOW)) {
                int ticks = mc.player.getUseItemRemainingTicks();
                float power = Math.min(1.0F, ticks / 20.0F);
                panel(g, mc, "Bow " + (int) (power * 100) + "%", power >= 1.0F ? 0xFFB6FF64 : 0xFFFFD764);
                return;
            }
        }
        panel(g, mc, "Bow idle", JarVibeClient.MUTED);
    }
}
