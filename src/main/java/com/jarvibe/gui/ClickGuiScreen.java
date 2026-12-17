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
import java.util.Locale;
import java.util.Map;

public class ClickGuiScreen extends Screen {
    private static final int HEADER_H = 16;
    private static final int TAB_H = 16;
    private static final int ROW_H = 24;
    private static final int TOGGLE_W = 26;
    private static final int BIND_W = 34;

    private static final String[] TABS = {"Modules", "Performance", "Settings"};
    public static int selectedTab = 0;

    private static final Map<String, String> DESCRIPTIONS = Map.ofEntries(
            Map.entry("Watermark", "Client branding overlay"),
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
            Map.entry("Health", "Current and max hearts"),
            Map.entry("Hunger", "Food points out of 20"),
            Map.entry("Saturation", "Saturation level"),
            Map.entry("Air", "Breath bubbles while underwater"),
            Map.entry("XP Level", "Current experience level"),
            Map.entry("XP Progress", "Progress to next level"),
            Map.entry("Held Item", "Name of the item in your main hand"),
            Map.entry("Offhand", "Item in your offhand"),
            Map.entry("Item Count", "Stack size of held item"),
            Map.entry("Arrows", "Arrows in your inventory"),
            Map.entry("Totems", "Totems of Undying you carry"),
            Map.entry("Compass", "Cardinal direction and degrees"),
            Map.entry("Look", "Yaw and pitch angles"),
            Map.entry("Block Light", "Light level at your position, red when mobs can spawn"),
            Map.entry("Block Below", "Block you are standing on"),
            Map.entry("Block XYZ", "Block-precision coordinates"),
            Map.entry("Chunk", "Chunk coordinates"),
            Map.entry("Nether Coords", "Nether/Overworld coordinate conversion"),
            Map.entry("Dimension", "Current dimension"),
            Map.entry("Entities", "Entities within 32 blocks"),
            Map.entry("Players", "Players online on the server"),
            Map.entry("Game Mode", "Your game mode"),
            Map.entry("Team", "Scoreboard team name"),
            Map.entry("Weather", "Clear, rain or thunder"),
            Map.entry("Effects", "Active potion effects"),
            Map.entry("RAM", "Client memory usage"),
            Map.entry("Date", "Real-world date"),
            Map.entry("FPS Boost", "Disables vsync, caps framerate at 260"),
            Map.entry("Low Spec Mode", "Fast graphics, no shadows or vignette, low blend"),
            Map.entry("Clouds Off", "Turns clouds off, big FPS gain"),
            Map.entry("Particles Off", "Blocks world particles"),
            Map.entry("No Menu Blur", "Disables menu background blur, faster menus"),
            Map.entry("No Screen Effects", "Removes hurt and portal screen distortion"),
            Map.entry("Cinematic", "Smooth cinematic camera"),
            Map.entry("Custom Menu", "Menu background from config/jar-vibe/wallpaper.png")
    );

    private int scrollY = 0;
    private boolean scrollDragging = false;
    private int scrollDragStartY = 0;
    private int scrollDragStartScroll = 0;
    private Module bindingModule = null;

