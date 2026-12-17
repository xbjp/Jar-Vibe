package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.Locale;

public class AttackDamageModule extends HudModule {
    public AttackDamageModule() { super("Attack Damage", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        float dmg = (float) mc.player.getAttributeValue(Attributes.ATTACK_DAMAGE);
        panel(g, mc, String.format(Locale.ROOT, "Dmg %.1f", dmg), 0xFFFFB84C);
    }
}
