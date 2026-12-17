package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FacingModule extends HudModule {
    public FacingModule() { super("Facing", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        float yaw = mc.player.getYRot();
        String[] dirs = {"S", "SW", "W", "NW", "N", "NE", "E", "SE"};
        int idx = (int) Math.floor((((yaw % 360) + 360) % 360 + 22.5F) / 45.0F) % 8;
        panel(g, mc, "Facing " + dirs[idx], JarVibeClient.getAccent());
    }
}