    public ClickGuiScreen() {
        super(Component.literal(JarVibeClient.CLIENT_NAME));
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
        renderBackground(g, mouseX, mouseY, partialTick);
        g.fill(0, 0, width, height, 0xD00C0B0A);
        int accent = JarVibeClient.getAccent();

        g.fill(0, 0, width, HEADER_H, 0xFF161411);
        g.fill(0, HEADER_H - 1, width, HEADER_H, accent);
        g.drawString(font, JarVibeClient.CLIENT_NAME.toUpperCase(Locale.ROOT), 6, 4, accent, true);
        g.drawString(font, "v" + JarVibeClient.VERSION, width - font.width("v" + JarVibeClient.VERSION) - 24, 4,
                JarVibeClient.MUTED, true);
        int closeX = width - 18;
        boolean closeHover = mouseX >= closeX && mouseX <= closeX + 14 && mouseY >= 1 && mouseY < HEADER_H - 1;
        g.fill(closeX, 2, closeX + 14, HEADER_H - 2, closeHover ? accent : 0xFF241F1A);
        g.drawCenteredString(font, "X", closeX + 7, 4, closeHover ? 0xFF0C0B0A : JarVibeClient.TEXT);

        int tabY = HEADER_H;
        for (int i = 0; i < TABS.length; i++) {
            int tabW = tabWidth(i);
            int tabX = i == 0 ? 0 : tabEnd(i - 1);
            boolean active = selectedTab == i;
            boolean hover = mouseX >= tabX && mouseX < tabX + tabW && mouseY >= tabY && mouseY < tabY + TAB_H;
            g.fill(tabX, tabY, tabX + tabW, tabY + TAB_H, active ? 0xFF241F1A : (hover ? 0xFF1B1815 : 0xFF100E0C));
            if (active) {
                g.fill(tabX, tabY + TAB_H - 1, tabX + tabW, tabY + TAB_H, accent);
            }
            g.drawString(font, TABS[i], tabX + 6, tabY + 4, active ? accent : JarVibeClient.MUTED, true);
        }
        g.fill(0, tabY + TAB_H - 1, width, tabY + TAB_H, JarVibeClient.PANEL_LINE);

        int contentTop = tabY + TAB_H + 2;
        int availH = height - contentTop - 2;
        List<? extends Module> list = currentList();
        int contentH = list.size() * ROW_H;

        if (selectedTab == 2) {
            renderSettings(g, mouseX, mouseY, contentTop, availH, accent);
            return;
        }

        scrollY = clampScroll(scrollY, contentH, availH);
        g.enableScissor(0, contentTop, width, contentTop + availH);
        for (int i = 0; i < list.size(); i++) {
            Module module = list.get(i);
            int rowY = contentTop + i * ROW_H - scrollY;
            if (rowY + ROW_H < contentTop || rowY > contentTop + availH) {
                continue;
            }
            renderModuleRow(g, mouseX, mouseY, 4, rowY, width - 8, module, accent, true);
        }
        g.disableScissor();

        if (contentH > availH) {
            int barTrackX = width - 3;
            g.fill(barTrackX, contentTop, barTrackX + 2, contentTop + availH, 0xFF241F1A);
            int thumbH = Math.max(12, availH * availH / contentH);
            int thumbY = contentTop + (availH - thumbH) * scrollY / Math.max(1, contentH - availH);
            g.fill(barTrackX, thumbY, barTrackX + 2, thumbY + thumbH, accent);
        }
    }

    private Module renderModuleRow(GuiGraphics g, int mouseX, int mouseY, int x, int rowY,
                                   int rowW, Module module, int accent, boolean interactive) {
        g.fill(x, rowY, x + rowW, rowY + ROW_H - 2, JarVibeClient.ROW_BG);
        g.fill(x, rowY, x + rowW, rowY + 1, JarVibeClient.PANEL_LINE);
        g.fill(x, rowY + ROW_H - 3, x + rowW, rowY + ROW_H - 2, JarVibeClient.PANEL_LINE);
        g.fill(x, rowY, x + 2, rowY + ROW_H - 2, module.enabled ? accent : JarVibeClient.PANEL_LINE);

        String desc = DESCRIPTIONS.getOrDefault(module.name, "");
        g.drawString(font, module.name, x + 8, rowY + 4, JarVibeClient.TEXT, true);
        String descText = desc;
        int maxDescW = rowW - 8 - (TOGGLE_W + BIND_W + 26);
        if (font.width(descText) > maxDescW) {
            while (descText.length() > 1 && font.width(descText + "...") > maxDescW) {
                descText = descText.substring(0, descText.length() - 1);
            }
            descText = descText + "...";
        }
        g.drawString(font, descText, x + 8, rowY + 14, JarVibeClient.MUTED, true);

        int toggleX = x + rowW - TOGGLE_W - 8;
        int toggleY = rowY + 6;
        boolean toggleHover = mouseX >= toggleX && mouseX <= toggleX + TOGGLE_W
                && mouseY >= toggleY && mouseY <= toggleY + 12;
        g.fill(toggleX, toggleY, toggleX + TOGGLE_W, toggleY + 12,
                module.enabled ? accent : (toggleHover ? 0xFF3A342C : 0xFF241F1A));
        g.drawCenteredString(font, module.enabled ? "ON" : "OFF", toggleX + TOGGLE_W / 2, toggleY + 2,
                module.enabled ? 0xFF0C0B0A : JarVibeClient.MUTED);

        int bindX = toggleX - BIND_W - 6;
        boolean bindHover = mouseX >= bindX && mouseX <= bindX + BIND_W
                && mouseY >= toggleY && mouseY <= toggleY + 12;
        g.fill(bindX, toggleY, bindX + BIND_W, toggleY + 12,
                bindingModule == module ? accent : (bindHover ? 0xFF3A342C : 0xFF241F1A));
        String bind = module.keyLabel();
        g.drawCenteredString(font, bind, bindX + BIND_W / 2, toggleY + 2,
                bindingModule == module ? 0xFF0C0B0A : (module.keyCode > 0 ? accent : JarVibeClient.MUTED));
        return module;
    }

