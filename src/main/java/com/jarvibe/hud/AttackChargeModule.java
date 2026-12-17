package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class AttackChargeModule extends HudModule {
    public AttackChargeModule() { super("Attack Charge", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int pct = (int) (mc.player.getAttackStrengthScale(0.5F) * 100.0F);
        panel(g, mc, "Atk Charge " + pct + "%", pct >= 100 ? 0xFFB6FF64 : 0xFFFFD764);
    }
}
