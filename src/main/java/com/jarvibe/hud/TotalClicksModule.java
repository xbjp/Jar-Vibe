package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import org.lwjgl.glfw.GLFW;

public class TotalClicksModule extends HudModule {
    private long total = 0;
    private boolean lastDown = false;

    public TotalClicksModule() { super("Total Clicks", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        long window = mc.getWindow().handle();
        boolean down = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        if (down && !lastDown) {
            total++;
        }
        lastDown = down;
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Clicks " + total, JarVibeClient.TEXT);
    }
}
