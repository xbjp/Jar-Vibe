package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class XpProgressModule extends HudModule {
    public XpProgressModule() {
        super("XP Progress", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        int percent = Math.round(mc.player.experienceProgress * 100.0F);
        panel(g, mc, "XP " + percent + "%", 0xFF64D7FF);
    }
}
