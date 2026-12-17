package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class ArmorToughnessModule extends HudModule {
    public ArmorToughnessModule() { super("Toughness", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        int tough = (int) mc.player.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
        panel(g, mc, "Toughness " + tough, tough > 0 ? 0xFF64D7FF : JarVibeClient.MUTED);
    }
}
