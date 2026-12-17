package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class NetherCoordsModule extends HudModule {
    public NetherCoordsModule() {
        super("Nether Coords", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        boolean inNether = mc.level.dimension().equals(net.minecraft.world.level.Level.NETHER);
        int x = mc.player.getBlockX();
        int z = mc.player.getBlockZ();
        String text = inNether
                ? "Overworld " + (x * 8) + " " + (z * 8)
                : "Nether " + (x / 8) + " " + (z / 8);
        panel(g, mc, text, JarVibeClient.TEXT);
    }
}
