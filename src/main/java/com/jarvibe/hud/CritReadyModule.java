package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class CritReadyModule extends HudModule {
    public CritReadyModule() { super("Crit Ready", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        boolean ready = !mc.player.onGround() && mc.player.fallDistance > 0.5D && !mc.player.isInWater();
        panel(g, mc, ready ? "CRIT READY" : "No crit", ready ? JarVibeClient.getAccent() : JarVibeClient.MUTED);
    }
}
