package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class DimensionIdModule extends HudModule {
    public DimensionIdModule() { super("Dimension ID", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        panel(g, mc, "Dim: " + mc.level.dimension().identifier().getPath(), JarVibeClient.TEXT);
    }
}
