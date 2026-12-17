package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Collection;

public class EffectsModule extends HudModule {
    public EffectsModule() {
        super("Effects", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        Collection<net.minecraft.world.effect.MobEffectInstance> effects = mc.player.getActiveEffects();
        if (effects.isEmpty()) {
            panel(g, mc, "Effects: none", JarVibeClient.MUTED);
            return;
        }
        panel(g, mc, "Effects: " + effects.size(), 0xFF64D7FF);
    }
}
