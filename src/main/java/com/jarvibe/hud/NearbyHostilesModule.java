package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.monster.Monster;

import java.util.List;

public class NearbyHostilesModule extends HudModule {
    public NearbyHostilesModule() { super("Nearby Hostiles", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) { return; }
        List<Monster> hostiles = mc.level.getEntitiesOfClass(Monster.class,
                mc.player.getBoundingBox().inflate(16.0D));
        panel(g, mc, "Hostiles(16b): " + hostiles.size(), hostiles.isEmpty() ? 0xFFB6FF64 : 0xFFFF6480);
    }
}
