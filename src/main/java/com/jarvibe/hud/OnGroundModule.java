package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class OnGroundModule extends HudModule {
    public OnGroundModule() { super("On Ground", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, mc.player.onGround() ? "On ground" : "Airborne",
                mc.player.onGround() ? JarVibeClient.MUTED : 0xFFFFD764);
    }
}
