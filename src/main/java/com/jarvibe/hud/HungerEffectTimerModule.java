package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;

public class HungerEffectTimerModule extends HudModule {
    public HungerEffectTimerModule() { super("Hunger Effect", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int secs = -1;
        for (MobEffectInstance inst : mc.player.getActiveEffects()) {
            String id = BuiltInRegistries.MOB_EFFECT.getKey(inst.getEffect().value()).getPath();
            if (id.equals("hunger")) {
                secs = inst.getDuration() / 20;
                break;
            }
        }
        if (secs >= 0) {
            panel(g, mc, "Hunger Effect " + secs + "s", 0xFFA86520);
        } else {
            panel(g, mc, "Hunger Effect: none", JarVibeClient.MUTED);
        }
    }
}
