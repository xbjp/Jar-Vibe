package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SkyVisibleModule extends HudModule {
    public SkyVisibleModule() { super("Sky Visible", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) { return; }
        boolean sky = mc.level.canSeeSky(mc.player.blockPosition());
        panel(g, mc, sky ? "Sky visible" : "Underground", sky ? 0xFFFFD764 : JarVibeClient.MUTED);
    }
}
