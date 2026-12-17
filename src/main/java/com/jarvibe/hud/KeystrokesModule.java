package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

public class KeystrokesModule extends HudModule {
    private static final int KEY = 18;
    private static final int GAP = 2;

    public KeystrokesModule() {
        super("Keystrokes", 6, 246);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        long window = mc.getWindow().handle();
        int grid = KEY * 3 + GAP * 2;
        width = grid;
        height = KEY * 2 + GAP + 10 + GAP + 10 + 2;
        drawPanelBg(g, x, y, width, height, false);

        int px = x + GAP;
        int top = y + GAP;

        key(g, mc, px + KEY + GAP, top, KEY, KEY, "W",
                keyDown(window, GLFW.GLFW_KEY_W));
        key(g, mc, px, top + KEY + GAP, KEY, KEY, "A",
                keyDown(window, GLFW.GLFW_KEY_A));
        key(g, mc, px + KEY + GAP, top + KEY + GAP, KEY, KEY, "S",
                keyDown(window, GLFW.GLFW_KEY_S));
        key(g, mc, px + (KEY + GAP) * 2, top + KEY + GAP, KEY, KEY, "D",
                keyDown(window, GLFW.GLFW_KEY_D));

        int spaceY = top + (KEY + GAP) * 2;
        key(g, mc, px, spaceY, grid, 10, "SPACE",
                keyDown(window, GLFW.GLFW_KEY_SPACE));

        int mouseY = spaceY + 10 + GAP;
        boolean leftDown = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        boolean rightDown = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
        key(g, mc, px, mouseY, (grid - GAP) / 2, 10, "LMB", leftDown);
        key(g, mc, px + (grid - GAP) / 2 + GAP, mouseY, (grid - GAP) / 2, 10, "RMB", rightDown);
    }

    private boolean keyDown(long window, int keyCode) {
        return GLFW.glfwGetKey(window, keyCode) == GLFW.GLFW_PRESS;
    }

    private void key(GuiGraphics g, Minecraft mc, int kx, int ky, int kw, int kh, String label, boolean pressed) {
        int bg = pressed ? JarVibeClient.getAccent() : JarVibeClient.PANEL_BG;
        int line = pressed ? JarVibeClient.getAccent() : JarVibeClient.PANEL_LINE;
        int fg = pressed ? 0xFF090909 : JarVibeClient.MUTED;
        g.fill(kx, ky, kx + kw, ky + kh, bg);
        g.fill(kx, ky, kx + kw, ky + 1, line);
        g.fill(kx, ky + kh - 1, kx + kw, ky + kh, line);
        g.fill(kx, ky, kx + 1, ky + kh, line);
        g.fill(kx + kw - 1, ky, kx + kw, ky + kh, line);
        g.drawCenteredString(mc.font, label, kx + kw / 2, ky + (kh - mc.font.lineHeight) / 2 + 1, fg);
    }
}