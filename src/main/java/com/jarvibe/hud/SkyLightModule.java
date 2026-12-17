package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.level.LightLayer;

public class SkyLightModule extends HudModule {
    public SkyLightModule() { super("Sky Light", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) { return; }
        int light = mc.level.getBrightness(LightLayer.SKY, mc.player.blockPosition());
        panel(g, mc, "Sky light " + light, light > 8 ? 0xFFFFD764 : JarVibeClient.MUTED);
    }
}
