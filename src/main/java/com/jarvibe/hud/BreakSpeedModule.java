package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.BlockHitResult;

public class BreakSpeedModule extends HudModule {
    public BreakSpeedModule() { super("Break Speed", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) { return; }
        if (mc.hitResult instanceof BlockHitResult bhr) {
            float speed = mc.player.getDestroySpeed(mc.level.getBlockState(bhr.getBlockPos()));
            panel(g, mc, "Break " + String.format("%.1fx", speed), speed >= 1.0F ? 0xFFB6FF64 : 0xFFFFD764);
        } else {
            panel(g, mc, "Break: no block", JarVibeClient.MUTED);
        }
    }
}
