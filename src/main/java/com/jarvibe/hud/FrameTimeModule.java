package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FrameTimeModule extends HudModule {
    public FrameTimeModule() { super("Frame Time", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        int fps = mc.getFps();
        if (fps <= 0) {
            panel(g, mc, "Frame -- ms", JarVibeClient.MUTED);
            return;
        }
        panel(g, mc, String.format("Frame %.1f ms", 1000.0D / fps), 1000.0D / fps > 33.0D ? 0xFFFF6480 : 0xFFB6FF64);
    }
}
