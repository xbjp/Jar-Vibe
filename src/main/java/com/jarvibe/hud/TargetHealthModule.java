package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;

import java.util.Locale;

public class TargetHealthModule extends HudModule {
    public TargetHealthModule() { super("Target Health", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        if (mc.hitResult instanceof EntityHitResult ehr && ehr.getEntity() instanceof LivingEntity living) {
            float hp = living.getHealth();
            float max = living.getMaxHealth();
            int color = hp / max > 0.5F ? 0xFFB6FF64 : 0xFFFF6480;
            panel(g, mc, String.format(Locale.ROOT, "Target HP %.0f/%.0f", hp, max), color);
        } else {
            panel(g, mc, "Target HP: none", JarVibeClient.MUTED);
        }
    }
}
