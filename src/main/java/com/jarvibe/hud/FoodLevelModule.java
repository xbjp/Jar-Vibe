package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FoodLevelModule extends HudModule {
    public FoodLevelModule() { super("Food Level", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int food = mc.player.getFoodData().getFoodLevel();
        panel(g, mc, "Food " + food + "/20", food > 10 ? JarVibeClient.TEXT : 0xFFFF6480);
    }
}
