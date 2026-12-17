package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class RainLevelModule extends HudModule {
    public RainLevelModule() { super("Rain Level", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.level == null) { return; }
        int pct = (int) (mc.level.getRainLevel(1.0F) * 100.0F);
        panel(g, mc, "Rain " + pct + "%", pct > 0 ? 0xFF64D7FF : JarVibeClient.MUTED);
    }
}
