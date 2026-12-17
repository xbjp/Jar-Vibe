package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class WeatherModule extends HudModule {
    public WeatherModule() {
        super("Weather", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        String text;
        int color = JarVibeClient.TEXT;
        if (mc.level.getThunderLevel(1.0F) > 0.3F) {
            text = "Thunder";
            color = 0xFFFFD764;
        } else if (mc.level.getRainLevel(1.0F) > 0.3F) {
            text = "Raining";
            color = 0xFF64D7FF;
        } else {
            text = "Clear";
        }
        panel(g, mc, text, color);
    }
}
