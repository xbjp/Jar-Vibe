package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ChunkModule extends HudModule {
    public ChunkModule() {
        super("Chunk", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        panel(g, mc, "Chunk " + (mc.player.getBlockX() >> 4) + " " + (mc.player.getBlockZ() >> 4),
                JarVibeClient.TEXT);
    }
}
