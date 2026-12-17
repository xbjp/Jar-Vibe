package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class InLavaModule extends HudModule {
    public InLavaModule() { super("In Lava", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, mc.player.isInLava() ? "IN LAVA" : "Safe", mc.player.isInLava() ? 0xFFFF6480 : JarVibeClient.MUTED);
    }
}
