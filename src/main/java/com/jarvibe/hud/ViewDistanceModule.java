package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ViewDistanceModule extends HudModule {
    public ViewDistanceModule() { super("View Distance", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Render " + mc.options.renderDistance().get() + " chunks", JarVibeClient.TEXT);
    }
}
