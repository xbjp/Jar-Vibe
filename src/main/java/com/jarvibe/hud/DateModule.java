package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateModule extends HudModule {
    public DateModule() {
        super("Date", 0, 0);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        panel(g, mc, LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")), JarVibeClient.TEXT);
    }
}
