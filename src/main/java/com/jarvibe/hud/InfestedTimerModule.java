package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;

public class InfestedTimerModule extends HudModule {
    public InfestedTimerModule() { super("Infested", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int secs = -1;
        for (MobEffectInstance inst : mc.player.getActiveEffects()) {
            String id = BuiltInRegistries.MOB_EFFECT.getKey(inst.getEffect().value()).getPath();
            if (id.equals("infested")) {
                secs = inst.getDuration() / 20;
                break;
            }
        }
        if (secs >= 0) {
            panel(g, mc, "Infested " + secs + "s", 0xFF6A8A6A);
        } else {
            panel(g, mc, "Infested: none", JarVibeClient.MUTED);
        }
    }
}
