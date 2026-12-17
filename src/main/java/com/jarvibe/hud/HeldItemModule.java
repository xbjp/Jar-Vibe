package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class HeldItemModule extends HudModule {
    public HeldItemModule() {
        super("Held Item", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        ItemStack stack = mc.player.getMainHandItem();
        if (stack == null || stack.isEmpty()) {
            panel(g, mc, "Hand: empty", JarVibeClient.MUTED);
            return;
        }
        String name = stack.getHoverName().getString();
        if (name.length() > 20) {
            name = name.substring(0, 20) + "...";
        }
        panel(g, mc, name, JarVibeClient.TEXT);
    }
}
