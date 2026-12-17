package com.jarvibe.hud;

import com.jarvibe.JarVibeClient;
import com.jarvibe.module.HudModule;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class ServerModule extends HudModule {
    public ServerModule() {
        super("Server", 6, 152);
    }

    @Override
    public void render(GuiGraphics g, Minecraft mc) {
        String text;
        if (mc.getCurrentServer() != null) {
            text = mc.getCurrentServer().ip;
        } else if (mc.hasSingleplayerServer()) {
            text = "Singleplayer";
        } else {
            text = "Not connected";
        }
        if (text.length() > 24) {
            text = text.substring(0, 24) + "...";
        }
        panel(g, mc, text, JarVibeClient.TEXT);
    }
}
