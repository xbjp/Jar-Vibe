package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;

public class BiomeModule extends HudModule {
    public BiomeModule() {
        super("Biome", 6, 170);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        String name = "Unknown";
        Holder<Biome> holder = mc.level.getBiome(mc.player.blockPosition());
        if (holder != null && holder.unwrapKey().isPresent()) {
            name = holder.unwrapKey().get().identifier().getPath();
            if (name.length() > 20) {
                name = name.substring(0, 20);
            }
        }
        String text = name.substring(0, 1).toUpperCase() + name.substring(1);
        panel(g, mc, "Biome: " + text, JarVibeClient.TEXT);
    }
}
