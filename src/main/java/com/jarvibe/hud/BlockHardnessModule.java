package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.BlockHitResult;

public class BlockHardnessModule extends HudModule {
    public BlockHardnessModule() { super("Block Hardness", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null || !(mc.hitResult instanceof BlockHitResult hit)) {
            panel(g, mc, "No target", JarVibeClient.MUTED);
            return;
        }
        float hardness = mc.level.getBlockState(hit.getBlockPos()).getDestroySpeed(mc.level, hit.getBlockPos());
        if (hardness < 0.0F) {
            panel(g, mc, "Unbreakable", 0xFFFF6480);
        } else {
            panel(g, mc, String.format("Hardness %.1f", hardness), JarVibeClient.TEXT);
        }
    }
}
