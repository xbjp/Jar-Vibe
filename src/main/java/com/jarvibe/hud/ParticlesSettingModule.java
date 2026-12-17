package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ParticlesSettingModule extends HudModule {
    public ParticlesSettingModule() { super("Particles", 0, 0); }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, "Particles: " + mc.options.particles().get().name().toLowerCase(), JarVibeClient.TEXT);
    }
}
