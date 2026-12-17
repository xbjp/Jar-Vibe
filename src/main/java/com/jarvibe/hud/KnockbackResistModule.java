package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class KnockbackResistModule extends HudModule {
    public KnockbackResistModule() { super("Knockback Resist", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int pct = (int) (mc.player.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE) * 100.0D);
        panel(g, mc, "KB Resist " + pct + "%", pct > 0 ? 0xFFB6FF64 : JarVibeClient.MUTED);
    }
}
