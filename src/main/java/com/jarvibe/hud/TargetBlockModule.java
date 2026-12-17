package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.BlockHitResult;

public class TargetBlockModule extends HudModule {
    public TargetBlockModule() { super("Target Block", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (!(mc.hitResult instanceof BlockHitResult)) {
            panel(g, mc, "No target", JarVibeClient.MUTED);
            return;
        }
        String name = ((BlockHitResult) mc.hitResult).getBlockPos() == null ? "" : "";
        name = mc.level.getBlockState(((BlockHitResult) mc.hitResult).getBlockPos()).getBlock().getName().getString();
        name = name.length() > 18 ? name.substring(0, 18) : name;
        panel(g, mc, "Target: " + name, JarVibeClient.TEXT);
    }
}
