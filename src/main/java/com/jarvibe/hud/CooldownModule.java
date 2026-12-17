package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.InteractionHand;

public class CooldownModule extends HudModule {
    public CooldownModule() { super("Item Cooldown", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        float pct = mc.player.getCooldowns().getCooldownPercent(
                mc.player.getItemInHand(InteractionHand.MAIN_HAND), 0.0F);
        if (pct > 0.0F) {
            panel(g, mc, "Cooldown " + (int) (pct * 100) + "%", 0xFFFF6480);
        } else {
            panel(g, mc, "Cooldown ready", JarVibeClient.MUTED);
        }
    }
}
