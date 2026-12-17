package com.jarvibe.util;

import net.minecraft.client.gui.GuiGraphics;

public final class Ui {
    private Ui() {
    }

    public static void roundRect(GuiGraphics g, int x, int y, int w, int h, int r, int color) {
        if (w <= 0 || h <= 0) {
            return;
        }
        if (r <= 0 || w < r * 2 || h < r * 2) {
            g.fill(x, y, x + w, y + h, color);
            return;
        }
        g.fill(x + r, y, x + w - r, y + h, color);
        for (int i = 0; i < r; i++) {
            double dy = r - i - 0.5D;
            int dx = r - (int) Math.round(Math.sqrt((double) r * r - dy * dy));
            g.fill(x + dx, y + i, x + w - dx, y + i + 1, color);
            g.fill(x + dx, y + h - i - 1, x + w - dx, y + h - i, color);
        }
    }

    public static void roundOutline(GuiGraphics g, int x, int y, int w, int h, int r, int color) {
        roundRect(g, x, y, w, h, r, color);
        int inner = r > 0 ? r - 1 : 0;
        roundRect(g, x + 1, y + 1, w - 2, h - 2, inner, 0);
        g.fill(x + 1, y + 1, x + w - 1, y + h - 1, 0);
    }

    public static void pillToggle(GuiGraphics g, int x, int y, boolean on, int accent) {
        int w = 18;
        int h = 10;
        roundRect(g, x, y, w, h, h / 2, on ? accent : 0xFF2E2E33);
        int knob = h - 4;
        int kx = on ? x + w - knob - 2 : x + 2;
        roundRect(g, kx, y + 2, knob, knob, knob / 2, on ? 0xFF0F1013 : 0xFF9C9CA4);
    }

    public static boolean inRect(int mx, int my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }
}
