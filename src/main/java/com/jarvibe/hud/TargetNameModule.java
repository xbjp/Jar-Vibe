package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.EntityHitResult;

public class TargetNameModule extends HudModule {
    public TargetNameModule() { super("Target Name", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        if (mc.hitResult instanceof EntityHitResult ehr) {
            panel(g, mc, "Target: " + ehr.getEntity().getName().getString(), accentFor());
        } else {
            panel(g, mc, "Target: none", JarVibeClient.MUTED);
        }
    }

    private int accentFor() {
        return JarVibeClient.getAccent();
    }
}
