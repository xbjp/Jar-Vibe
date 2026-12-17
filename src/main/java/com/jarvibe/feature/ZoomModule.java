package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public class ZoomModule extends Module {
    private static final int KEY = GLFW.GLFW_KEY_C;
    private static Integer savedFov = null;
    private boolean wasDown = false;

    public ZoomModule() {
        super("Zoom");
        enabled = false;
    }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player == null || mc.options == null) {
            if (savedFov != null && mc.options != null) {
                mc.options.fov().set(savedFov);
                savedFov = null;
            }
            return;
        }
        long window = mc.getWindow().handle();
        boolean down = GLFW.glfwGetKey(window, KEY) == GLFW.GLFW_PRESS;
        if (down && !wasDown) {
            savedFov = mc.options.fov().get();
            mc.options.fov().set(savedFov / 4);
        } else if (!down && wasDown && savedFov != null) {
            mc.options.fov().set(savedFov);
            savedFov = null;
        }
        wasDown = down;
    }

    @Override
    protected void onDisabled() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedFov != null) {
            mc.options.fov().set(savedFov);
            savedFov = null;
        }
        wasDown = false;
    }
}
