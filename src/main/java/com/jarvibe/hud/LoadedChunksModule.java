package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class LoadedChunksModule extends HudModule {
    public LoadedChunksModule() { super("Loaded Chunks", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        panel(g, mc, "Chunks " + mc.level.getChunkSource().getLoadedChunksCount(), JarVibeClient.TEXT);
    }
}
