package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class HotbarSlotModule extends HudModule {
    public HotbarSlotModule() { super("Hotbar Slot", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null) { return; }
        panel(g, mc, "Slot " + (mc.player.getInventory().getSelectedSlot() + 1) + "/9", JarVibeClient.getAccent());
    }
}
