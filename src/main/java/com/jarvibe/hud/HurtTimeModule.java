package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class HurtTimeModule extends HudModule {
    public HurtTimeModule() { super("Hurt Time", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int hurt = mc.player.hurtTime;
        panel(g, mc, "Hurt " + hurt + "/10", hurt > 0 ? 0xFFFF6480 : JarVibeClient.MUTED);
    }
}
