package com.jarvibe.module;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public abstract class Module {
    public final String name;
    public boolean enabled = true;
    public int keyCode = -1;

    private boolean keyWasDown = false;

    protected Module(String name) {
        this.name = name;
    }

    public void toggle() {
        setEnabled(!enabled);
        if (Minecraft.getInstance() != null && Minecraft.getInstance().player != null) {
            com.jarvibe.util.Toasts.add(name + (enabled ? " ON" : " OFF"));
        }
    }

    public void setEnabled(boolean value) {
        if (enabled == value) {
            return;
        }
        enabled = value;
        if (value) {
            onEnabled();
        } else {
            onDisabled();
        }
    }

    public void shutdownRestore() {
        if (enabled) {
            try {
                onDisabled();
            } catch (Exception ignored) {
            }
        }
    }

    protected void onEnabled() {
    }

    protected void onDisabled() {
    }

    public void onFirstTick(Minecraft mc) {
    }

    public void tick(Minecraft mc) {
    }

    public void handleKey(long window) {
        if (keyCode <= 0) {
            return;
        }
        boolean down = GLFW.glfwGetKey(window, keyCode) == GLFW.GLFW_PRESS;
        if (down && !keyWasDown && Minecraft.getInstance().screen == null) {
            toggle();
        }
        keyWasDown = down;
    }

    public String keyLabel() {
        if (keyCode <= 0) {
            return "...";
        }
        String name = InputConstants.Type.KEYSYM.getOrCreate(keyCode).getName();
        name = name.replace("key.keyboard.", "");
        if (name.length() > 6) {
            name = name.substring(0, 6);
        }
        return name.toUpperCase();
    }
}
