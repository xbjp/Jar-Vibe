package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ShieldStatusModule extends HudModule {
    public ShieldStatusModule() { super("Shield Status", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, mc.player.isBlocking() ? "SHIELD UP" : "SHIELD DOWN",
                mc.player.isBlocking() ? 0xFFB6FF64 : 0xFFFF6480);
    }
}
