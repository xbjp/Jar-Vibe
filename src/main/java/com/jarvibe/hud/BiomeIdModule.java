package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;

public class BiomeIdModule extends HudModule {
    public BiomeIdModule() { super("Biome ID", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) { return; }
        String id = mc.level.getBiome(mc.player.blockPosition()).unwrapKey().get().identifier().getPath();
        panel(g, mc, "Biome: " + id, JarVibeClient.TEXT);
    }
}
