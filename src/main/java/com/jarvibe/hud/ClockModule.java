package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ClockModule extends HudModule {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    public ClockModule() {
        super("Clock", 6, 80);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, LocalTime.now().format(FORMAT), JarVibeClient.TEXT);
    }
}
