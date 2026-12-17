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
    private static final int HEADER_H = 14;
    private static final int TAB_H = 14;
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
            Map.entry("Attack Charge", "Attack cooldown charge percentage"),
            Map.entry("Bow Charge", "Bow draw power while charging"),
            Map.entry("Shield Status", "Shows if your shield is up"),
            Map.entry("Attack Damage", "Attack damage attribute"),
            Map.entry("Attack Speed", "Attacks per second attribute"),
            Map.entry("Reach", "Block and entity interaction range"),
            Map.entry("Armor Value", "Armor points from attributes"),
            Map.entry("Hurt Time", "Damage invulnerability ticks left"),
            Map.entry("Fire Time", "Seconds left while burning"),
            Map.entry("Fall Distance", "Blocks fallen, red when damage risk"),
            Map.entry("Absorption", "Extra absorption hearts"),
            Map.entry("Sprint Status", "Shows if you are sprinting"),
            Map.entry("Sneak Status", "Shows if you are sneaking"),
            Map.entry("Elytra", "Shows if an elytra is equipped"),
            Map.entry("Flying Status", "Shows if you are flying"),
            Map.entry("Combat Timer", "Seconds since you were last hit"),
            Map.entry("Item Cooldown", "Held item cooldown percentage"),
            Map.entry("Pearls", "Ender pearls in your inventory"),
            Map.entry("Gapples", "Golden apples in your inventory"),
            Map.entry("Potions", "Potions in your inventory"),
            Map.entry("Potion Timers", "Active effects with time remaining"),
            Map.entry("Nearby Hostiles", "Hostile mobs within 16 blocks"),
            Map.entry("Target Distance", "Distance to the entity you look at"),
            Map.entry("Target Health", "Health of the entity you look at"),
            Map.entry("Target Name", "Name of the entity you look at"),
            Map.entry("Combo", "Consecutive left clicks without a pause"),
            Map.entry("Armor Durability", "Worst equipped armor piece durability"),
            Map.entry("Armor Set", "Equipped armor pieces out of 4"),
            Map.entry("Using Item", "Item you are currently using"),
            Map.entry("Day Count", "Current in-game day number"),
            Map.entry("Biome Temp", "Temperature of the current biome"),
            Map.entry("Lag Detector", "Tick skips percentage, lag spikes"),
            Map.entry("Break Speed", "Mining speed multiplier on target block"),
            Map.entry("Effect Amp", "Strongest active effect amplifier"),
            Map.entry("Toughness", "Armor toughness attribute"),
            Map.entry("Knockback Resist", "Knockback resistance percentage"),
            Map.entry("Held Food", "Food value of held item"),
            Map.entry("Low HP Alert", "Warning when health is low"),
            Map.entry("Crit Ready", "Shows when a critical hit is possible"),
            Map.entry("Mount Health", "Health of the entity you ride"),
            Map.entry("Score", "Your scoreboard score"),
            Map.entry("View Distance", "Current render distance in chunks"),
            Map.entry("Difficulty", "World difficulty"),
            Map.entry("Water Status", "Shows if you are in water"),
            Map.entry("Weapon Check", "Shows if you hold a weapon"),
            Map.entry("FPS Boost", "Disables vsync, caps framerate at 260"),
            Map.entry("Low Spec Mode", "Fast graphics, no shadows or vignette, low blend"),
            Map.entry("Clouds Off", "Turns clouds off, big FPS gain"),
            Map.entry("Particles Off", "Blocks world particles"),
            Map.entry("No Menu Blur", "Disables menu background blur, faster menus"),
            Map.entry("No Screen Effects", "Removes hurt and portal screen distortion"),
            Map.entry("Cinematic", "Smooth cinematic camera"),
            Map.entry("Custom Menu", "Menu background from config/jar-vibe/wallpaper.png"),
            Map.entry("Low Fire", "Shrinks the fire overlay on your screen"),
            Map.entry("No Fire Overlay", "Removes the fire overlay completely"),
            Map.entry("No Hurt Cam", "Removes damage camera shake"),
            Map.entry("No Portal Overlay", "Removes portal screen distortion"),
            Map.entry("No Nausea", "Removes nausea screen distortion"),
            Map.entry("No Freeze Overlay", "Removes powder snow freeze overlay"),
            Map.entry("Weather Off", "Stops rendering rain and snow, FPS gain"),
            Map.entry("Sky Off", "Skips sky rendering, FPS gain"),
            Map.entry("No Glint", "Removes enchantment glint, FPS gain"),
            Map.entry("No Shadows", "Disables entity shadows, FPS gain"),
            Map.entry("No Vignette", "Disables vignette overlay, FPS gain"),
            Map.entry("No FOV Effects", "Removes FOV change effects"),
            Map.entry("Fullbright", "Brightens the world in dark areas"),
            Map.entry("Toggle Sprint", "Switches sprint to toggle mode"),
            Map.entry("Attack Indicator Off", "Hides the attack indicator"),
            Map.entry("Fast Respawn", "Auto respawns one second after death")
    );

    private int scrollY = 0;
    private boolean scrollDragging = false;
    private int scrollDragStartY = 0;
    private int scrollDragStartScroll = 0;
    private Module bindingModule = null;

    private int winX, winY, winW, winH;
    private boolean windowDragging = false;
    private int dragStartX = 0;
    private int dragStartY = 0;
    private int dragStartWinX = 0;
    private int dragStartWinY = 0;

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

    private void layoutWindow() {
        winW = Math.min(230, Math.max(120, width - 16));
        winH = Math.min(180, Math.max(60, height - 12));
        if (winX <= 0 && winY <= 0) {
            winX = (width - winW) / 2;
            winY = (height - winH) / 2;
        }
        winX = Math.max(0, Math.min(winX, width - winW));
        winY = Math.max(0, Math.min(winY, height - winH));
    }

    private int contentTop() {
        return winY + HEADER_H + TAB_H + 2;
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

        g.drawString(font, JarVibeClient.CLIENT_NAME.toUpperCase(Locale.ROOT), winX + 6, winY + 3, accent, true);
        String ver = "v" + JarVibeClient.VERSION;
        g.drawString(font, ver, winX + winW - font.width(ver) - 20, winY + 3, JarVibeClient.MUTED, true);
        int closeX = winX + winW - 15;
        boolean closeHover = mouseX >= closeX && mouseX <= closeX + 11 && mouseY >= winY + 2 && mouseY < winY + HEADER_H - 1;
        g.fill(closeX, winY + 2, closeX + 11, winY + HEADER_H - 1, closeHover ? accent : 0xFF241F1A);
        g.drawCenteredString(font, "X", closeX + 6, winY + 3, closeHover ? 0xFF0C0B0A : JarVibeClient.TEXT);

        int tabY = winY + HEADER_H;
        for (int i = 0; i < TABS.length; i++) {
            int tabW = tabWidth(i);
            int tabX = winX + (i == 0 ? 0 : tabEnd(i - 1));
            boolean active = selectedTab == i;
            boolean hover = mouseX >= tabX && mouseX < tabX + tabW && mouseY >= tabY && mouseY < tabY + TAB_H;
            g.fill(tabX, tabY, tabX + tabW, tabY + TAB_H, active ? 0xFF241F1A : (hover ? 0xFF1B1815 : 0xFF100E0C));
            if (active) {
                g.fill(tabX, tabY + TAB_H - 1, tabX + tabW, tabY + TAB_H, accent);
            }
            g.drawString(font, TABS[i], tabX + 5, tabY + 4, active ? accent : JarVibeClient.MUTED, true);
        }
        g.fill(winX, tabY + TAB_H - 1, winX + winW, tabY + TAB_H, JarVibeClient.PANEL_LINE);

        int ct = contentTop();
        int ah = availH();
        if (selectedTab == 2) {
            renderSettings(g, mouseX, mouseY, ct, ah, accent);
            return;
        }

        List<? extends Module> list = currentList();
        int contentH = list.size() * ROW_H;
        scrollY = clampScroll(scrollY, contentH, ah);
        g.enableScissor(winX + 1, ct, winX + winW - 1, ct + ah);
        for (int i = 0; i < list.size(); i++) {
            int rowY = ct + i * ROW_H - scrollY;
            if (rowY + ROW_H < ct || rowY > ct + ah) {
                continue;
            }
            renderModuleRow(g, mouseX, mouseY, winX + 3, rowY, winW - 6, list.get(i), accent);
        }
        g.disableScissor();

        if (contentH > ah) {
            int barTrackX = winX + winW - 3;
            g.fill(barTrackX, ct, barTrackX + 2, ct + ah, 0xFF241F1A);
            int thumbH = Math.max(10, ah * ah / contentH);
            int thumbY = ct + (ah - thumbH) * scrollY / Math.max(1, contentH - ah);
            g.fill(barTrackX, thumbY, barTrackX + 2, thumbY + thumbH, accent);
        }
    }

    private void renderModuleRow(GuiGraphics g, int mouseX, int mouseY, int x, int rowY,
                                 int rowW, Module module, int accent) {
        g.fill(x, rowY, x + rowW, rowY + ROW_H - 2, JarVibeClient.ROW_BG);
        g.fill(x, rowY, x + rowW, rowY + 1, JarVibeClient.PANEL_LINE);
        g.fill(x, rowY + ROW_H - 3, x + rowW, rowY + ROW_H - 2, JarVibeClient.PANEL_LINE);
        g.fill(x, rowY, x + 2, rowY + ROW_H - 2, module.enabled ? accent : JarVibeClient.PANEL_LINE);

        String desc = DESCRIPTIONS.getOrDefault(module.name, "");
        g.drawString(font, module.name, x + 7, rowY + 4, JarVibeClient.TEXT, true);
        String descText = desc;
        int maxDescW = rowW - 6 - (TOGGLE_W + BIND_W + 22);
        if (font.width(descText) > maxDescW) {
            while (descText.length() > 1 && font.width(descText + "...") > maxDescW) {
                descText = descText.substring(0, descText.length() - 1);
            }
            descText = descText + "...";
        }
        g.drawString(font, descText, x + 7, rowY + 14, JarVibeClient.MUTED, true);

        int toggleX = x + rowW - TOGGLE_W - 6;
        int toggleY = rowY + 6;
        boolean toggleHover = mouseX >= toggleX && mouseX <= toggleX + TOGGLE_W
                && mouseY >= toggleY && mouseY <= toggleY + 12;
        g.fill(toggleX, toggleY, toggleX + TOGGLE_W, toggleY + 12,
                module.enabled ? accent : (toggleHover ? 0xFF3A342C : 0xFF241F1A));
        g.drawCenteredString(font, module.enabled ? "ON" : "OFF", toggleX + TOGGLE_W / 2, toggleY + 2,
                module.enabled ? 0xFF0C0B0A : JarVibeClient.MUTED);

        int bindX = toggleX - BIND_W - 5;
        boolean bindHover = mouseX >= bindX && mouseX <= bindX + BIND_W
                && mouseY >= toggleY && mouseY <= toggleY + 12;
        g.fill(bindX, toggleY, bindX + BIND_W, toggleY + 12,
                bindingModule == module ? accent : (bindHover ? 0xFF3A342C : 0xFF241F1A));
        String bind = module.keyLabel();
        g.drawCenteredString(font, bind, bindX + BIND_W / 2, toggleY + 2,
                bindingModule == module ? 0xFF0C0B0A : (module.keyCode > 0 ? accent : JarVibeClient.MUTED));
    }

    private void renderSettings(GuiGraphics g, int mouseX, int mouseY, int ct, int ah, int accent) {
        scrollY = clampScroll(scrollY, 170, ah);
        int x = winX + 4;
        int y = ct - scrollY;

        g.drawString(font, "Accent Color", x + 4, y + 2, accent, true);
        y += 13;
        int step = Math.max(14, (winW - 24) / 7);
        int swW = step - 3;
        int swH = Math.max(10, swW * 2 / 3);
        for (int i = 0; i < JarVibeClient.ACCENTS.length; i++) {
            int swX = x + 4 + (i % 7) * step;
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

        int resetW = Math.min(150, winW - 12);
        boolean resetHover = mouseX >= x + 4 && mouseX <= x + 4 + resetW && mouseY >= y && mouseY <= y + 16;
        g.fill(x + 4, y, x + 4 + resetW, y + 16, resetHover ? 0xFF3A342C : JarVibeClient.ROW_BG);
        g.fill(x + 4, y, x + 6, y + 16, accent);
        g.drawString(font, "Reset HUD Layout", x + 12, y + 4, JarVibeClient.TEXT, true);
        y += 22;

        g.drawString(font, "Menu key: Right Shift", x + 4, y + 2, JarVibeClient.MUTED, true);
        y += 12;
        g.drawString(font, "Wallpaper: config/jar-vibe/wallpaper.png", x + 4, y + 2, JarVibeClient.MUTED, true);
        y += 12;
        g.drawString(font, "Config: config/jar-vibe/config.json", x + 4, y + 2, JarVibeClient.MUTED, true);
        y += 14;
        g.drawString(font, "works on Pojav / mobile launchers", x + 4, y + 2, JarVibeClient.MUTED, false);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
        int mouseX = (int) event.x();
        int mouseY = (int) event.y();
        layoutWindow();
        int ct = contentTop();
        int ah = availH();

        if (mouseX < winX || mouseX >= winX + winW || mouseY < winY || mouseY >= winY + winH) {
            return true;
        }

        int closeX = winX + winW - 15;
        if (mouseY >= winY + 2 && mouseY < winY + HEADER_H - 1 && mouseX >= closeX && mouseX <= closeX + 11) {
            onClose();
            return true;
        }
        if (mouseY >= winY && mouseY < winY + HEADER_H && mouseX < closeX) {
            windowDragging = true;
            dragStartX = mouseX;
            dragStartY = mouseY;
            dragStartWinX = winX;
            dragStartWinY = winY;
            return true;
        }
        if (mouseY >= winY + HEADER_H && mouseY < winY + HEADER_H + TAB_H) {
            for (int i = 0; i < TABS.length; i++) {
                int tabX = winX + (i == 0 ? 0 : tabEnd(i - 1));
                if (mouseX >= tabX && mouseX < tabEnd(i) + winX) {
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
            int y = ct - scrollY + 13;
            int step = Math.max(14, (winW - 24) / 7);
            int swW = step - 3;
            int swH = Math.max(10, swW * 2 / 3);
            for (int i = 0; i < JarVibeClient.ACCENTS.length; i++) {
                int swX = winX + 8 + (i % 7) * step;
                int swY = y + (i / 7) * (swH + 4);
                if (mouseX >= swX && mouseX <= swX + swW && mouseY >= swY && mouseY <= swY + swH) {
                    JarVibeClient.accentIndex = i;
                    Config.save(JarVibeClient.modules);
                    return true;
                }
            }
            int resetY = y + (swH + 4) * 2 + 6;
            int resetW = Math.min(150, winW - 12);
            if (mouseX >= winX + 8 && mouseX <= winX + 8 + resetW && mouseY >= resetY && mouseY <= resetY + 16) {
                resetHudLayout();
                Toasts.add("HUD layout reset");
                Config.save(JarVibeClient.modules);
                return true;
            }
            return true;
        }

        List<? extends Module> list = currentList();
        int index = (int) ((mouseY - ct + scrollY) / ROW_H);
        if (index >= 0 && index < list.size() && mouseY >= ct) {
            int rowY = ct + index * ROW_H - scrollY;
            if (mouseY >= rowY && mouseY < rowY + ROW_H - 2) {
                Module module = list.get(index);
                int rowW = winW - 6;
                int toggleX = winX + 3 + rowW - TOGGLE_W - 6;
                int bindX = toggleX - BIND_W - 5;
                if (mouseX >= bindX && mouseX <= bindX + BIND_W && mouseY >= rowY + 6 && mouseY <= rowY + 18) {
                    bindingModule = module;
                    return true;
                }
                if (mouseX >= toggleX && mouseX <= toggleX + TOGGLE_W && mouseY >= rowY + 6 && mouseY <= rowY + 18) {
                    module.toggle();
                    Config.save(JarVibeClient.modules);
                    return true;
                }
                if (mouseX >= toggleX - 5) {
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

    private void resetHudLayout() {
        int i = 0;
        int columns = Math.max(1, (width - 8) / 120);
        for (HudModule module : JarVibeClient.modules.hudModules()) {
            module.x = 6 + (i / 20) * 120;
            module.y = 6 + (i % 20) * 16;
            if (module.x > width - 60) {
                module.x = 6 + (i % columns) * 120;
            }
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
        return font.width(TABS[index]) + 12;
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
        int contentH = selectedTab == 2 ? 170 : currentList().size() * ROW_H;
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
        if (scrollDragging && selectedTab != 2) {
            List<? extends Module> list = currentList();
            int contentH = list.size() * ROW_H;
            scrollY = clampScroll(scrollDragStartScroll - (mouseY - scrollDragStartY), contentH, availH());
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
