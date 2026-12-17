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
    private static final Path DIR = FabricLoader.getInstance().getConfigDir().resolve("jar-vibe");
    private static final Path PATH = DIR.resolve("config.json");
    private static final Path LEGACY_PATH = FabricLoader.getInstance().getConfigDir().resolve("jarvibe.json");

    public static Path directory() {
        return DIR;
    }

    public static class State {
        public boolean enabled = true;
        public int x;
        public int y;
        public int key = -1;
    }

    public static class Root {
        public int accent = 0;
        public int menuTab = 0;
        public Boolean boostVsync = null;
        public Integer boostLimit = null;
        public String boostClouds = null;
        public LowSpecModule.Saved lowSpec = null;
        public Map<String, State> modules = new LinkedHashMap<>();
    }

    public static void save(ModuleManager modules) {
        Root root = new Root();
        root.accent = JarVibeClient.accentIndex;
        root.menuTab = ClickGuiScreen.selectedTab;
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
            Files.createDirectories(DIR);
            Files.writeString(PATH, GSON.toJson(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void load(ModuleManager modules) {
        Path source = PATH;
        if (!Files.exists(PATH) && Files.exists(LEGACY_PATH)) {
            source = LEGACY_PATH;
        }
        if (!Files.exists(source)) {
            return;
        }
        Root root;
        try {
            root = GSON.fromJson(Files.readString(source), Root.class);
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
        ClickGuiScreen.selectedTab = Math.max(0, Math.min(root.menuTab, 2));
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
