package com.jarvibe;

import com.jarvibe.config.Config;
import com.jarvibe.gui.ClickGuiScreen;
import com.jarvibe.hud.ClockModule;
import com.jarvibe.hud.CoordsModule;
import com.jarvibe.hud.CpsModule;
import com.jarvibe.hud.FpsModule;
import com.jarvibe.hud.KeystrokesModule;
import com.jarvibe.hud.PingModule;
import com.jarvibe.hud.WatermarkModule;
import com.jarvibe.module.ModuleManager;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class JarVibeClient implements ClientModInitializer {
    public static final String MOD_ID = "jarvibe";
    public static final String VERSION = "1.0.0";
    public static final int ACCENT = 0xFFD7FF64;
    public static final int TEXT = 0xFFF3F3F3;
    public static final int MUTED = 0xFF858585;
    public static final int PANEL_BG = 0xE0101010;
    public static final int PANEL_LINE = 0xFF292929;

    public static ModuleManager modules;
    private static final KeyMapping.Category KEY_CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));
    private static KeyMapping openGuiKey;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        modules.add(new WatermarkModule());
        modules.add(new FpsModule());
        modules.add(new CoordsModule());
        modules.add(new PingModule());
        modules.add(new ClockModule());
        modules.add(new CpsModule());
        modules.add(new KeystrokesModule());
        Config.load(modules);

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.jarvibe.clickgui",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KEY_CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.consumeClick()) {
                client.setScreen(new ClickGuiScreen());
            }
        });

        HudRenderCallback.EVENT.register((guiGraphics, deltaTracker) ->
                ClickGuiScreen.drawHud(guiGraphics));
    }
}
