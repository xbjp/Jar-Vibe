package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.EntityHitResult;

import java.util.Locale;

public class TargetDistanceModule extends HudModule {
    public TargetDistanceModule() { super("Target Distance", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        if (mc.hitResult instanceof EntityHitResult ehr) {
            float dist = mc.player.distanceTo(ehr.getEntity());
            panel(g, mc, String.format(Locale.ROOT, "Target %.1fb", dist), JarVibeClient.TEXT);
        } else {
            panel(g, mc, "Target: none", JarVibeClient.MUTED);
        }
    }
}
