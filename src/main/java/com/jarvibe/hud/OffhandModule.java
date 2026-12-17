package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class OffhandModule extends HudModule {
    public OffhandModule() {
        super("Offhand", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        ItemStack stack = mc.player.getOffhandItem();
        if (stack == null || stack.isEmpty()) {
            panel(g, mc, "Offhand: empty", JarVibeClient.MUTED);
            return;
        }
        panel(g, mc, "Offhand: " + stack.getCount() + "x " + stack.getHoverName().getString(), JarVibeClient.TEXT);
    }
}
