package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FrozenStatusModule extends HudModule {
    public FrozenStatusModule() { super("Frozen", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int frozen = mc.player.getTicksFrozen();
        panel(g, mc, frozen > 0 ? "Frozen " + frozen : "Not frozen",
                frozen > 0 ? 0xFF64D7FF : JarVibeClient.MUTED);
    }
}
