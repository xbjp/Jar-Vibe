package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

public class ComboModule extends HudModule {
    private int combo = 0;
    private long lastClick = 0;
    private boolean wasDown = false;

    public ComboModule() { super("Combo", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        long window = mc.getWindow().handle();
        boolean down = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        long now = System.currentTimeMillis();
        if (down && !wasDown) {
            if (now - lastClick > 2000L) {
                combo = 0;
            }
            combo++;
            lastClick = now;
        }
        wasDown = down;
        if (now - lastClick > 2000L) {
            combo = 0;
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Combo " + combo, combo > 0 ? JarVibeClient.getAccent() : JarVibeClient.MUTED);
    }
}
