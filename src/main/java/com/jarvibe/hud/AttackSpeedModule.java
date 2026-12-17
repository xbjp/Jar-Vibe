package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.Locale;

public class AttackSpeedModule extends HudModule {
    public AttackSpeedModule() { super("Attack Speed", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        float spd = (float) mc.player.getAttributeValue(Attributes.ATTACK_SPEED);
        panel(g, mc, String.format(Locale.ROOT, "Atk Spd %.1f", spd), JarVibeClient.TEXT);
    }
}
