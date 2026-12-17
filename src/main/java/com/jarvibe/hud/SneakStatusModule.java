package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SneakStatusModule extends HudModule {
    public SneakStatusModule() { super("Sneak Status", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, mc.player.isShiftKeyDown() ? "SNEAKING" : "STANDING",
                mc.player.isShiftKeyDown() ? 0xFF64D7FF : JarVibeClient.MUTED);
    }
}
