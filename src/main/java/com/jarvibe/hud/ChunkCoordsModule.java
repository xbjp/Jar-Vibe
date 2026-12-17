package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ChunkCoordsModule extends HudModule {
    public ChunkCoordsModule() { super("Chunk Coords", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int cx = mc.player.getBlockX() >> 4;
        int cz = mc.player.getBlockZ() >> 4;
        panel(g, mc, "Chunk " + cx + ", " + cz, JarVibeClient.TEXT);
    }
}
