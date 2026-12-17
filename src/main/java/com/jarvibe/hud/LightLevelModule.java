package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.level.LightLayer;

public class LightLevelModule extends HudModule {
    public LightLevelModule() { super("Light Level", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) { return; }
        int sky = mc.level.getBrightness(LightLayer.SKY, mc.player.blockPosition());
        int block = mc.level.getBrightness(LightLayer.BLOCK, mc.player.blockPosition());
        int light = Math.max(sky, block);
        panel(g, mc, "Light " + light, light < 8 ? 0xFFFF6480 : JarVibeClient.TEXT);
    }
}
