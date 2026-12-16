package com.jarvibe.config;

import com.jarvibe.module.HudModule;
import com.jarvibe.module.ModuleManager;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("jarvibe.json");

    public static class State {
        public boolean enabled = true;
        public int x;
        public int y;
    }

    public static void save(ModuleManager modules) {
        Map<String, State> data = new LinkedHashMap<>();
        for (HudModule module : modules.all()) {
            State state = new State();
            state.enabled = module.enabled;
            state.x = module.x;
            state.y = module.y;
            data.put(module.name, state);
        }
        try {
            Files.createDirectories(PATH.getParent());
            Files.writeString(PATH, GSON.toJson(data));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void load(ModuleManager modules) {
        if (!Files.exists(PATH)) {
            return;
        }
        try {
            String json = Files.readString(PATH);
            Map<String, State> data = GSON.fromJson(json, LinkedTypeToken.TYPE);
            if (data == null) {
                return;
            }
            for (Map.Entry<String, State> entry : data.entrySet()) {
                HudModule module = modules.get(entry.getKey());
                if (module == null) {
                    continue;
                }
                State state = entry.getValue();
                if (state == null) {
                    continue;
                }
                module.enabled = state.enabled;
                module.x = state.x;
                module.y = state.y;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static final class LinkedTypeToken {
        static final java.lang.reflect.Type TYPE = new com.google.gson.reflect.TypeToken<LinkedHashMap<String, State>>() {
        }.getType();
    }
}
