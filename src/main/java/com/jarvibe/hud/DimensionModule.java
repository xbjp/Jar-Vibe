package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class DimensionModule extends HudModule {
    public DimensionModule() {
        super("Dimension", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        String name = mc.level.dimension().identifier().getPath();
        if (name.length() > 18) {
            name = name.substring(0, 18);
        }
        panel(g, mc, name.substring(0, 1).toUpperCase() + name.substring(1), JarVibeClient.TEXT);
    }
}
