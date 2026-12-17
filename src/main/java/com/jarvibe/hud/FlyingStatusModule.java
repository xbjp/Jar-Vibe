package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FlyingStatusModule extends HudModule {
    public FlyingStatusModule() { super("Flying Status", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        boolean flying = mc.player.getAbilities().flying;
        panel(g, mc, flying ? "FLYING" : "GROUNDED", flying ? 0xFF64D7FF : JarVibeClient.MUTED);
    }
}
