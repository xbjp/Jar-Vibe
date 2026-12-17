package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ThunderStatusModule extends HudModule {
    public ThunderStatusModule() { super("Thunder Status", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        panel(g, mc, "Thunder: " + (mc.level.isThundering() ? "yes" : "no"),
                mc.level.isThundering() ? 0xFFFFD764 : JarVibeClient.MUTED);
    }
}
