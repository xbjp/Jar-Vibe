package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class SessionJumpsModule extends HudModule {
    private int jumps = 0;
    private boolean wasGround = true;

    public SessionJumpsModule() { super("Session Jumps", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player != null) {
            boolean ground = mc.player.onGround();
            if (wasGround && !ground) {
                jumps++;
            }
            wasGround = ground;
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Jumps " + jumps, JarVibeClient.TEXT);
    }
}
