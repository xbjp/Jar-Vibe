package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;

import java.util.Collection;

public class PotionTimersModule extends HudModule {
    public PotionTimersModule() { super("Potion Timers", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        Collection<MobEffectInstance> effects = mc.player.getActiveEffects();
        if (effects.isEmpty()) {
            panel(g, mc, "Timers: none", JarVibeClient.MUTED);
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (MobEffectInstance inst : effects) {
            if (sb.length() > 0) {
                sb.append(" · ");
            }
            String id = BuiltInRegistries.MOB_EFFECT.getKey(inst.getEffect().value()).getPath();
            sb.append(id, 0, Math.min(6, id.length())).append(" ").append(inst.getDuration() / 20).append("s");
        }
        panel(g, mc, sb.toString(), 0xFFC08CFF);
    }
}
