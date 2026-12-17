package com.jarvibe.util;

import com.jarvibe.JarVibeClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.ArrayDeque;
import java.util.Iterator;

public final class Toasts {
    private record Toast(String text, long until) {
    }

    private static final long DURATION_MS = 2200L;
    private static final ArrayDeque<Toast> toasts = new ArrayDeque<>();

    private Toasts() {
    }

    public static synchronized void add(String text) {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.player == null) {
            return;
        }
        toasts.addLast(new Toast(text, System.currentTimeMillis() + DURATION_MS));
        while (toasts.size() > 4) {
            toasts.removeFirst();
        }
    }

    public static synchronized void render(GuiGraphics g, Minecraft mc) {
        long now = System.currentTimeMillis();
        Iterator<Toast> it = toasts.iterator();
        while (it.hasNext()) {
            if (now > it.next().until()) {
                it.remove();
            }
        }
        int y = 4;
        for (Toast toast : toasts) {
            int textWidth = mc.font.width(toast.text());
            int w = textWidth + 14;
            int x = mc.getWindow().getGuiScaledWidth() - w - 4;
            float remain = (toast.until() - now) / (float) DURATION_MS;
            int alpha = remain < 0.2F ? (int) (remain * 5 * 224) : 224;
            int bg = (alpha << 24) | 0x101010;
            g.fill(x, y, x + w, y + 14, bg);
            g.fill(x, y, x + 2, y + 14, JarVibeClient.getAccent());
            g.drawString(mc.font, toast.text(), x + 7, y + 3, JarVibeClient.TEXT, true);
            y += 16;
        }
    }
}
