package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ScreenSizeModule extends HudModule {
    public ScreenSizeModule() { super("Screen Size", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, mc.getWindow().getGuiScaledWidth() + "x" + mc.getWindow().getGuiScaledHeight(),
                JarVibeClient.MUTED);
    }
}
