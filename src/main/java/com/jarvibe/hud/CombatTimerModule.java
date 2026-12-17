package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class CombatTimerModule extends HudModule {
    private long lastHurt = -1;

    public CombatTimerModule() { super("Combat Timer", 0, 0); }

    @Override
    public void tick(Minecraft mc) {
        if (mc.player != null && mc.level != null && mc.player.hurtTime == 9) {
            lastHurt = mc.level.getGameTime();
        }
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) { return; }
        if (lastHurt < 0) {
            panel(g, mc, "Combat: safe", JarVibeClient.MUTED);
            return;
        }
        long since = mc.level.getGameTime() - lastHurt;
        boolean inCombat = since < 200;
        panel(g, mc, "Combat " + (since / 20) + "s", inCombat ? 0xFFFF6480 : JarVibeClient.MUTED);
    }
}
