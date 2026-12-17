package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class ItemCountModule extends HudModule {
    public ItemCountModule() {
        super("Item Count", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        ItemStack stack = mc.player.getMainHandItem();
        if (stack == null || stack.isEmpty()) {
            panel(g, mc, "Count: -", JarVibeClient.MUTED);
            return;
        }
        panel(g, mc, "Count: " + stack.getCount(), JarVibeClient.TEXT);
    }
}
