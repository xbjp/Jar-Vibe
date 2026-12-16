package com.jarvibe.gui;

import com.jarvibe.JarVibeClient;
import com.jarvibe.config.Config;
import com.jarvibe.module.HudModule;
import com.jarvibe.util.ClickCounter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_W = 132;
    private static final int HEADER_H = 16;
    private static final int ROW_H = 14;

    private int panelX = 24;
    private int panelY = 24;
    private boolean draggingPanel = false;
    private int panelDragX;
    private int panelDragY;
    private HudModule draggingModule = null;
    private int moduleDragX;
    private int moduleDragY;

    public ClickGuiScreen() {
        super(Component.literal("JarVibe ClickGUI"));
    }

    public static void drawHud(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            return;
        }
        ClickCounter.update(mc.getWindow().handle());
        JarVibeClient.modules.renderAll(g, mc);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        if (minecraft != null && minecraft.player != null) {
            JarVibeClient.modules.renderAll(g, minecraft);
        }
        drawPanel(g, mouseX, mouseY);
    }

    private void drawPanel(GuiGraphics g, int mouseX, int mouseY) {
        List<HudModule> list = JarVibeClient.modules.list();
        int panelH = HEADER_H + list.size() * ROW_H + 6;
        g.fill(panelX, panelY, panelX + PANEL_W, panelY + panelH, JarVibeClient.PANEL_BG);
        g.fill(panelX, panelY, panelX + PANEL_W, panelY + 1, JarVibeClient.ACCENT);
        g.fill(panelX, panelY + panelH - 1, panelX + PANEL_W, panelY + panelH, JarVibeClient.PANEL_LINE);
        g.fill(panelX, panelY, panelX + 1, panelY + panelH, JarVibeClient.PANEL_LINE);
        g.fill(panelX + PANEL_W - 1, panelY, panelX + PANEL_W, panelY + panelH, JarVibeClient.PANEL_LINE);

        g.fill(panelX, panelY + HEADER_H, panelX + PANEL_W, panelY + HEADER_H + 1, JarVibeClient.PANEL_LINE);
        g.drawString(font, "JarVibe", panelX + 6, panelY + 5, JarVibeClient.ACCENT, true);

        for (int i = 0; i < list.size(); i++) {
            HudModule module = list.get(i);
            int rowY = panelY + HEADER_H + 3 + i * ROW_H;
            boolean hovered = mouseX >= panelX + 2 && mouseX <= panelX + PANEL_W - 2
                    && mouseY >= rowY && mouseY < rowY + ROW_H;
            if (hovered) {
                g.fill(panelX + 2, rowY, panelX + PANEL_W - 2, rowY + ROW_H, 0x20FFFFFF);
            }
            String state = module.enabled ? "ON" : "OFF";
            int stateColor = module.enabled ? JarVibeClient.ACCENT : JarVibeClient.MUTED;
            g.drawString(font, module.name, panelX + 6, rowY + 3, JarVibeClient.TEXT, true);
            g.drawString(font, state, panelX + PANEL_W - 6 - font.width(state), rowY + 3, stateColor, true);
        }

        g.drawString(font, "Right Shift to close", panelX, panelY + panelH + 4, JarVibeClient.MUTED, true);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        if (event.button() == 0) {
            double mouseX = event.x();
            double mouseY = event.y();
            List<HudModule> list = JarVibeClient.modules.list();
            int panelH = HEADER_H + list.size() * ROW_H + 6;
            boolean onHeader = mouseX >= panelX && mouseX <= panelX + PANEL_W
                    && mouseY >= panelY && mouseY < panelY + HEADER_H;
            if (onHeader) {
                draggingPanel = true;
                panelDragX = (int) mouseX - panelX;
                panelDragY = (int) mouseY - panelY;
                return true;
            }
            boolean onPanel = mouseX >= panelX && mouseX <= panelX + PANEL_W
                    && mouseY >= panelY && mouseY < panelY + panelH;
            if (onPanel) {
                for (int i = 0; i < list.size(); i++) {
                    int rowY = panelY + HEADER_H + 3 + i * ROW_H;
                    if (mouseY >= rowY && mouseY < rowY + ROW_H) {
                        HudModule module = list.get(i);
                        module.enabled = !module.enabled;
                        Config.save(JarVibeClient.modules);
                        return true;
                    }
                }
            }
            for (HudModule module : list) {
                if (module.enabled && mouseX >= module.x && mouseX <= module.x + module.width
                        && mouseY >= module.y && mouseY <= module.y + module.height) {
                    draggingModule = module;
                    moduleDragX = (int) mouseX - module.x;
                    moduleDragY = (int) mouseY - module.y;
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubled);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (draggingPanel) {
            panelX = (int) event.x() - panelDragX;
            panelY = (int) event.y() - panelDragY;
            return true;
        }
        if (draggingModule != null) {
            draggingModule.x = (int) event.x() - moduleDragX;
            draggingModule.y = (int) event.y() - moduleDragY;
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (event.button() == 0 && (draggingPanel || draggingModule != null)) {
            draggingPanel = false;
            draggingModule = null;
            Config.save(JarVibeClient.modules);
            return true;
        }
        return super.mouseReleased(event);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (event.key() == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            onClose();
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public void onClose() {
        Config.save(JarVibeClient.modules);
        super.onClose();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
