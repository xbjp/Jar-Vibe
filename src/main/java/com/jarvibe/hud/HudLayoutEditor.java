package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.config.Config;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public final class HudLayoutEditor {
    public static boolean active = false;

    private static boolean dragging = false;
    private static HudModule dragged = null;
    private static int grabDx = 0;
    private static int grabDy = 0;
    private static boolean lastDown = false;

    private HudLayoutEditor() {
    }

    public static void autoArrange(List<HudModule> hud, int screenW, int screenH) {
        if (hud.isEmpty()) {
            return;
        }
        int half = (hud.size() + 1) / 2;
        int colW = 110;
        int rowH = 16;
        int maxRowsTop = Math.max(1, (screenH / 2 - 14) / rowH);
        int maxRightX = Math.max(4, screenW - 84);
        for (int i = 0; i < hud.size(); i++) {
            HudModule m = hud.get(i);
            if (i < half) {
                int col = i / maxRowsTop;
                int row = i % maxRowsTop;
                m.x = Math.min(4 + col * colW, maxRightX);
                m.y = 2 + row * rowH;
            } else {
                int j = i - half;
                int col = j / maxRowsTop;
                int row = j % maxRowsTop;
                m.x = Math.min(4 + col * colW, maxRightX);
                m.y = screenH - 14 - row * rowH;
            }
            m.x = Math.max(2, m.x);
            m.y = Math.max(2, Math.min(m.y, Math.max(2, screenH - m.height - 2)));
        }
    }

    public static void render(GuiGraphics g, Minecraft mc) {
        long window = mc.getWindow().handle();
        int screenW = mc.getWindow().getGuiScaledWidth();
        int screenH = mc.getWindow().getGuiScaledHeight();
        boolean down = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        double mx = mc.mouseHandler.xpos() * screenW / (double) mc.getWindow().getWidth();
        double my = mc.mouseHandler.ypos() * screenH / (double) mc.getWindow().getHeight();
        int gx = (int) mx;
        int gy = (int) my;
        int accent = JarVibeClient.getAccent();

        List<HudModule> hud = JarVibeClient.modules.hudModules();
        for (HudModule m : hud) {
            m.clampToScreen(mc);
            m.render(g, mc);
        }

        int bw = 64;
        int bx = (screenW - bw) / 2;
        int by = 2;
        boolean doneHover = gx >= bx && gx <= bx + bw && gy >= by && gy <= by + 12;
        g.fill(bx, by, bx + bw, by + 12, doneHover ? 0xFF3A342C : 0xF014120F);
        g.fill(bx, by, bx + bw, by + 1, accent);
        g.renderOutline(bx, by, bw, 12, accent);
        g.drawCenteredString(mc.font, "DONE", bx + bw / 2, by + 2, doneHover ? accent : JarVibeClient.TEXT);
        g.drawCenteredString(mc.font, "Edit HUD: drag panels, tap DONE", screenW / 2, by + 15, 0xFFC8C2BA);

        if (down && !lastDown) {
            if (doneHover) {
                active = false;
                dragging = false;
                dragged = null;
                Config.save(JarVibeClient.modules);
                com.jarvibe.util.Toasts.add("HUD layout saved");
                lastDown = down;
                return;
            }
            dragged = null;
            for (HudModule m : hud) {
                if (gx >= m.x && gx <= m.x + m.width && gy >= m.y && gy <= m.y + m.height) {
                    dragged = m;
                    grabDx = gx - m.x;
                    grabDy = gy - m.y;
                    dragging = true;
                    break;
                }
            }
        }
        if (down && dragging && dragged != null) {
            dragged.x = gx - grabDx;
            dragged.y = gy - grabDy;
            dragged.clampToScreen(mc);
        }
        if (!down && lastDown && dragging) {
            dragging = false;
            dragged = null;
            Config.save(JarVibeClient.modules);
        }
        lastDown = down;

        if (dragged != null) {
            g.renderOutline(dragged.x - 1, dragged.y - 1, dragged.width + 2, dragged.height + 2, accent);
        }
        for (HudModule m : hud) {
            if (m != dragged) {
                g.renderOutline(m.x, m.y, m.width, m.height, (accent & 0x00FFFFFF) | 0x50000000);
            }
        }
    }

}