    private void renderSettings(GuiGraphics g, int mouseX, int mouseY, int contentTop, int availH, int accent) {
        scrollY = clampScroll(scrollY, 160, availH);
        int x = 4;
        int y = contentTop - scrollY;

        g.drawString(font, "Accent Color", x + 4, y + 2, accent, true);
        y += 14;
        for (int i = 0; i < JarVibeClient.ACCENTS.length; i++) {
            int swX = x + 4 + (i % 7) * 26;
            int swY = y + (i / 7) * 18;
            boolean hover = mouseX >= swX && mouseX <= swX + 22 && mouseY >= swY && mouseY <= swY + 14;
            g.fill(swX, swY, swX + 22, swY + 14, JarVibeClient.ACCENTS[i]);
            if (JarVibeClient.accentIndex == i) {
                g.fill(swX, swY + 12, swX + 22, swY + 14, JarVibeClient.TEXT);
            } else if (hover) {
                g.fill(swX, swY, swX + 22, swY + 14, 0x40FFFFFF);
            }
        }
        y += 40;

        int resetW = Math.min(150, width - 12);
        boolean resetHover = mouseX >= x + 4 && mouseX <= x + 4 + resetW
                && mouseY >= y && mouseY <= y + 16;
        g.fill(x + 4, y, x + 4 + resetW, y + 16, resetHover ? 0xFF3A342C : JarVibeClient.ROW_BG);
        g.fill(x + 4, y, x + 6, y + 16, accent);
        g.drawString(font, "Reset HUD Layout", x + 12, y + 4, JarVibeClient.TEXT, true);
        y += 22;

        g.drawString(font, "Menu key: Right Shift (rebind in Options > Controls)", x + 4, y + 2, JarVibeClient.MUTED, true);
        y += 12;
        g.drawString(font, "Wallpaper: drop PNG in .minecraft/config/jar-vibe/", x + 4, y + 2, JarVibeClient.MUTED, true);
        y += 12;
        g.drawString(font, " then enable Custom Menu in Performance", x + 4, y + 2, JarVibeClient.MUTED, true);
        y += 14;
        g.drawString(font, "Config saved in config/jar-vibe/config.json", x + 4, y + 2, JarVibeClient.MUTED, true);
        y += 14;
        g.drawString(font, CLIENT_FOOTER, x + 4, y + 2, JarVibeClient.MUTED, false);
    }

    private static final String CLIENT_FOOTER = "works on Pojav / mobile launchers";

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        double mouseX = event.x();
        double mouseY = event.y();
        int accent = JarVibeClient.getAccent();
        int contentTop = HEADER_H + TAB_H + 2;

