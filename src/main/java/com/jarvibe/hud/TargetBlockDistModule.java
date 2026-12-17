package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;

public class TargetBlockDistModule extends HudModule {
    public TargetBlockDistModule() { super("Target Block Dist", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || !(mc.hitResult instanceof BlockHitResult hit)) {
            panel(g, mc, "No target", JarVibeClient.MUTED);
            return;
        }
        BlockPos pos = hit.getBlockPos();
        double dist = mc.player.distanceToSqr(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D);
        panel(g, mc, String.format("Dist %.1fm", Math.sqrt(dist)), JarVibeClient.TEXT);
    }
}
