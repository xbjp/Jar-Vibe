package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class DamageTakenModule extends HudModule {
    private float lastHealth = -1.0F;
    private float taken = 0.0F;

    public DamageTakenModule() { super("Damage Taken", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player == null) { return; }
        float health = mc.player.getHealth();
        if (lastHealth >= 0.0F && health < lastHealth) {
            taken += lastHealth - health;
        }
        lastHealth = health;
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, String.format("Took %.1f dmg", taken), taken > 0.0F ? 0xFFFF6480 : JarVibeClient.MUTED);
    }
}
