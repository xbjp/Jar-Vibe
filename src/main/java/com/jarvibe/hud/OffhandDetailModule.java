package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.InteractionHand;

public class OffhandDetailModule extends HudModule {
    public OffhandDetailModule() { super("Offhand Detail", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        var stack = mc.player.getItemInHand(InteractionHand.OFF_HAND);
        if (stack.isEmpty()) {
            panel(g, mc, "Offhand empty", JarVibeClient.MUTED);
            return;
        }
        String name = stack.getHoverName().getString();
        name = name.length() > 14 ? name.substring(0, 14) : name;
        panel(g, mc, name + " x" + stack.getCount(), JarVibeClient.TEXT);
    }
}
