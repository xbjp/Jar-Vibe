package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.phys.BlockHitResult;

public class TargetBlockIdModule extends HudModule {
    public TargetBlockIdModule() { super("Target Block ID", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (!(mc.hitResult instanceof BlockHitResult hit) || mc.level == null) {
            panel(g, mc, "No target", JarVibeClient.MUTED);
            return;
        }
        String id = BuiltInRegistries.BLOCK.getKey(mc.level.getBlockState(hit.getBlockPos()).getBlock()).getPath();
        id = id.length() > 20 ? id.substring(0, 20) : id;
        panel(g, mc, "ID: " + id, JarVibeClient.TEXT);
    }
}
