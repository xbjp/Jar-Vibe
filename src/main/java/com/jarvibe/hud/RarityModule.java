package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.InteractionHand;

public class RarityModule extends HudModule {
    public RarityModule() { super("Rarity", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        String rarity = mc.player.getItemInHand(InteractionHand.MAIN_HAND).getRarity().name().toLowerCase();
        panel(g, mc, "Rarity: " + rarity, JarVibeClient.TEXT);
    }
}
