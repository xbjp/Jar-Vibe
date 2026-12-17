package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ThunderLevelModule extends HudModule {
    public ThunderLevelModule() { super("Thunder Level", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        int pct = (int) (mc.level.getThunderLevel(1.0F) * 100.0F);
        panel(g, mc, "Thunder " + pct + "%", pct > 0 ? 0xFFFFD764 : JarVibeClient.MUTED);
    }
}
