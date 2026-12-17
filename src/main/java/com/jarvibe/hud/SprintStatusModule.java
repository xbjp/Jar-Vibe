package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SprintStatusModule extends HudModule {
    public SprintStatusModule() { super("Sprint Status", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, mc.player.isSprinting() ? "SPRINTING" : "WALKING",
                mc.player.isSprinting() ? 0xFFB6FF64 : JarVibeClient.MUTED);
    }
}
