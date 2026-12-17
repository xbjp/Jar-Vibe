package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class CloudsSettingModule extends HudModule {
    public CloudsSettingModule() { super("Clouds", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Clouds: " + mc.options.cloudStatus().get().name().toLowerCase(), JarVibeClient.TEXT);
    }
}
