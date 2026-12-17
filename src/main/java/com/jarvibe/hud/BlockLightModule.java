package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class BlockLightModule extends HudModule {
    public BlockLightModule() {
        super("Block Light", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        int light = mc.level.getMaxLocalRawBrightness(mc.player.blockPosition());
        int color = light <= 7 ? 0xFFFF6480 : JarVibeClient.TEXT;
        panel(g, mc, "Light " + light + "/15", color);
    }
}
