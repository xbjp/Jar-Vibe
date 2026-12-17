package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import com.jarvibe.util.ClickCounter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class CpsModule extends HudModule {
    public CpsModule() {
        super("CPS", 6, 98);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "CPS L:" + ClickCounter.getLeft() + " R:" + ClickCounter.getRight(),
                JarVibeClient.TEXT);
    }
}
