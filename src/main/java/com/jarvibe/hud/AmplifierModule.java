package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.effect.MobEffectInstance;

import java.util.Collection;

public class AmplifierModule extends HudModule {
    public AmplifierModule() { super("Effect Amp", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        Collection<MobEffectInstance> effects = mc.player.getActiveEffects();
        if (effects.isEmpty()) {
            panel(g, mc, "Amp: none", JarVibeClient.MUTED);
            return;
        }
        int max = 0;
        for (MobEffectInstance inst : effects) {
            max = Math.max(max, inst.getAmplifier() + 1);
        }
        panel(g, mc, "Amp x" + max, 0xFFC08CFF);
    }
}
