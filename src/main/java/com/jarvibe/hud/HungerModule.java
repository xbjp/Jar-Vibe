package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class HungerModule extends HudModule {
    public HungerModule() {
        super("Hunger", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        panel(g, mc, "Food " + mc.player.getFoodData().getFoodLevel() + "/20", JarVibeClient.TEXT);
    }
}
