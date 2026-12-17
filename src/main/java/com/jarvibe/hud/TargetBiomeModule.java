package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.BlockHitResult;

public class TargetBiomeModule extends HudModule {
    public TargetBiomeModule() { super("Target Biome", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null || !(mc.hitResult instanceof BlockHitResult hit)) {
            panel(g, mc, "Biome: none", JarVibeClient.MUTED);
            return;
        }
        BlockPos pos = hit.getBlockPos();
        BlockPos surface = mc.level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE, pos);
        String id = mc.level.getBiome(surface).unwrapKey().get().identifier().getPath();
        panel(g, mc, "Biome: " + id, JarVibeClient.TEXT);
    }
}
