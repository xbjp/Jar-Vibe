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

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ClickGuiScreen extends Screen {
    public static final int PAGE_HOME = 0;
    public static final int PAGE_MODS = 1;
    public static final int PAGE_SETTINGS = 2;

    private static final int HEADER_H = 14;
    private static final int SIDEBAR_W = 20;
    private static final int CARD_H = 30;
    private static final int PILL_W = 26;
    private static final int BIND_W = 22;

    private static final String[] PAGE_NAMES = {"JarVibe", "Mods", "Settings"};
    public static int selectedTab = PAGE_HOME;

    private static final Map<String, String> DESCRIPTIONS = BuildDescriptions.map();

    private int scrollY = 0;
    private boolean scrollDragging = false;
    private int scrollDragStartY = 0;
    private int scrollDragStartScroll = 0;
    private Module bindingModule = null;

    private int category = 0;
    private int searchFocus = 0;
    private final StringBuilder searchText = new StringBuilder();

    private int winX, winY, winW, winH;
    private boolean positioned = false;
    private boolean windowDragging = false;
    private int dragStartX = 0;
    private int dragStartY = 0;
    private int dragStartWinX = 0;
    private int dragStartWinY = 0;
    private final long openTime = System.currentTimeMillis();

    public ClickGuiScreen() {
        super(Component.literal(JarVibeClient.CLIENT_NAME));
    }

    public static void drawHud(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            return;
        }
        ClickCounter.update(mc.getWindow().handle());
        if (com.jarvibe.hud.HudLayoutEditor.active) {
            com.jarvibe.hud.HudLayoutEditor.render(g, mc);
        } else {
            JarVibeClient.modules.renderAll(g, mc);
        }
        Toasts.render(g, mc);
    }

    private void layoutWindow() {
        winW = Math.min(250, Math.max(120, width - 12));
        winH = Math.min(190, Math.max(60, height - 10));
        if (!positioned) {
            positioned = true;
            winX = Math.max(2, width - winW - 6);
            winY = Math.max(2, (height - winH) / 2);
        }
        winX = Math.max(0, Math.min(winX, width - winW));
        winY = Math.max(0, Math.min(winY, height - winH));
    }

    private int contentX() {
        return winX + SIDEBAR_W;
    }

    private int contentW() {
        return winW - SIDEBAR_W;
    }

    private int contentTop() {
        return winY + HEADER_H + 2;
    }

    private int availH() {
        return winY + winH - 2 - contentTop();
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        layoutWindow();
        int accent = JarVibeClient.getAccent();

        g.fill(0, 0, width, height, 0x900C0B0A);
        g.fill(winX + 3, winY + 3, winX + winW + 3, winY + winH + 3, 0x55000000);
        g.fill(winX, winY, winX + winW, winY + winH, 0xFF14120F);
        g.renderOutline(winX, winY, winW, winH, JarVibeClient.PANEL_LINE);
        g.fill(winX, winY, winX + winW, winY + 1, accent);

        long sinceOpen = System.currentTimeMillis() - openTime;
        if (sinceOpen < 350) {
            int alpha = (int) (0xD0 * (1.0F - sinceOpen / 350.0F));
            drawLogo(g, winX + winW / 2, winY + winH / 2 - 10, winW >= 180 ? 2.0F : 1.5F, accent);
            g.fill(winX + 1, winY + 1, winX + winW - 1, winY + winH - 1, (alpha << 24) | 0x0C0B0A);
            return;
        }

        g.fill(winX, winY + 1, winX + SIDEBAR_W, winY + winH - 1, 0xFF0D0B09);
        g.fill(winX + SIDEBAR_W - 1, winY + 1, winX + SIDEBAR_W, winY + winH - 1, JarVibeClient.PANEL_LINE);

        int[] icons = {PAGE_HOME, PAGE_MODS, PAGE_SETTINGS};
        for (int i = 0; i < icons.length; i++) {
            int ix = winX + 2;
            int iy = winY + 3 + i * 20;
            boolean active = selectedTab == icons[i];
            boolean hover = mouseX >= ix && mouseX < ix + 16 && mouseY >= iy && mouseY < iy + 16;
            g.fill(ix, iy, ix + 16, iy + 16, active ? 0xFF241F1A : (hover ? 0xFF1B1815 : 0xFF0D0B09));
            if (active) {
                g.fill(ix, iy + 15, ix + 16, iy + 16, accent);
            }
            if (icons[i] == PAGE_HOME) {
                g.fill(ix + 4, iy + 4, ix + 12, iy + 12, active ? accent : 0xFF3A342C);
                g.fill(ix + 6, iy + 6, ix + 12, iy + 12, active ? 0xFF14120F : 0xFF0D0B09);
                g.fill(ix + 4, iy + 4, ix + 12, iy + 7, active ? accent : 0xFF3A342C);
            } else if (icons[i] == PAGE_MODS) {
                int c = active ? accent : 0xFF6A625A;
                g.fill(ix + 4, iy + 4, ix + 8, iy + 8, c);
                g.fill(ix + 9, iy + 4, ix + 13, iy + 8, c);
                g.fill(ix + 4, iy + 9, ix + 8, iy + 13, c);
                g.fill(ix + 9, iy + 9, ix + 13, iy + 13, c);
            } else {
                g.drawCenteredString(font, "S", ix + 8, iy + 4, active ? accent : 0xFF6A625A);
            }
        }
        String ver = "v" + JarVibeClient.VERSION;
        g.drawString(font, ver, winX + 2, winY + winH - 10, JarVibeClient.MUTED, false);

        g.drawString(font, PAGE_NAMES[selectedTab], contentX() + 5, winY + 3, accent, true);
        int closeX = winX + winW - 13;
        boolean closeHover = mouseX >= closeX && mouseX <= closeX + 10 && mouseY >= winY + 2 && mouseY < winY + HEADER_H;
        g.fill(closeX, winY + 2, closeX + 10, winY + HEADER_H, closeHover ? accent : 0xFF241F1A);
        g.drawCenteredString(font, "X", closeX + 5, winY + 3, closeHover ? 0xFF0C0B0A : JarVibeClient.TEXT);

        if (selectedTab == PAGE_HOME) {
            renderHome(g, mouseX, mouseY, accent);
        } else if (selectedTab == PAGE_MODS) {
            renderMods(g, mouseX, mouseY, accent);
        } else {
            renderSettings(g, mouseX, mouseY, accent);
        }
    }

    private void renderHome(GuiGraphics g, int mouseX, int mouseY, int accent) {
        int cx = contentX() + contentW() / 2;
        drawLogo(g, cx, winY + 22, contentW() >= 130 ? 2.0F : 1.5F, accent);
        g.drawCenteredString(font, "Fabric client · Minecraft "
                        + (minecraft != null ? minecraft.getLaunchedVersion() : "1.21.11"),
                cx, winY + 42, JarVibeClient.MUTED);
        int enabledCount = 0;
        for (Module m : JarVibeClient.modules.all()) {
            if (m.enabled) {
                enabledCount++;
            }
        }
        g.drawCenteredString(font, JarVibeClient.modules.all().size() + " modules · " + enabledCount + " enabled",
                cx, winY + 52, JarVibeClient.TEXT);

        int bw = Math.min(130, contentW() - 12);
        int bx = cx - bw / 2;
        int by = winY + 62;
        int[] hovers = hoverState(mouseX, mouseY, bx, by, bw);
        g.fill(bx, by, bx + bw, by + 14, hovers[0] == 1 ? accent : JarVibeClient.ROW_BG);
        g.fill(bx, by, bx + 2, by + 14, accent);
        g.drawCenteredString(font, "OPEN MODS", cx, by + 3, hovers[0] == 1 ? 0xFF0C0B0A : JarVibeClient.TEXT);
        by += 17;
        g.fill(bx, by, bx + bw, by + 14, hovers[1] == 1 ? accent : JarVibeClient.ROW_BG);
        g.fill(bx, by, bx + 2, by + 14, accent);
        g.drawCenteredString(font, "EDIT HUD LAYOUT", cx, by + 3, hovers[1] == 1 ? 0xFF0C0B0A : JarVibeClient.TEXT);
        by += 17;
        g.fill(bx, by, bx + bw, by + 14, hovers[2] == 1 ? accent : JarVibeClient.ROW_BG);
        g.fill(bx, by, bx + 2, by + 14, accent);
        g.drawCenteredString(font, "SETTINGS", cx, by + 3, hovers[2] == 1 ? 0xFF0C0B0A : JarVibeClient.TEXT);
        g.drawCenteredString(font, "Right Shift closes · drag the title bar", cx, winY + winH - 10,
                JarVibeClient.MUTED);
    }

    private int[] hoverState(int mouseX, int mouseY, int bx, int by, int bw) {
        int[] r = new int[3];
        if (mouseX >= bx && mouseX <= bx + bw) {
            if (mouseY >= by && mouseY <= by + 14) {
                r[0] = 1;
            }
            if (mouseY >= by + 17 && mouseY <= by + 31) {
                r[1] = 1;
            }
            if (mouseY >= by + 34 && mouseY <= by + 48) {
                r[2] = 1;
            }
        }
        return r;
    }

    private List<? extends Module> filteredList() {
        List<? extends Module> base = category == 1
                ? JarVibeClient.modules.hudModules()
                : (category == 2 ? JarVibeClient.modules.featureModules() : JarVibeClient.modules.list());
        String q = searchText.toString().toLowerCase(Locale.ROOT);
        if (q.isEmpty()) {
            return base;
        }
        List<Module> out = new ArrayList<>();
        for (Module m : base) {
            if (m.name.toLowerCase(Locale.ROOT).contains(q)
                    || DESCRIPTIONS.getOrDefault(m.name, "").toLowerCase(Locale.ROOT).contains(q)) {
                out.add(m);
            }
        }
        return out;
    }

    private int cardColumns() {
        int innerW = contentW() - 8;
        return innerW >= 130 ? 2 : 1;
    }

    private int modsContentH() {
        List<? extends Module> list = filteredList();
        int cols = cardColumns();
        int rows = (list.size() + cols - 1) / cols;
        return rows * CARD_H + 26;
    }

    private void renderMods(GuiGraphics g, int mouseX, int mouseY, int accent) {
        int cx = contentX();
        int cw = contentW();
        int ct = contentTop();
        int ah = availH();

        int searchH = 11;
        boolean sHover = mouseX >= cx + 4 && mouseX <= cx + cw - 8 && mouseY >= ct && mouseY <= ct + searchH;
        g.fill(cx + 4, ct, cx + cw - 8, ct + searchH, 0xFF0D0B09);
        g.renderOutline(cx + 4, ct, cw - 12, searchH, searchFocus == 1 ? accent : JarVibeClient.PANEL_LINE);
        String shown = searchText.length() > 0 ? searchText.toString() : "Search";
        g.drawString(font, shown + (searchFocus == 1 && (System.currentTimeMillis() / 400) % 2 == 0 ? "_" : ""),
                cx + 8, ct + 2, searchText.length() > 0 ? JarVibeClient.TEXT : JarVibeClient.MUTED, true);
        int y = ct + searchH + 3;

        String[] chips = {"ALL", "HUD", "FEATURES"};
        int chipX = cx + 4;
        for (int i = 0; i < chips.length; i++) {
            int chipW = font.width(chips[i]) + 10;
            boolean active = category == i;
            boolean hover = mouseX >= chipX && mouseX < chipX + chipW && mouseY >= y && mouseY < y + 11;
            g.fill(chipX, y, chipX + chipW, y + 11, active ? accent : (hover ? 0xFF241F1A : 0xFF100E0C));
            g.drawCenteredString(font, chips[i], chipX + chipW / 2, y + 2, active ? 0xFF0C0B0A : JarVibeClient.MUTED);
            chipX += chipW + 4;
        }
        y += 15;

        List<? extends Module> list = filteredList();
        int cols = cardColumns();
        int gridH = ah - (y - ct);
        int contentH = ((list.size() + cols - 1) / cols) * CARD_H;
        scrollY = clampScroll(scrollY, contentH, gridH);

        int cardW = (cw - 8 - (cols - 1) * 4) / cols - 4;
        g.enableScissor(cx + 1, y, cx + cw - 4, y + gridH);
        for (int i = 0; i < list.size(); i++) {
            int col = i % cols;
            int row = i / cols;
            int cardX = cx + 4 + col * (cardW + 4);
            int cardY = y + row * CARD_H - scrollY;
            if (cardY + CARD_H < y || cardY > y + gridH) {
                continue;
            }
            renderCard(g, mouseX, mouseY, cardX, cardY, cardW, list.get(i), accent);
        }
        g.disableScissor();

        if (contentH > gridH) {
            int barX = cx + cw - 3;
            g.fill(barX, y, barX + 2, y + gridH, 0xFF241F1A);
            int thumbH = Math.max(10, gridH * gridH / contentH);
            int thumbY = y + (gridH - thumbH) * scrollY / Math.max(1, contentH - gridH);
            g.fill(barX, thumbY, barX + 2, thumbY + thumbH, accent);
        }
    }

    private void renderCard(GuiGraphics g, int mouseX, int mouseY, int x, int y, int w, Module module, int accent) {
        boolean hover = mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + CARD_H - 2;
        g.fill(x, y, x + w, y + CARD_H - 2, hover ? 0xFF221E19 : JarVibeClient.ROW_BG);
        g.fill(x, y, x + w, y + 1, module.enabled ? accent : JarVibeClient.PANEL_LINE);
        g.fill(x, y, x + 2, y + CARD_H - 2, module.enabled ? accent : JarVibeClient.PANEL_LINE);

        g.drawString(font, module.name, x + 5, y + 4, JarVibeClient.TEXT, true);

        int pillW = PILL_W;
        int pillH = 9;
        int pillX = x + w - pillW - 4;
        int pillY = y + 3;
        g.fill(pillX, pillY, pillX + pillW, pillY + pillH,
                module.enabled ? accent : 0xFF241F1A);
        g.drawCenteredString(font, module.enabled ? "ON" : "OFF", pillX + pillW / 2, pillY + 1,
                module.enabled ? 0xFF0C0B0A : JarVibeClient.MUTED);

        int bindX = pillX - BIND_W - 4;
        boolean bindHover = mouseX >= bindX && mouseX <= bindX + BIND_W && mouseY >= pillY && mouseY <= pillY + pillH;
        g.fill(bindX, pillY, bindX + BIND_W, pillY + pillH,
                bindingModule == module ? accent : (bindHover ? 0xFF3A342C : 0xFF241F1A));
        g.drawCenteredString(font, module.keyLabel(), bindX + BIND_W / 2, pillY + 1,
                bindingModule == module ? 0xFF0C0B0A : (module.keyCode > 0 ? accent : JarVibeClient.MUTED));

        String desc = DESCRIPTIONS.getOrDefault(module.name, "");
        int maxDescW = w - 10;
        if (font.width(desc) > maxDescW) {
            while (desc.length() > 1 && font.width(desc + "...") > maxDescW) {
                desc = desc.substring(0, desc.length() - 1);
            }
            desc = desc + "...";
        }
        g.drawString(font, desc, x + 5, y + 17, JarVibeClient.MUTED, true);
    }

    private void renderSettings(GuiGraphics g, int mouseX, int mouseY, int accent) {
        int cx = contentX();
        int ct = contentTop();
        scrollY = clampScroll(scrollY, 150, availH());
        int y = ct - scrollY;
        int x = cx + 5;

        g.drawString(font, "Accent Color", x, y, accent, true);
        y += 12;
        int step = Math.max(14, (contentW() - 20) / 7);
        int swW = step - 3;
        int swH = Math.max(10, swW * 2 / 3);
        for (int i = 0; i < JarVibeClient.ACCENTS.length; i++) {
            int swX = x + (i % 7) * step;
            int swY = y + (i / 7) * (swH + 4);
            boolean hover = mouseX >= swX && mouseX <= swX + swW && mouseY >= swY && mouseY <= swY + swH;
            g.fill(swX, swY, swX + swW, swY + swH, JarVibeClient.ACCENTS[i]);
            if (JarVibeClient.accentIndex == i) {
                g.fill(swX, swY + swH - 2, swX + swW, swY + swH, JarVibeClient.TEXT);
            } else if (hover) {
                g.fill(swX, swY, swX + swW, swY + swH, 0x40FFFFFF);
            }
        }
        y += (swH + 4) * 2 + 6;

        int resetW = Math.min(130, contentW() - 14);
        boolean editHover = mouseX >= x && mouseX <= x + resetW && mouseY >= y && mouseY <= y + 15;
        g.fill(x, y, x + resetW, y + 15, editHover ? 0xFF3A342C : JarVibeClient.ROW_BG);
        g.fill(x, y, x + 2, y + 15, accent);
        g.drawString(font, "Edit HUD Layout", x + 8, y + 4, JarVibeClient.TEXT, true);
        y += 18;
        boolean resetHover = mouseX >= x && mouseX <= x + resetW && mouseY >= y && mouseY <= y + 15;
        g.fill(x, y, x + resetW, y + 15, resetHover ? 0xFF3A342C : JarVibeClient.ROW_BG);
        g.fill(x, y, x + 2, y + 15, accent);
        g.drawString(font, "Reset HUD Layout", x + 8, y + 4, JarVibeClient.TEXT, true);
        y += 20;

        g.drawString(font, "Menu key: Right Shift", x, y, JarVibeClient.MUTED, true);
        y += 11;
        g.drawString(font, "Wallpaper: config/jar-vibe/wallpaper.png", x, y, JarVibeClient.MUTED, true);
        y += 11;
        g.drawString(font, "Config: config/jar-vibe/config.json", x, y, JarVibeClient.MUTED, true);
        y += 13;
        g.drawString(font, "works on Pojav / mobile launchers", x, y, JarVibeClient.MUTED, false);
    }

    static void drawLogo(GuiGraphics g, int centerX, int centerY, float scale, int accent) {
        String a = "JV";
        String b = "IBE";
        int totalW = (int) ((fontStatic().width(a) + fontStatic().width(b) + 1) * scale);
        int x0 = centerX - totalW / 2;
        int y0 = centerY - (int) (4 * scale);
        g.pose().pushMatrix();
        g.pose().scale(scale, scale);
        int sx = (int) (x0 / scale);
        int sy = (int) (y0 / scale);
        g.drawString(fontStatic(), a, sx + 1, sy + 1, 0xFF000000, true);
        g.drawString(fontStatic(), a, sx, sy, accent, true);
        int bx = sx + fontStatic().width(a) + 1;
        g.drawString(fontStatic(), b, bx + 1, sy + 1, 0xFF000000, true);
        g.drawString(fontStatic(), b, bx, sy, 0xFFF3EFE8, true);
        g.pose().popMatrix();
        g.fill(centerX - totalW / 2, y0 + (int) (9 * scale) + 1, centerX + totalW / 2, y0 + (int) (9 * scale) + 2, accent);
    }

    private static net.minecraft.client.gui.Font fontStatic() {
        return Minecraft.getInstance().font;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        int mouseX = (int) event.x();
        int mouseY = (int) event.y();
        layoutWindow();
        if (System.currentTimeMillis() - openTime < 350) {
            return true;
        }
        int ct = contentTop();
        int ah = availH();

        if (mouseX < winX || mouseX >= winX + winW || mouseY < winY || mouseY >= winY + winH) {
            return true;
        }

        int closeX = winX + winW - 13;
        if (mouseY >= winY + 2 && mouseY < winY + HEADER_H && mouseX >= closeX && mouseX <= closeX + 10) {
            onClose();
            return true;
        }
        if (mouseY >= winY && mouseY < winY + HEADER_H && mouseX < closeX && mouseX >= contentX()) {
            windowDragging = true;
            dragStartX = mouseX;
            dragStartY = mouseY;
            dragStartWinX = winX;
            dragStartWinY = winY;
            return true;
        }

        if (mouseX >= winX && mouseX < contentX() && mouseY > winY && mouseY < winY + winH - 1) {
            for (int i = 0; i < 3; i++) {
                int iy = winY + 3 + i * 20;
                if (mouseY >= iy && mouseY < iy + 16) {
                    if (selectedTab != i) {
                        scrollY = 0;
                        searchFocus = 0;
                    }
                    selectedTab = i;
                    return true;
                }
            }
            return true;
        }

        if (bindingModule != null) {
            return true;
        }

        if (selectedTab == PAGE_HOME) {
            int bw = Math.min(130, contentW() - 12);
            int bx = contentX() + contentW() / 2 - bw / 2;
            int by = winY + 62;
            if (mouseX >= bx && mouseX <= bx + bw) {
                if (mouseY >= by && mouseY <= by + 14) {
                    selectedTab = PAGE_MODS;
                    scrollY = 0;
                    return true;
                }
                if (mouseY >= by + 17 && mouseY <= by + 31) {
                    onClose();
                    com.jarvibe.hud.HudLayoutEditor.active = true;
                    Toasts.add("Edit HUD: drag panels, tap DONE");
                    return true;
                }
                if (mouseY >= by + 34 && mouseY <= by + 48) {
                    selectedTab = PAGE_SETTINGS;
                    scrollY = 0;
                    return true;
                }
            }
            return true;
        }

        if (selectedTab == PAGE_MODS) {
            int cx = contentX();
            int cw = contentW();
            int searchH = 11;
            if (mouseY >= ct && mouseY <= ct + searchH && mouseX >= cx + 4 && mouseX <= cx + cw - 8) {
                searchFocus = 1;
                return true;
            }
            searchFocus = 0;
            int y = ct + searchH + 3;
            int chipX = cx + 4;
            String[] chips = {"ALL", "HUD", "FEATURES"};
            for (int i = 0; i < chips.length; i++) {
                int chipW = font.width(chips[i]) + 10;
                if (mouseX >= chipX && mouseX < chipX + chipW && mouseY >= y && mouseY < y + 11) {
                    category = i;
                    scrollY = 0;
                    return true;
                }
                chipX += chipW + 4;
            }
            y += 15;

            List<? extends Module> list = filteredList();
            int cols = cardColumns();
            int cardW = (cw - 8 - (cols - 1) * 4) / cols - 4;
            int gridH = ah - (y - ct);
            for (int i = 0; i < list.size(); i++) {
                int col = i % cols;
                int row = i / cols;
                int cardX = cx + 4 + col * (cardW + 4);
                int cardY = y + row * CARD_H - scrollY;
                if (mouseX >= cardX && mouseX < cardX + cardW && mouseY >= cardY && mouseY < cardY + CARD_H - 2) {
                    Module module = list.get(i);
                    int pillX = cardX + cardW - PILL_W - 4;
                    int pillY = cardY + 3;
                    int pillH = 9;
                    int bindX = pillX - BIND_W - 4;
                    if (mouseX >= bindX && mouseX <= bindX + BIND_W && mouseY >= pillY && mouseY <= pillY + pillH) {
                        bindingModule = module;
                        return true;
                    }
                    module.toggle();
                    Config.save(JarVibeClient.modules);
                    return true;
                }
            }
            scrollDragging = true;
            scrollDragStartY = mouseY;
            scrollDragStartScroll = scrollY;
            return true;
        }

        int y = ct - scrollY + 12;
        int x = contentX() + 5;
        int step = Math.max(14, (contentW() - 20) / 7);
        int swW = step - 3;
        int swH = Math.max(10, swW * 2 / 3);
        for (int i = 0; i < JarVibeClient.ACCENTS.length; i++) {
            int swX = x + (i % 7) * step;
            int swY = y + (i / 7) * (swH + 4);
            if (mouseX >= swX && mouseX <= swX + swW && mouseY >= swY && mouseY <= swY + swH) {
                JarVibeClient.accentIndex = i;
                Config.save(JarVibeClient.modules);
                return true;
            }
        }
        int resetY = y + (swH + 4) * 2 + 6;
        int resetW = Math.min(130, contentW() - 14);
        if (mouseX >= x && mouseX <= x + resetW && mouseY >= resetY && mouseY <= resetY + 15) {
            onClose();
            com.jarvibe.hud.HudLayoutEditor.active = true;
            Toasts.add("Edit HUD: drag panels, tap DONE");
            return true;
        }
        if (mouseX >= x && mouseX <= x + resetW && mouseY >= resetY + 18 && mouseY <= resetY + 33) {
            com.jarvibe.hud.HudLayoutEditor.autoArrange(JarVibeClient.modules.hudModules(), width, height);
            Config.save(JarVibeClient.modules);
            Toasts.add("HUD layout reset");
            return true;
        }
        return true;
    }

    private void resetHudLayout() {
        com.jarvibe.hud.HudLayoutEditor.autoArrange(JarVibeClient.modules.hudModules(), width, height);
    }

    private int clampScroll(int value, int contentH, int availH) {
        return Math.max(0, Math.min(value, Math.max(0, contentH - availH)));
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int contentH = selectedTab == PAGE_MODS ? modsContentH() : (selectedTab == PAGE_SETTINGS ? 150 : 0);
        this.scrollY = clampScroll(this.scrollY - (int) (scrollY * 28), contentH, availH());
        return true;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        int mouseX = (int) event.x();
        int mouseY = (int) event.y();
        if (windowDragging) {
            winX = Math.max(0, Math.min(dragStartWinX + (mouseX - dragStartX), width - winW));
            winY = Math.max(0, Math.min(dragStartWinY + (mouseY - dragStartY), height - winH));
            return true;
        }
        if (scrollDragging && selectedTab == PAGE_MODS) {
            int ct = contentTop();
            int ah = availH();
            int gridH = ah - 26;
            int contentH = modsContentH() - 26;
            scrollY = clampScroll(scrollDragStartScroll - (mouseY - scrollDragStartY), contentH, gridH);
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (windowDragging) {
            windowDragging = false;
            return true;
        }
        if (scrollDragging) {
            scrollDragging = false;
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
        if (searchFocus == 1 && selectedTab == PAGE_MODS) {
            int key = event.key();
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                searchFocus = 0;
                return true;
            }
            if (key == GLFW.GLFW_KEY_BACKSPACE) {
                if (searchText.length() > 0) {
                    searchText.setLength(searchText.length() - 1);
                }
                scrollY = 0;
                return true;
            }
            if (key == GLFW.GLFW_KEY_SPACE) {
                searchText.append(' ');
                scrollY = 0;
                return true;
            }
            if (key >= GLFW.GLFW_KEY_A && key <= GLFW.GLFW_KEY_Z) {
                searchText.append((char) ('a' + (key - GLFW.GLFW_KEY_A)));
                scrollY = 0;
                return true;
            }
            if (key >= GLFW.GLFW_KEY_0 && key <= GLFW.GLFW_KEY_9) {
                searchText.append((char) ('0' + (key - GLFW.GLFW_KEY_0)));
                scrollY = 0;
                return true;
            }
            return true;
        }
        if (event.key() == GLFW.GLFW_KEY_RIGHT_SHIFT || event.key() == GLFW.GLFW_KEY_ESCAPE) {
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
