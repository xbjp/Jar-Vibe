package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class AbsorptionModule extends HudModule {
    public AbsorptionModule() { super("Absorption", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        float absorb = mc.player.getAbsorptionAmount();
        panel(g, mc, String.format("Absorb %.0f", absorb), absorb > 0 ? 0xFFFFD764 : JarVibeClient.MUTED);
    }
}
