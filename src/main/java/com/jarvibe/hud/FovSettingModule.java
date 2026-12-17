package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FovSettingModule extends HudModule {
    public FovSettingModule() { super("FOV Setting", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "FOV " + mc.options.fov().get(), JarVibeClient.TEXT);
    }
}
