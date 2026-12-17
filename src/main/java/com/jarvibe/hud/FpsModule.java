package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FpsModule extends HudModule {
    public FpsModule() {
        super("FPS", 6, 26);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "FPS " + mc.getFps(), JarVibeClient.TEXT);
    }
}
