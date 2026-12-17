package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.LivingEntity;

import java.util.Locale;

public class MountHealthModule extends HudModule {
    public MountHealthModule() { super("Mount Health", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        if (mc.player.getVehicle() instanceof LivingEntity mount) {
            panel(g, mc, String.format(Locale.ROOT, "Mount %.0f/%.0f", mount.getHealth(), mount.getMaxHealth()),
                    0xFF64D7FF);
        } else {
            panel(g, mc, "Mount: none", JarVibeClient.MUTED);
        }
    }
}
