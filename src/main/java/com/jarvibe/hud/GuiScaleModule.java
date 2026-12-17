package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class GuiScaleModule extends HudModule {
    public GuiScaleModule() { super("GUI Scale", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "GUI scale " + mc.options.guiScale().get(), JarVibeClient.TEXT);
    }
}
