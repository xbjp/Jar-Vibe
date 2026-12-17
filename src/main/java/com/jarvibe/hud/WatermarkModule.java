package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class WatermarkModule extends HudModule {
    public WatermarkModule() {
        super("Watermark", 6, 6);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        String text = JarVibeClient.CLIENT_NAME + " " + JarVibeClient.VERSION;
        width = mc.font.width(text) + 12;
        height = mc.font.lineHeight + 6;
        drawPanelBg(g, x, y, width, height, false);
        g.fill(x, y, x + width, y + 2, JarVibeClient.getAccent());
        g.drawString(mc.font, text, x + 6, y + 4, JarVibeClient.TEXT, true);
    }
}