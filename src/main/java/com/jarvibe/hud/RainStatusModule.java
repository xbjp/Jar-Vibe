package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class RainStatusModule extends HudModule {
    public RainStatusModule() { super("Rain Status", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        panel(g, mc, "Rain: " + (mc.level.isRaining() ? "yes" : "no"),
                mc.level.isRaining() ? 0xFF64D7FF : JarVibeClient.MUTED);
    }
}
