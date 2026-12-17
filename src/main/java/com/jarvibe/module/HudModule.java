package com.jarvibe.module;

import com.jarvibe.JarVibeClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public abstract class HudModule extends Module {
    public int x;
    public int y;
    public int width = 60;
    public int height = 13;

    protected HudModule(String name, int x, int y) {
        super(name);
        this.x = x;
        this.y = y;
    }

    public abstract void render(GuiGraphics g, Minecraft mc);

    public void clampToScreen(Minecraft mc) {
        int screenW = mc.getWindow().getGuiScaledWidth();
        int screenH = mc.getWindow().getGuiScaledHeight();
        if (x < 2) {
            x = 2;
        }
        if (y < 2) {
            y = 2;
        }
        if (x > screenW - width - 2) {
            x = Math.max(2, screenW - width - 2);
        }
        if (y > screenH - height - 2) {
            y = Math.max(2, screenH - height - 2);
        }
    }

    protected void panel(GuiGraphics g, Minecraft mc, String text, int color) {
        width = mc.font.width(text) + 10;
        height = mc.font.lineHeight + 5;
        drawPanelBg(g, x, y, width, height, false);
        g.drawString(mc.font, text, x + 5, y + 3, color, true);
    }

    protected void drawPanelBg(GuiGraphics g, int px, int py, int pw, int ph, boolean hovered) {
        g.fill(px, py, px + pw, py + ph, JarVibeClient.PANEL_BG);
        int line = hovered ? JarVibeClient.getAccent() : JarVibeClient.PANEL_LINE;
        g.fill(px, py, px + pw, py + 1, line);
        g.fill(px, py + ph - 1, px + pw, py + ph, line);
        g.fill(px, py, px + 1, py + ph, line);
        g.fill(px + pw - 1, py, px + pw, py + ph, line);
    }
}
