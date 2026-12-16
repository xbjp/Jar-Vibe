package com.jarvibe.gui;

import com.jarvibe.JarVibeClient;
import com.jarvibe.config.Config;
import com.jarvibe.module.HudModule;
import com.jarvibe.module.Module;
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
    private static final int PANEL_W = 150;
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
    private Module bindingModule = null;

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

    private int panelHeight(int rows) {
        return HEADER_H + rows * ROW_H + ROW_H + 10;
    }

    private void drawPanel(GuiGraphics g, int mouseX, int mouseY) {
        List<Module> list = JarVibeClient.modules.list();
        int panelH = panelHeight(list.size());
        int accent = JarVibeClient.getAccent();
        g.fill(panelX, panelY, panelX + PANEL_W, panelY + panelH, JarVibeClient.PANEL_BG);
        g.fill(panelX, panelY, panelX + PANEL_W, panelY + HEADER_H, 0xFF161616);
        g.fill(panelX, panelY, panelX + PANEL_W, panelY + 2, accent);
        g.fill(panelX, panelY + panelH - 1, panelX + PANEL_W, panelY + panelH, JarVibeClient.PANEL_LINE);
        g.fill(panelX, panelY, panelX + 1, panelY + panelH, JarVibeClient.PANEL_LINE);
        g.fill(panelX + PANEL_W - 1, panelY, panelX + PANEL_W, panelY + panelH, JarVibeClient.PANEL_LINE);
        g.fill(panelX, panelY + HEADER_H, panelX + PANEL_W, panelY + HEADER_H + 1, JarVibeClient.PANEL_LINE);

        g.drawString(font, "JarVibe " + JarVibeClient.VERSION, panelX + 6, panelY + 5, accent, true);

        for (int i = 0; i < list.size(); i++) {
            Module module = list.get(i);
            int rowY = panelY + HEADER_H + 3 + i * ROW_H;
            boolean hovered = mouseX >= panelX + 2 && mouseX <= panelX + PANEL_W - 2
                    && mouseY >= rowY && mouseY < rowY + ROW_H;
            if (hovered) {
                g.fill(panelX + 2, rowY, panelX + PANEL_W - 2, rowY + ROW_H, 0x20FFFFFF);
            }
            int stateColor = module.enabled ? accent : JarVibeClient.MUTED;
            g.fill(panelX + 4, rowY + 4, panelX + 6, rowY + ROW_H - 4, stateColor);
            g.drawString(font, module.name, panelX + 10, rowY + 3, JarVibeClient.TEXT, true);

            String bind = module.keyLabel();
            int bindW = font.width(bind) + 8;
            int bindX = panelX + PANEL_W - bindW - 5;
            boolean bindHover = mouseX >= bindX && mouseX <= bindX + bindW
                    && mouseY >= rowY && mouseY < rowY + ROW_H;
            g.fill(bindX, rowY + 2, bindX + bindW, rowY + ROW_H - 2,
                    bindingModule == module ? accent : (bindHover ? 0xFF202020 : 0xFF1A1A1A));
            g.drawString(font, bind, bindX + 4, rowY + 3,
                    bindingModule == module ? 0xFF090909 : (module.keyCode > 0 ? accent : JarVibeClient.MUTED), true);
        }

        int footerY = panelY + HEADER_H + 3 + list.size() * ROW_H + 2;
        g.fill(panelX + 2, footerY - 2, panelX + PANEL_W - 2, footerY - 1, JarVibeClient.PANEL_LINE);
        String accentLabel = "Accent: " + JarVibeClient.ACCENT_NAMES[JarVibeClient.accentIndex];
        boolean accentHover = mouseX >= panelX + 4 && mouseX <= panelX + 4 + font.width(accentLabel) + 8
                && mouseY >= footerY && mouseY < footerY + ROW_H;
        if (accentHover) {
            g.fill(panelX + 4, footerY, panelX + 12 + font.width(accentLabel), footerY + ROW_H - 2, 0x20FFFFFF);
        }
        g.fill(panelX + 6, footerY + 3, panelX + 12, footerY + ROW_H - 5, accent);
        g.drawString(font, accentLabel, panelX + 16, footerY + 2, JarVibeClient.TEXT, true);

        String hint = bindingModule != null
                ? "Press a key for " + bindingModule.name
                : "Right Shift close · drag HUD · click bind";
        g.drawString(font, hint, panelX, panelY + panelH + 4, JarVibeClient.MUTED, true);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        double mouseX = event.x();
        double mouseY = event.y();
        if (event.button() == 0 && bindingModule == null) {
            List<Module> list = JarVibeClient.modules.list();
            int panelH = panelHeight(list.size());
            boolean onHeader = mouseX >= panelX && mouseX <= panelX + PANEL_W
                    && mouseY >= panelY && mouseY < panelY + HEADER_H;
            if (onHeader) {
                draggingPanel = true;
                panelDragX = (int) mouseX - panelX;
                panelDragY = (int) mouseY - panelY;
                return true;
            }
            for (int i = 0; i < list.size(); i++) {
                Module module = list.get(i);
                int rowY = panelY + HEADER_H + 3 + i * ROW_H;
                if (mouseY >= rowY && mouseY < rowY + ROW_H && mouseX >= panelX && mouseX <= panelX + PANEL_W) {
                    String bind = module.keyLabel();
                    int bindW = font.width(bind) + 8;
                    int bindX = panelX + PANEL_W - bindW - 5;
                    if (mouseX >= bindX) {
                        bindingModule = module;
                        return true;
                    }
                    module.toggle();
                    Config.save(JarVibeClient.modules);
                    return true;
                }
            }
            int footerY = panelY + HEADER_H + 3 + list.size() * ROW_H + 2;
            String accentLabel = "Accent: " + JarVibeClient.ACCENT_NAMES[JarVibeClient.accentIndex];
            if (mouseY >= footerY && mouseY < footerY + ROW_H
                    && mouseX >= panelX + 4 && mouseX <= panelX + 12 + font.width(accentLabel)) {
                JarVibeClient.accentIndex = (JarVibeClient.accentIndex + 1) % JarVibeClient.ACCENTS.length;
                Config.save(JarVibeClient.modules);
                return true;
            }
            for (HudModule module : JarVibeClient.modules.hudModules()) {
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
        if (bindingModule != null) {
            bindingModule.keyCode = event.key() == GLFW.GLFW_KEY_ESCAPE ? -1 : event.key();
            bindingModule = null;
            Config.save(JarVibeClient.modules);
            return true;
        }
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
