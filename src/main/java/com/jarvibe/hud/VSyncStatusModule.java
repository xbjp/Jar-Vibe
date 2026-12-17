package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class VSyncStatusModule extends HudModule {
    public VSyncStatusModule() { super("VSync Status", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        boolean vsync = mc.options.enableVsync().get();
        panel(g, mc, "VSync " + (vsync ? "on" : "off"), vsync ? 0xFFFFD764 : 0xFFB6FF64);
    }
}
