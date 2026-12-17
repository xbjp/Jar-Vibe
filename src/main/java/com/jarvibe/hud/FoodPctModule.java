package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FoodPctModule extends HudModule {
    public FoodPctModule() { super("Food Percent", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int pct = mc.player.getFoodData().getFoodLevel() * 100 / 20;
        panel(g, mc, "Food " + pct + "%", pct > 50 ? 0xFFB6FF64 : 0xFFFFD764);
    }
}
