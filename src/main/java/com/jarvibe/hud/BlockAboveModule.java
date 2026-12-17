package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class BlockAboveModule extends HudModule {
    public BlockAboveModule() { super("Block Above", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) { return; }
        String name = mc.level.getBlockState(mc.player.blockPosition().above()).getBlock().getName().getString();
        panel(g, mc, "Above: " + name, JarVibeClient.TEXT);
    }
}
