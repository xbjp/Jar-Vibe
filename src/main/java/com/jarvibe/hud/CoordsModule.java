package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.util.Locale;

public class CoordsModule extends HudModule {
    public CoordsModule() {
        super("Coordinates", 6, 44);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) {
            return;
        }
        String text = String.format(Locale.ROOT, "XYZ %.1f / %.1f / %.1f (%s)",
                mc.player.getX(), mc.player.getY(), mc.player.getZ(),
                mc.player.getDirection().getName());
        panel(g, mc, text, JarVibeClient.TEXT);
    }
}
