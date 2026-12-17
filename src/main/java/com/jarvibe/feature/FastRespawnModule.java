package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;

public class FastRespawnModule extends Module {
    private int deathTicks = 0;

    public FastRespawnModule() {
        super("Fast Respawn");
        enabled = false;
    }

    @Override
    protected void onEnabled() {
        deathTicks = 0;
    }

    @Override
    public void tick(Minecraft mc) {
        if (mc.screen instanceof DeathScreen && mc.player != null && mc.player.isDeadOrDying()) {
            deathTicks++;
            if (deathTicks >= 20) {
                deathTicks = 0;
                mc.player.respawn();
            }
        } else {
            deathTicks = 0;
        }
    }
}