        if (mouseY >= 1 && mouseY < HEADER_H - 1 && mouseX >= width - 18 && mouseX <= width - 4) {
            onClose();
            return true;
        }
        if (mouseY >= HEADER_H && mouseY < HEADER_H + TAB_H) {
            for (int i = 0; i < TABS.length; i++) {
                int tabX = i == 0 ? 0 : tabEnd(i - 1);
                if (mouseX >= tabX && mouseX < tabEnd(i)) {
                    selectedTab = i;
                    scrollY = 0;
                    return true;
                }
            }
            return true;
        }

        if (bindingModule != null) {
            return true;
        }

        if (selectedTab == 2) {
            int y = contentTop - scrollY + 14;
            for (int i = 0; i < JarVibeClient.ACCENTS.length; i++) {
                int swX = 8 + (i % 7) * 26;
                int swY = y + (i / 7) * 18;
                if (mouseX >= swX && mouseX <= swX + 22 && mouseY >= swY && mouseY <= swY + 14) {
                    JarVibeClient.accentIndex = i;
                    Config.save(JarVibeClient.modules);
                    return true;
                }
            }
            int resetY = y + 40;
            int resetW = Math.min(150, width - 12);
            if (mouseX >= 8 && mouseX <= 8 + resetW && mouseY >= resetY && mouseY <= resetY + 16) {
                resetHudLayout();
                Toasts.add("HUD layout reset");
                Config.save(JarVibeClient.modules);
                return true;
            }
            return true;
        }

        List<? extends Module> list = currentList();
        int index = (int) ((mouseY - contentTop + scrollY) / ROW_H);
        if (index >= 0 && index < list.size() && mouseX >= 4 && mouseX <= width - 4) {
            int rowY = contentTop + index * ROW_H - scrollY;
            if (mouseY >= rowY && mouseY < rowY + ROW_H - 2) {
                Module module = list.get(index);
                int rowW = width - 8;
                int toggleX = 4 + rowW - TOGGLE_W - 8;
                int bindX = toggleX - BIND_W - 6;
                if (mouseX >= bindX && mouseX <= bindX + BIND_W && mouseY >= rowY + 6 && mouseY <= rowY + 18) {
                    bindingModule = module;
                    return true;
                }
                if (mouseX >= toggleX && mouseX <= toggleX + TOGGLE_W && mouseY >= rowY + 6 && mouseY <= rowY + 18) {
                    module.toggle();
                    Config.save(JarVibeClient.modules);
                    return true;
                }
                if (mouseX >= toggleX - 6) {
                    return true;
                }
                module.toggle();
                Config.save(JarVibeClient.modules);
                return true;
            }
        }
        if (mouseY >= contentTop && selectedTab != 2) {
            scrollDragging = true;
            scrollDragStartY = (int) mouseY;
            scrollDragStartScroll = scrollY;
            return true;
        }
        return super.mouseClicked(event, doubled);
    }

    private void resetHudLayout() {
        int i = 0;
        for (HudModule module : JarVibeClient.modules.hudModules()) {
            module.x = 6 + (i / 20) * 120;
            module.y = 6 + (i % 20) * 16;
            i++;
        }
    }

    private int clampScroll(int value, int contentH, int availH) {
        return Math.max(0, Math.min(value, Math.max(0, contentH - availH)));
    }

    private List<? extends Module> currentList() {
        return selectedTab == 0
                ? JarVibeClient.modules.hudModules()
                : JarVibeClient.modules.featureModules();
    }

    private int tabWidth(int index) {
        return font.width(TABS[index]) + 14;
    }

    private int tabEnd(int index) {
        int x = 0;
        for (int i = 0; i <= index; i++) {
            x += tabWidth(i);
        }
        return x;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        int contentH = selectedTab == 2 ? 160 : currentList().size() * ROW_H;
        int availH = height - (HEADER_H + TAB_H + 2) - 2;
        this.scrollY = clampScroll(this.scrollY - (int) (scrollY * 28), contentH, availH);
        return true;
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (scrollDragging && selectedTab != 2) {
            List<? extends Module> list = currentList();
            int contentH = list.size() * ROW_H;
            int availH = height - (HEADER_H + TAB_H + 2) - 2;
            scrollY = clampScroll(scrollDragStartScroll - ((int) event.y() - scrollDragStartY), contentH, availH);
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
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
