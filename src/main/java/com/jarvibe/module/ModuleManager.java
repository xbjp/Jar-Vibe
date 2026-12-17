package com.jarvibe.module;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ModuleManager {
    private final Map<String, Module> modules = new LinkedHashMap<>();

    public void add(Module module) {
        modules.put(module.name, module);
    }

    public Module get(String name) {
        return modules.get(name);
    }

    public Collection<Module> all() {
        return modules.values();
    }

    public List<Module> list() {
        return new ArrayList<>(modules.values());
    }

    public List<HudModule> hudModules() {
        List<HudModule> hud = new ArrayList<>();
        for (Module module : modules.values()) {
            if (module instanceof HudModule hudModule) {
                hud.add(hudModule);
            }
        }
        return hud;
    }

    public List<Module> featureModules() {
        List<Module> features = new ArrayList<>();
        for (Module module : modules.values()) {
            if (!(module instanceof HudModule)) {
                features.add(module);
            }
        }
        return features;
    }

    public void renderAll(GuiGraphics g, Minecraft mc) {
        for (Module module : modules.values()) {
            if (module instanceof HudModule hudModule && hudModule.enabled) {
                hudModule.clampToScreen(mc);
                hudModule.render(g, mc);
            }
        }
    }
}
