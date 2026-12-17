package com.jarvibe.gui;

import com.jarvibe.config.Config;
import com.jarvibe.hud.HudLayoutEditor;
import com.jarvibe.JarVibeClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class HudEditScreen extends Screen {
    public HudEditScreen() {
        super(Component.literal("Edit HUD"));
    }

    @Override
    protected void init() {
        HudLayoutEditor.active = true;
    }

    private void finish() {
        HudLayoutEditor.active = false;
        Config.save(JarVibeClient.modules);
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.screen == this) {
            mc.setScreen(null);
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        if (!HudLayoutEditor.active) {
            finish();
            return;
        }
    }

    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.key() == GLFW.GLFW_KEY_ESCAPE
                || event.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            finish();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public void onClose() {
        finish();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
