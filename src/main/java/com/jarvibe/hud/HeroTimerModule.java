package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffectInstance;

public class HeroTimerModule extends HudModule {
    public HeroTimerModule() { super("Hero of Village", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int secs = -1;
        for (MobEffectInstance inst : mc.player.getActiveEffects()) {
            String id = BuiltInRegistries.MOB_EFFECT.getKey(inst.getEffect().value()).getPath();
            if (id.equals("hero_of_the_village")) {
                secs = inst.getDuration() / 20;
                break;
            }
        }
        if (secs >= 0) {
            panel(g, mc, "Hero of Village " + secs + "s", 0xFFD8C84A);
        } else {
            panel(g, mc, "Hero of Village: none", JarVibeClient.MUTED);
        }
    }
}
