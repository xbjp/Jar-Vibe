package com.jarvibe.config;

import com.jarvibe.JarVibeClient;
import com.jarvibe.feature.CloudsOffModule;
import com.jarvibe.feature.FpsBoostModule;
import com.jarvibe.feature.LowSpecModule;
import com.jarvibe.gui.ClickGuiScreen;
import com.jarvibe.module.HudModule;
import com.jarvibe.module.Module;
import com.jarvibe.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("jarvibe.json");

    public static class State {
        public boolean enabled = true;
        public int x;
        public int y;
        public int key = -1;
    }

    public static class Root {
        public int accent = 0;
        public int hudPanelX = 24;
        public int hudPanelY = 24;
        public int perfPanelX = 190;
        public int perfPanelY = 24;
        public Boolean boostVsync = null;
        public Integer boostLimit = null;
        public String boostClouds = null;
        public LowSpecModule.Saved lowSpec = null;
        public Map<String, State> modules = new LinkedHashMap<>();
    }

    public static void save(ModuleManager modules) {
        Root root = new Root();
        root.accent = JarVibeClient.accentIndex;
        root.hudPanelX = ClickGuiScreen.hudPanelX;
        root.hudPanelY = ClickGuiScreen.hudPanelY;
        root.perfPanelX = ClickGuiScreen.perfPanelX;
        root.perfPanelY = ClickGuiScreen.perfPanelY;
        root.boostVsync = FpsBoostModule.savedVsync;
        root.boostLimit = FpsBoostModule.savedLimit;
        root.boostClouds = CloudsOffModule.savedClouds;
        root.lowSpec = LowSpecModule.saved;
        for (Module module : modules.all()) {
            State state = new State();
            state.enabled = module.enabled;
            state.key = module.keyCode;
            if (module instanceof HudModule hud) {
                state.x = hud.x;
                state.y = hud.y;
            }
            root.modules.put(module.name, state);
        }
        try {
            Files.createDirectories(PATH.getParent());
            Files.writeString(PATH, GSON.toJson(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void load(ModuleManager modules) {
        if (!Files.exists(PATH)) {
            return;
        }
        Root root;
        try {
            root = GSON.fromJson(Files.readString(PATH), Root.class);
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
        if (root == null) {
            return;
        }
        if (root.accent >= 0 && root.accent < JarVibeClient.ACCENTS.length) {
            JarVibeClient.accentIndex = root.accent;
        }
        FpsBoostModule.savedVsync = root.boostVsync;
        FpsBoostModule.savedLimit = root.boostLimit;
        CloudsOffModule.savedClouds = root.boostClouds;
        LowSpecModule.saved = root.lowSpec;
        ClickGuiScreen.hudPanelX = root.hudPanelX;
        ClickGuiScreen.hudPanelY = root.hudPanelY;
        ClickGuiScreen.perfPanelX = root.perfPanelX;
        ClickGuiScreen.perfPanelY = root.perfPanelY;
        for (Map.Entry<String, State> entry : root.modules.entrySet()) {
            Module module = modules.get(entry.getKey());
            State state = entry.getValue();
            if (module == null || state == null) {
                continue;
            }
            module.keyCode = state.key;
            module.setEnabled(state.enabled);
            if (module instanceof HudModule hud) {
                hud.x = state.x;
                hud.y = state.y;
            }
        }
    }
}
