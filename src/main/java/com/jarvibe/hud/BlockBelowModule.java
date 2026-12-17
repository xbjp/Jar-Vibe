package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class BlockBelowModule extends HudModule {
    public BlockBelowModule() {
        super("Block Below", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        String name = mc.level.getBlockState(mc.player.blockPosition().below())
                .getBlock().getName().getString();
        if (name.length() > 22) {
            name = name.substring(0, 22);
        }
        panel(g, mc, "On: " + name, JarVibeClient.TEXT);
    }
}
