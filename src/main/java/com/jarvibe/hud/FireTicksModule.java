package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FireTicksModule extends HudModule {
    public FireTicksModule() { super("Fire Time", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int secs = Math.max(0, mc.player.getRemainingFireTicks() / 20);
        panel(g, mc, "On Fire " + secs + "s", secs > 0 ? 0xFFFF9F43 : JarVibeClient.MUTED);
    }
}
