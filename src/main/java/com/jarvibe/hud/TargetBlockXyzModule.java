package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.BlockHitResult;

public class TargetBlockXyzModule extends HudModule {
    public TargetBlockXyzModule() { super("Target Block XYZ", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (!(mc.hitResult instanceof BlockHitResult hit)) {
            panel(g, mc, "No target", JarVibeClient.MUTED);
            return;
        }
        panel(g, mc, hit.getBlockPos().getX() + " " + hit.getBlockPos().getY() + " " + hit.getBlockPos().getZ(),
                JarVibeClient.TEXT);
    }
}
