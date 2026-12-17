package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.ai.attributes.Attributes;

import java.util.Locale;

public class ReachModule extends HudModule {
    public ReachModule() { super("Reach", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        float block = (float) mc.player.getAttributeValue(Attributes.BLOCK_INTERACTION_RANGE);
        float entity = (float) mc.player.getAttributeValue(Attributes.ENTITY_INTERACTION_RANGE);
        panel(g, mc, String.format(Locale.ROOT, "Reach %.1f/%.1f", block, entity), JarVibeClient.TEXT);
    }
}
