package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class XpPctModule extends HudModule {
    public XpPctModule() { super("XP Percent", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int pct = (int) (mc.player.experienceProgress * 100.0F);
        panel(g, mc, "XP " + pct + "%", 0xFFB6FF64);
    }
}
