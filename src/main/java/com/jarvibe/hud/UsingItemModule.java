package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class UsingItemModule extends HudModule {
    public UsingItemModule() { super("Using Item", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        if (mc.player.isUsingItem()) {
            panel(g, mc, "Using: " + mc.player.getUseItem().getHoverName().getString(), 0xFF64D7FF);
        } else {
            panel(g, mc, "Using: nothing", JarVibeClient.MUTED);
        }
    }
}
