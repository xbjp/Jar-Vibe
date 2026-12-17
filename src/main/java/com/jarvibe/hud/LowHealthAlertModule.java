package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class LowHealthAlertModule extends HudModule {
    public LowHealthAlertModule() { super("Low HP Alert", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        float hp = mc.player.getHealth();
        float max = mc.player.getMaxHealth();
        if (hp <= max * 0.3F) {
            panel(g, mc, "!! LOW HP !!", 0xFFFF3355);
        } else {
            panel(g, mc, "HP OK", JarVibeClient.MUTED);
        }
    }
}
