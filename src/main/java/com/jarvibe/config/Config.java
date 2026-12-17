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
    private static final Path DIR = FabricLoader.getInstance().getGameDir().resolve("JarVibe");
    private static final Path PATH = DIR.resolve("config.json");
    private static final Path BACKUP = DIR.resolve("config.json.bak");
    private static final Path TMP = DIR.resolve("config.json.tmp");
    private static final Path MARKER = DIR.resolve(".migrated");
    private static final Path LEGACY_DIR = FabricLoader.getInstance().getConfigDir().resolve("jar-vibe");
    private static final Path LEGACY_PATH = FabricLoader.getInstance().getConfigDir().resolve("jarvibe.json");
    private static boolean migrated = false;

    public static Path directory() {
        ensureMigrated();
        return DIR;
    }

    public static synchronized void ensureMigrated() {
        if (migrated) {
            return;
        }
        migrated = true;
        try {
            Files.createDirectories(DIR);
            if (Files.exists(MARKER)) {
                return;
            }
            copyIfMissing(LEGACY_DIR.resolve("config.json"), PATH);
            copyIfMissing(LEGACY_DIR.resolve("config.json.bak"), BACKUP);
            copyIfMissing(LEGACY_DIR.resolve("wallpaper.png"), DIR.resolve("wallpaper.png"));
            if (!Files.exists(PATH)) {
                copyIfMissing(LEGACY_PATH, PATH);
            }
            Files.writeString(MARKER, "ok");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void copyIfMissing(Path from, Path to) {
        try {
            if (Files.exists(from) && !Files.exists(to)) {
                Files.copy(from, to);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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
        ensureMigrated();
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
            String json = GSON.toJson(root);
            if (Files.exists(PATH)) {
                try {
                    Files.copy(PATH, BACKUP, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                } catch (IOException ignored) {
                }
            }
            Files.writeString(TMP, json);
            try {
                Files.move(TMP, PATH, java.nio.file.StandardCopyOption.REPLACE_EXISTING,
                        java.nio.file.StandardCopyOption.ATOMIC_MOVE);
            } catch (java.nio.file.AtomicMoveNotSupportedException e) {
                Files.move(TMP, PATH, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static Root read(Path path) {
        if (!Files.exists(path)) {
            return null;
        }
        try {
            return GSON.fromJson(Files.readString(path), Root.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void load(ModuleManager modules) {
        ensureMigrated();
        Path source = PATH;
        if (!Files.exists(PATH) && Files.exists(LEGACY_PATH)) {
            source = LEGACY_PATH;
        }
        Root root = read(source);
        if (root == null && source != PATH && Files.exists(BACKUP)) {
            root = read(BACKUP);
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
