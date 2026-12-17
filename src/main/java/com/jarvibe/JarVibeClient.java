package com.jarvibe;

import com.jarvibe.config.Config;
import com.jarvibe.feature.CloudsOffModule;
import com.jarvibe.feature.CustomMenuModule;
import com.jarvibe.feature.FpsBoostModule;
import com.jarvibe.feature.LowSpecModule;
import com.jarvibe.feature.ParticlesOffModule;
import com.jarvibe.gui.ClickGuiScreen;
import com.jarvibe.hud.ArmorModule;
import com.jarvibe.hud.BiomeModule;
import com.jarvibe.hud.ClockModule;
import com.jarvibe.hud.CoordsModule;
import com.jarvibe.hud.CpsModule;
import com.jarvibe.hud.DurabilityModule;
import com.jarvibe.hud.FpsModule;
import com.jarvibe.hud.KeystrokesModule;
import com.jarvibe.hud.PingModule;
import com.jarvibe.hud.ServerModule;
import com.jarvibe.hud.SessionModule;
import com.jarvibe.hud.SpeedModule;
import com.jarvibe.hud.WatermarkModule;
import com.jarvibe.hud.WorldTimeModule;
import com.jarvibe.module.Module;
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
    public static final String CLIENT_NAME = "JarVibe";
    public static final String VERSION = "2.0.1";
    public static final int TEXT = 0xFFF3EFE8;
    public static final int MUTED = 0xFF8A857C;
    public static final int PANEL_BG = 0xF014120F;
    public static final int PANEL_LINE = 0xFF2E2A24;
    public static final int ROW_BG = 0xFF1B1815;

    public static final int[] ACCENTS = {0xFFFF9F43, 0xFFFFB84C, 0xFFD7FF64, 0xFF64D7FF, 0xFFFF6480, 0xFFC08CFF, 0xFFF3EFE8};
    public static final String[] ACCENT_NAMES = {"Sunset", "Amber", "Lime", "Cyan", "Red", "Purple", "White"};
    public static int accentIndex = 0;

    public static ModuleManager modules;
    private static final KeyMapping.Category KEY_CATEGORY =
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath(MOD_ID, "main"));
    private static KeyMapping openGuiKey;

    public static int getAccent() {
        return ACCENTS[accentIndex];
    }

    public static boolean flagEnabled(String name) {
        Module module = modules != null ? modules.get(name) : null;
        return module != null && module.enabled;
    }

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        modules.add(new WatermarkModule());
        modules.add(new FpsModule());
        modules.add(new CoordsModule());
        modules.add(new PingModule());
        modules.add(new ClockModule());
        modules.add(new CpsModule());
        modules.add(new ArmorModule());
        modules.add(new SpeedModule());
        modules.add(new ServerModule());
        modules.add(new BiomeModule());
        modules.add(new WorldTimeModule());
        modules.add(new DurabilityModule());
        modules.add(new SessionModule());
        modules.add(new KeystrokesModule());
        modules.add(new FpsBoostModule());
        modules.add(new LowSpecModule());
        modules.add(new CloudsOffModule());
        modules.add(new ParticlesOffModule());
        modules.add(new CustomMenuModule());
        Config.load(modules);
        Config.save(modules);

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
            if (client.player == null) {
                return;
            }
            long window = client.getWindow().handle();
            for (Module module : modules.list()) {
                module.onFirstTick(client);
                module.tick(client);
                module.handleKey(window);
            }
        });

        HudRenderCallback.EVENT.register((guiGraphics, deltaTracker) ->
                ClickGuiScreen.drawHud(guiGraphics));
    }
}
