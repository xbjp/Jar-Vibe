package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class ArmorValueModule extends HudModule {
    public ArmorValueModule() { super("Armor Value", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int armor = (int) mc.player.getAttributeValue(Attributes.ARMOR);
        panel(g, mc, "ArmorPts " + armor, armor >= 15 ? 0xFFB6FF64 : JarVibeClient.TEXT);
    }
}
