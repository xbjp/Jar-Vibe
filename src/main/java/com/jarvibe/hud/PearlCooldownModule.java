package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class PearlCooldownModule extends HudModule {
    public PearlCooldownModule() { super("Pearl Cooldown", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        float pct = mc.player.getCooldowns().getCooldownPercent(new ItemStack(Items.ENDER_PEARL), 0.0F);
        if (pct > 0.0F) {
            panel(g, mc, "Pearl " + (int) (pct * 100) + "%", 0xFFFF6480);
        } else {
            panel(g, mc, "Pearl ready", 0xFFB6FF64);
        }
    }
}
