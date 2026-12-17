package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class HeartsModule extends HudModule {
    public HeartsModule() { super("Hearts", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int hearts = (int) Math.ceil(mc.player.getHealth() / 2.0F);
        panel(g, mc, "Hearts " + hearts, hearts > 5 ? 0xFFFF6480 : 0xFFFFD764);
    }
}
