package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class PitchModule extends HudModule {
    public PitchModule() { super("Pitch", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, String.format("Pitch %.1f°", mc.player.getXRot()), JarVibeClient.TEXT);
    }
}
