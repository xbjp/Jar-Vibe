package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ArmorModule extends HudModule {
    public ArmorModule() {
        super("Armor", 6, 116);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        panel(g, mc, "Armor " + mc.player.getArmorValue() + "/20", JarVibeClient.TEXT);
    }
}
