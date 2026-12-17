package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class DifficultyModule extends HudModule {
    public DifficultyModule() { super("Difficulty", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        String diff = mc.level.getLevelData().getDifficulty().getKey();
        panel(g, mc, "Diff: " + diff, JarVibeClient.TEXT);
    }
}
