package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class LevelCostModule extends HudModule {
    public LevelCostModule() { super("Level Cost", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, "Next lvl in " + mc.player.getXpNeededForNextLevel() + " xp", 0xFFB6FF64);
    }
}
