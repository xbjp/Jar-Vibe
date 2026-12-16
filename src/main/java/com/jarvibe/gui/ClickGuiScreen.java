package com.jarvibe.gui;

import com.jarvibe.JarVibeClient;
import com.jarvibe.config.Config;
import com.jarvibe.module.HudModule;
import com.jarvibe.module.Module;
import com.jarvibe.util.ClickCounter;
import com.jarvibe.util.Toasts;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.Map;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_W = 150;
    private static final int HEADER_H = 16;
    private static final int ROW_H = 14;

    public static int hudPanelX = 24;
    public static int hudPanelY = 24;
    public static int perfPanelX = 190;
    public static int perfPanelY = 24;

    private static final Map<String, String> DESCRIPTIONS = Map.ofEntries(
            Map.entry("Watermark", "JarVibe branding overlay"),
            Map.entry("FPS", "Frames per second"),
            Map.entry("Coordinates", "Your XYZ position and facing"),
            Map.entry("Ping", "Latency to the server"),
            Map.entry("Clock", "Real-world time"),
            Map.entry("CPS", "Clicks per second, left and right"),
            Map.entry("Armor", "Armor points out of 20"),
            Map.entry("Speed", "Horizontal movement in m/s"),
            Map.entry("Server", "Connected server address"),
            Map.entry("Biome", "Biome you are standing in"),
            Map.entry("World Time", "In-game day and time"),
            Map.entry("Durability", "Held item durability, color-coded"),
            Map.entry("Session", "Time since you joined"),
            Map.entry("Keystrokes", "WASD, Space and mouse button display"),
            Map.entry("FPS Boost", "Disables vsync, caps framerate at 260"),
            Map.entry("Low Spec Mode", "Fast graphics, no shadows, no vignette, low blend, fewer particles"),
            Map.entry("Clouds Off", "Turns clouds off, big FPS gain on Fancy"),
            Map.entry("Particles Off", "Blocks world particles"),
            Map.entry("Custom Menu", "Replaces menu background with config/jarvibe/wallpaper.png")
    );

    private boolean draggingHudPanel = false;
    private boolean draggingPerfPanel = false;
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
        Toasts.render(g, mc);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        super.render(g, mouseX, mouseY, partialTick);
        if (minecraft != null && minecraft.player != null) {
            JarVibeClient.modules.renderAll(g, minecraft);
        }
        int accent = JarVibeClient.getAccent();
        int hudRows = drawPanel(g, mouseX, mouseY, hudPanelX, hudPanelY,
                JarVibeClient.modules.hudModules(), "Modules", accent);
        int perfRows = drawPanel(g, mouseX, mouseY, perfPanelX, perfPanelY,
                JarVibeClient.modules.featureModules(), "Performance", accent);

        String hint = bindingModule != null
                ? "Press a key for " + bindingModule.name + " (ESC clears)"
                : "Right Shift close · drag HUD · click bind box";
        g.drawString(font, hint, hudPanelX, hudPanelY + panelHeight(hudRows) + 4, JarVibeClient.MUTED, true);

        String hoveredDesc = descriptionAt(mouseX, mouseY, hudRows, perfRows);
        if (hoveredDesc != null) {
            g.drawString(font, hoveredDesc, hudPanelX,
                    hudPanelY + panelHeight(hudRows) + 16, JarVibeClient.TEXT, true);
        }
    }

    private String descriptionAt(int mouseX, int mouseY, int hudRows, int perfRows) {
        List<Module> hud = JarVibeClient.modules.list();
        if (inRow(mouseX, mouseY, hudPanelX, hudPanelY, hudRows, hud) instanceof Module m && DESCRIPTIONS.containsKey(m.name)) {
            return m.name + ": " + DESCRIPTIONS.get(m.name);
        }
        if (inRow(mouseX, mouseY, perfPanelX, perfPanelY, perfRows, JarVibeClient.modules.featureModules()) instanceof Module fm
                && DESCRIPTIONS.containsKey(fm.name)) {
            return fm.name + ": " + DESCRIPTIONS.get(fm.name);
        }
        return null;
    }

    private Module inRow(double mouseX, double mouseY, int px, int py, int rows, List<? extends Module> list) {
        if (mouseX < px || mouseX > px + PANEL_W) {
            return null;
        }
        int top = py + HEADER_H + 3;
        int index = (int) ((mouseY - top) / ROW_H);
        if (index < 0 || index >= rows) {
            return null;
        }
        if (mouseY < top) {
            return null;
        }
        return list.get(index);
    }

    private int panelHeight(int rows) {
        return HEADER_H + rows * ROW_H + ROW_H + 8;
    }

    private int drawPanel(GuiGraphics g, int mouseX, int mouseY, int px, int py,
                          List<? extends Module> list, String title, int accent) {
        int panelH = panelHeight(list.size());
        g.fill(px, py, px + PANEL_W, py + panelH, JarVibeClient.PANEL_BG);
        g.fill(px, py, px + PANEL_W, py + HEADER_H, 0xFF161616);
        g.fill(px, py, px + PANEL_W, py + 2, accent);
        g.fill(px, py + panelH - 1, px + PANEL_W, py + panelH, JarVibeClient.PANEL_LINE);
        g.fill(px, py, px + 1, py + panelH, JarVibeClient.PANEL_LINE);
        g.fill(px + PANEL_W - 1, py, px + PANEL_W, py + panelH, JarVibeClient.PANEL_LINE);
        g.fill(px, py + HEADER_H, px + PANEL_W, py + HEADER_H + 1, JarVibeClient.PANEL_LINE);

        g.drawString(font, title, px + 6, py + 5, accent, true);

        for (int i = 0; i < list.size(); i++) {
            Module module = list.get(i);
            int rowY = py + HEADER_H + 3 + i * ROW_H;
            boolean hovered = mouseX >= px + 2 && mouseX <= px + PANEL_W - 2
                    && mouseY >= rowY && mouseY < rowY + ROW_H;
            if (hovered) {
                g.fill(px + 2, rowY, px + PANEL_W - 2, rowY + ROW_H, 0x20FFFFFF);
            }
            int stateColor = module.enabled ? accent : JarVibeClient.MUTED;
            g.fill(px + 4, rowY + 4, px + 6, rowY + ROW_H - 4, stateColor);
            g.drawString(font, module.name, px + 10, rowY + 3, JarVibeClient.TEXT, true);

            String bind = module.keyLabel();
            int bindW = font.width(bind) + 8;
            int bindX = px + PANEL_W - bindW - 5;
            boolean bindHover = mouseX >= bindX && mouseX <= bindX + bindW
                    && mouseY >= rowY && mouseY < rowY + ROW_H;
            g.fill(bindX, rowY + 2, bindX + bindW, rowY + ROW_H - 2,
                    bindingModule == module ? accent : (bindHover ? 0xFF202020 : 0xFF1A1A1A));
            g.drawString(font, bind, bindX + 4, rowY + 3,
                    bindingModule == module ? 0xFF090909 : (module.keyCode > 0 ? accent : JarVibeClient.MUTED), true);
        }

        int footerY = py + HEADER_H + 3 + list.size() * ROW_H + 2;
        if ("Performance".equals(title)) {
            g.fill(px + 2, footerY - 2, px + PANEL_W - 2, footerY - 1, JarVibeClient.PANEL_LINE);
            String accentLabel = "Accent: " + JarVibeClient.ACCENT_NAMES[JarVibeClient.accentIndex];
            boolean accentHover = mouseX >= px + 4 && mouseX <= px + 12 + font.width(accentLabel)
                    && mouseY >= footerY && mouseY < footerY + ROW_H;
            if (accentHover) {
                g.fill(px + 4, footerY, px + 12 + font.width(accentLabel), footerY + ROW_H - 2, 0x20FFFFFF);
            }
            g.fill(px + 6, footerY + 3, px + 12, footerY + ROW_H - 5, accent);
            g.drawString(font, accentLabel, px + 16, footerY + 2, JarVibeClient.TEXT, true);
        } else {
            g.drawString(font, list.size() + " modules", px + 6, footerY + 2, JarVibeClient.MUTED, true);
        }
        return list.size();
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        double mouseX = event.x();
        double mouseY = event.y();
        if (event.button() == 0 && bindingModule == null) {
            if (handlePanelClick(mouseX, mouseY, hudPanelX, hudPanelY,
                    JarVibeClient.modules.hudModules(), true)) {
                return true;
            }
            if (handlePanelClick(mouseX, mouseY, perfPanelX, perfPanelY,
                    JarVibeClient.modules.featureModules(), false)) {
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

    private boolean handlePanelClick(double mouseX, double mouseY, int px, int py,
                                     List<? extends Module> list, boolean isHudPanel) {
        int rows = list.size();
        int panelH = panelHeight(rows);
        boolean onHeader = mouseX >= px && mouseX <= px + PANEL_W
                && mouseY >= py && mouseY < py + HEADER_H;
        if (onHeader) {
            if (isHudPanel) {
                draggingHudPanel = true;
            } else {
                draggingPerfPanel = true;
            }
            panelDragX = (int) mouseX - px;
            panelDragY = (int) mouseY - py;
            return true;
        }
        if (mouseX < px || mouseX > px + PANEL_W || mouseY < py || mouseY > py + panelH) {
            return false;
        }
        for (int i = 0; i < rows; i++) {
            Module module = list.get(i);
            int rowY = py + HEADER_H + 3 + i * ROW_H;
            if (mouseY >= rowY && mouseY < rowY + ROW_H) {
                String bind = module.keyLabel();
                int bindW = font.width(bind) + 8;
                int bindX = px + PANEL_W - bindW - 5;
                if (mouseX >= bindX) {
                    bindingModule = module;
                    return true;
                }
                module.toggle();
                Config.save(JarVibeClient.modules);
                return true;
            }
        }
        int footerY = py + HEADER_H + 3 + rows * ROW_H + 2;
        if (!isHudPanel) {
            String accentLabel = "Accent: " + JarVibeClient.ACCENT_NAMES[JarVibeClient.accentIndex];
            if (mouseY >= footerY && mouseY < footerY + ROW_H
                    && mouseX >= px + 4 && mouseX <= px + 12 + font.width(accentLabel)) {
                JarVibeClient.accentIndex = (JarVibeClient.accentIndex + 1) % JarVibeClient.ACCENTS.length;
                Config.save(JarVibeClient.modules);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (draggingHudPanel) {
            hudPanelX = (int) event.x() - panelDragX;
            hudPanelY = (int) event.y() - panelDragY;
            return true;
        }
        if (draggingPerfPanel) {
            perfPanelX = (int) event.x() - panelDragX;
            perfPanelY = (int) event.y() - panelDragY;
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
        if (event.button() == 0 && (draggingHudPanel || draggingPerfPanel || draggingModule != null)) {
            draggingHudPanel = false;
            draggingPerfPanel = false;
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
