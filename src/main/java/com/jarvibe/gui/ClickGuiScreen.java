package com.jarvibe.gui;

import com.jarvibe.JarVibeClient;
import com.jarvibe.config.Config;
import com.jarvibe.module.HudModule;
import com.jarvibe.module.Module;
import com.jarvibe.util.ClickCounter;
import com.jarvibe.util.Toasts;
import com.jarvibe.util.Ui;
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

    private static final int SIDEBAR_W = 56;
    private static final int HEADER_H = 16;
    private static final int CARD_H = 30;
    private static final int BIND_W = 22;

    private static final String[] PAGE_NAMES = {"Home", "Mods", "Settings"};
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
        winW = Math.min(250, Math.max(120, width - 10));
        winH = Math.min(190, Math.max(70, height - 8));
        if (!positioned) {
            positioned = true;
            winX = Math.max(4, (width - winW) / 2);
            winY = Math.max(4, (height - winH) / 2);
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

    private int sidebarItemY(int i) {
        return winY + HEADER_H + 4 + i * 20;
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        layoutWindow();
        int accent = JarVibeClient.getAccent();

        g.fill(0, 0, width, height, 0xA60B0B0E);
        Ui.roundRect(g, winX + 2, winY + 3, winW, winH, 8, 0x66000000);
        Ui.roundRect(g, winX, winY, winW, winH, 8, 0xF41B1B1F);
        Ui.roundRect(g, winX, winY, winW, 1, 0, accent);

        long sinceOpen = System.currentTimeMillis() - openTime;
        if (sinceOpen < 300) {
            float t = sinceOpen / 300.0F;
            int alpha = (int) (0xF4 * (1.0F - t));
            drawLogo(g, winX + winW / 2, winY + winH / 2 - 8, winW >= 180 ? 2.0F : 1.5F, accent);
            Ui.roundRect(g, winX, winY, winW, winH, 8, (alpha << 24) | 0x1B1B1F);
            return;
        }

        Ui.roundRect(g, winX + 1, winY + 1, SIDEBAR_W - 1, winH - 2, 7, 0xFF141416);

        String[] names = {"Home", "Mods", "Settings"};
        for (int i = 0; i < names.length; i++) {
            int ix = winX + 3;
            int iy = sidebarItemY(i);
            int iw = SIDEBAR_W - 6;
            boolean active = selectedTab == i;
            boolean hover = Ui.inRect(mouseX, mouseY, ix, iy, iw, 16);
            if (active) {
                Ui.roundRect(g, ix, iy, iw, 16, 4, (accent & 0x00FFFFFF) | 0x2E000000);
            } else if (hover) {
                Ui.roundRect(g, ix, iy, iw, 16, 4, 0x22FFFFFF);
            }
            drawGlyph(g, ix + 3, iy + 4, i, active ? accent : (hover ? 0xFFC9C4BC : 0xFF7B766E));
            g.drawString(font, names[i], ix + 14, iy + 4,
                    active ? JarVibeClient.TEXT : (hover ? 0xFFC9C4BC : 0xFF8B867E), false);
        }
        String ver = "v" + JarVibeClient.VERSION;
        g.drawString(font, ver, winX + 4, winY + winH - 10, 0xFF5F5B54, false);

        g.drawString(font, PAGE_NAMES[selectedTab], contentX() + 6, winY + 4, accent, true);
        int closeX = winX + winW - 14;
        boolean closeHover = Ui.inRect(mouseX, mouseY, closeX, winY + 3, 11, 11);
        Ui.roundRect(g, closeX, winY + 3, 11, 11, 3, closeHover ? 0xFFFF5566 : 0xFF26262B);
        g.drawCenteredString(font, "X", closeX + 6, winY + 5, closeHover ? 0xFFFFFFFF : JarVibeClient.TEXT);

        if (selectedTab == PAGE_HOME) {
            renderHome(g, mouseX, mouseY, accent);
        } else if (selectedTab == PAGE_MODS) {
            renderMods(g, mouseX, mouseY, accent);
        } else {
            renderSettings(g, mouseX, mouseY, accent);
        }
    }

    private void drawGlyph(GuiGraphics g, int x, int y, int page, int color) {
        if (page == PAGE_HOME) {
            g.fill(x + 3, y + 2, x + 5, y + 8, color);
            g.fill(x + 2, y + 1, x + 6, y + 2, color);
            g.fill(x + 5, y + 3, x + 7, y + 8, color);
        } else if (page == PAGE_MODS) {
            g.fill(x + 2, y + 1, x + 5, y + 4, color);
            g.fill(x + 6, y + 1, x + 9, y + 4, color);
            g.fill(x + 2, y + 5, x + 5, y + 8, color);
            g.fill(x + 6, y + 5, x + 9, y + 8, color);
        } else {
            g.fill(x + 3, y + 1, x + 5, y + 8, color);
            g.fill(x + 1, y + 3, x + 7, y + 5, color);
        }
    }

    private void renderHome(GuiGraphics g, int mouseX, int mouseY, int accent) {
        int cx = contentX() + contentW() / 2;
        drawLogo(g, cx, winY + 24, contentW() >= 130 ? 2.0F : 1.5F, accent);
        g.drawCenteredString(font, "Fabric client · Minecraft "
                        + (minecraft != null ? minecraft.getLaunchedVersion() : "1.21.11"),
                cx, winY + 44, 0xFF8B867E);
        int enabledCount = 0;
        for (Module m : JarVibeClient.modules.all()) {
            if (m.enabled) {
                enabledCount++;
            }
        }
        g.drawCenteredString(font, JarVibeClient.modules.all().size() + " modules · " + enabledCount + " enabled",
                cx, winY + 54, JarVibeClient.TEXT);

        int bw = Math.min(132, contentW() - 12);
        int bx = cx - bw / 2;
        int by = winY + 64;
        int[] hovers = hoverState(mouseX, mouseY, bx, by, bw);
        Ui.roundRect(g, bx, by, bw, 14, 4, hovers[0] == 1 ? brighten(accent) : accent);
        g.drawCenteredString(font, "OPEN MODS", cx, by + 3, 0xFF0E0E11);
        by += 17;
        Ui.roundRect(g, bx, by, bw, 14, 4, hovers[1] == 1 ? 0xFF323238 : 0xFF26262B);
        g.drawCenteredString(font, "EDIT HUD LAYOUT", cx, by + 3, JarVibeClient.TEXT);
        by += 17;
        Ui.roundRect(g, bx, by, bw, 14, 4, hovers[2] == 1 ? 0xFF323238 : 0xFF26262B);
        g.drawCenteredString(font, "SETTINGS", cx, by + 3, JarVibeClient.TEXT);
        g.drawCenteredString(font, "Right Shift closes", cx, winY + winH - 10, 0xFF5F5B54);
    }

    private int brighten(int color) {
        int r = Math.min(255, ((color >> 16) & 0xFF) + 30);
        int gr = Math.min(255, ((color >> 8) & 0xFF) + 30);
        int b = Math.min(255, (color & 0xFF) + 30);
        return 0xFF000000 | (r << 16) | (gr << 8) | b;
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
        return rows * CARD_H + 28;
    }

    private void renderMods(GuiGraphics g, int mouseX, int mouseY, int accent) {
        int cx = contentX();
        int cw = contentW();
        int ct = contentTop();
        int ah = availH();

        int searchH = 12;
        boolean sHover = Ui.inRect(mouseX, mouseY, cx + 4, ct, cw - 8, searchH);
        Ui.roundRect(g, cx + 4, ct, cw - 8, searchH, 4, 0xFF131316);
        Ui.roundOutline(g, cx + 4, ct, cw - 8, searchH, 4,
                searchFocus == 1 ? accent : (sHover ? 0xFF3A3A41 : 0xFF26262B));
        String shown = searchText.length() > 0 ? searchText.toString() : "Search modules...";
        g.drawString(font, shown + (searchFocus == 1 && (System.currentTimeMillis() / 400) % 2 == 0 ? "_" : ""),
                cx + 8, ct + 2, searchText.length() > 0 ? JarVibeClient.TEXT : 0xFF6B6770, false);
        int y = ct + searchH + 3;

        String[] chips = {"ALL", "HUD", "FEATURES"};
        int chipX = cx + 4;
        for (int i = 0; i < chips.length; i++) {
            int chipW = font.width(chips[i]) + 10;
            boolean active = category == i;
            boolean hover = Ui.inRect(mouseX, mouseY, chipX, y, chipW, 11);
            Ui.roundRect(g, chipX, y, chipW, 11, 5,
                    active ? accent : (hover ? 0xFF323238 : 0xFF1F1F23));
            g.drawCenteredString(font, chips[i], chipX + chipW / 2, y + 2,
                    active ? 0xFF0E0E11 : 0xFF9A968E);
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
            Ui.roundRect(g, barX, y, 2, gridH, 1, 0xFF26262B);
            int thumbH = Math.max(10, gridH * gridH / contentH);
            int thumbY = y + (gridH - thumbH) * scrollY / Math.max(1, contentH - gridH);
            Ui.roundRect(g, barX, thumbY, 2, thumbH, 1, accent);
        }
    }

    private void renderCard(GuiGraphics g, int mouseX, int mouseY, int x, int y, int w, Module module, int accent) {
        boolean hover = Ui.inRect(mouseX, mouseY, x, y, w, CARD_H - 2);
        Ui.roundRect(g, x, y, w, CARD_H - 2, 4, hover ? 0xFF26262C : 0xFF202024);
        if (module.enabled) {
            Ui.roundRect(g, x, y, 2, CARD_H - 2, 1, accent);
        }

        g.drawString(font, module.name, x + 6, y + 4, JarVibeClient.TEXT, false);

        Ui.pillToggle(g, x + w - 22, y + 4, module.enabled, accent);

        int bindX = x + w - BIND_W - 26;
        int bindY = y + CARD_H - 13;
        boolean bindHover = Ui.inRect(mouseX, mouseY, bindX, bindY, BIND_W, 9);
        Ui.roundRect(g, bindX, bindY, BIND_W, 9, 4,
                bindingModule == module ? accent : (bindHover ? 0xFF3A3A41 : 0xFF2A2A30));
        g.drawCenteredString(font, module.keyLabel(), bindX + BIND_W / 2, bindY + 1,
                bindingModule == module ? 0xFF0E0E11 : (module.keyCode > 0 ? accent : 0xFF7B766E));

        String desc = DESCRIPTIONS.getOrDefault(module.name, "");
        int maxDescW = w - 12;
        if (font.width(desc) > maxDescW) {
            while (desc.length() > 1 && font.width(desc + "...") > maxDescW) {
                desc = desc.substring(0, desc.length() - 1);
            }
            desc = desc + "...";
        }
        g.drawString(font, desc, x + 6, y + 17, 0xFF8B867E, false);
    }

    private void renderSettings(GuiGraphics g, int mouseX, int mouseY, int accent) {
        int cx = contentX();
        int ct = contentTop();
        scrollY = clampScroll(scrollY, 150, availH());
        int y = ct - scrollY;
        int x = cx + 6;

        g.drawString(font, "Accent Color", x, y, accent, false);
        y += 12;
        int step = Math.max(14, (contentW() - 20) / 7);
        int swW = step - 3;
        int swH = Math.max(10, swW * 2 / 3);
        for (int i = 0; i < JarVibeClient.ACCENTS.length; i++) {
            int swX = x + (i % 7) * step;
            int swY = y + (i / 7) * (swH + 4);
            boolean hover = Ui.inRect(mouseX, mouseY, swX, swY, swW, swH);
            Ui.roundRect(g, swX, swY, swW, swH, 3, JarVibeClient.ACCENTS[i]);
            if (JarVibeClient.accentIndex == i) {
                Ui.roundOutline(g, swX - 1, swY - 1, swW + 2, swH + 2, 3, JarVibeClient.TEXT);
            } else if (hover) {
                Ui.roundRect(g, swX, swY, swW, swH, 3, 0x40FFFFFF);
            }
        }
        y += (swH + 4) * 2 + 6;

        int resetW = Math.min(132, contentW() - 14);
        boolean editHover = Ui.inRect(mouseX, mouseY, x, y, resetW, 15);
        Ui.roundRect(g, x, y, resetW, 15, 4, editHover ? 0xFF323238 : 0xFF26262B);
        g.drawString(font, "Edit HUD Layout", x + 8, y + 4, JarVibeClient.TEXT, false);
        y += 18;
        boolean resetHover = Ui.inRect(mouseX, mouseY, x, y, resetW, 15);
        Ui.roundRect(g, x, y, resetW, 15, 4, resetHover ? 0xFF323238 : 0xFF26262B);
        g.drawString(font, "Reset HUD Layout", x + 8, y + 4, JarVibeClient.TEXT, false);
        y += 20;

        g.drawString(font, "Menu key: Right Shift", x, y, 0xFF8B867E, false);
        y += 11;
        g.drawString(font, "Wallpaper: config/jar-vibe/wallpaper.png", x, y, 0xFF8B867E, false);
        y += 11;
        g.drawString(font, "Config: config/jar-vibe/config.json", x, y, 0xFF8B867E, false);
        y += 13;
        g.drawString(font, "works on Pojav / mobile launchers", x, y, 0xFF5F5B54, false);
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
        Ui.roundRect(g, centerX - totalW / 2, y0 + (int) (9 * scale) + 1, totalW, 1, 0, accent);
    }

    private static net.minecraft.client.gui.Font fontStatic() {
        return Minecraft.getInstance().font;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        int mouseX = (int) event.x();
        int mouseY = (int) event.y();
        layoutWindow();
        if (System.currentTimeMillis() - openTime < 300) {
            return true;
        }
        int ct = contentTop();
        int ah = availH();

        if (mouseX < winX || mouseX >= winX + winW || mouseY < winY || mouseY >= winY + winH) {
            return true;
        }

        int closeX = winX + winW - 14;
        if (Ui.inRect(mouseX, mouseY, closeX, winY + 3, 11, 11)) {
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
                int iy = sidebarItemY(i);
                if (Ui.inRect(mouseX, mouseY, winX + 3, iy, SIDEBAR_W - 6, 16)) {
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
            int bw = Math.min(132, contentW() - 12);
            int bx = contentX() + contentW() / 2 - bw / 2;
            int by = winY + 64;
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
            int searchH = 12;
            if (Ui.inRect(mouseX, mouseY, cx + 4, ct, cw - 8, searchH)) {
                searchFocus = 1;
                return true;
            }
            searchFocus = 0;
            int y = ct + searchH + 3;
            int chipX = cx + 4;
            String[] chips = {"ALL", "HUD", "FEATURES"};
            for (int i = 0; i < chips.length; i++) {
                int chipW = font.width(chips[i]) + 10;
                if (Ui.inRect(mouseX, mouseY, chipX, y, chipW, 11)) {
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
                if (Ui.inRect(mouseX, mouseY, cardX, cardY, cardW, CARD_H - 2)) {
                    Module module = list.get(i);
                    int bindX = cardX + cardW - BIND_W - 26;
                    int bindY = cardY + CARD_H - 13;
                    if (Ui.inRect(mouseX, mouseY, bindX, bindY, BIND_W, 9)) {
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
        int x = contentX() + 6;
        int step = Math.max(14, (contentW() - 20) / 7);
        int swW = step - 3;
        int swH = Math.max(10, swW * 2 / 3);
        for (int i = 0; i < JarVibeClient.ACCENTS.length; i++) {
            int swX = x + (i % 7) * step;
            int swY = y + (i / 7) * (swH + 4);
            if (Ui.inRect(mouseX, mouseY, swX, swY, swW, swH)) {
                JarVibeClient.accentIndex = i;
                Config.save(JarVibeClient.modules);
                return true;
            }
        }
        int resetY = y + (swH + 4) * 2 + 6;
        int resetW = Math.min(132, contentW() - 14);
        if (Ui.inRect(mouseX, mouseY, x, resetY, resetW, 15)) {
            onClose();
            com.jarvibe.hud.HudLayoutEditor.active = true;
            Toasts.add("Edit HUD: drag panels, tap DONE");
            return true;
        }
        if (Ui.inRect(mouseX, mouseY, x, resetY + 18, resetW, 15)) {
            com.jarvibe.hud.HudLayoutEditor.autoArrange(JarVibeClient.modules.hudModules(), width, height);
            Config.save(JarVibeClient.modules);
            Toasts.add("HUD layout reset");
            return true;
        }
        return true;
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
            int gridH = ah - 28;
            int contentH = modsContentH() - 28;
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
