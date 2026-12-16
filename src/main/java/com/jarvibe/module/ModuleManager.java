package com.jarvibe.module;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ModuleManager {
    private final Map<String, HudModule> modules = new LinkedHashMap<>();

    public void add(HudModule module) {
        modules.put(module.name, module);
    }

    public HudModule get(String name) {
        return modules.get(name);
    }

    public Collection<HudModule> all() {
        return modules.values();
    }

    public List<HudModule> list() {
        return new ArrayList<>(modules.values());
    }

    public void renderAll(GuiGraphics g, Minecraft mc) {
        for (HudModule module : modules.values()) {
            if (module.enabled) {
                module.render(g, mc);
            }
        }
    }
}
