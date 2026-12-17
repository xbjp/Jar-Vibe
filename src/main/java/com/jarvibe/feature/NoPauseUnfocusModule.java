package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class NoPauseUnfocusModule extends Module {
    private static Boolean savedValue = null;

    public NoPauseUnfocusModule() {
        super("No Pause Unfocus");
        enabled = false;
    }

    @Override
    protected void onEnabled() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null) {
            savedValue = mc.options.pauseOnLostFocus;
            mc.options.pauseOnLostFocus = false;
        }
    }

    @Override
    protected void onDisabled() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.pauseOnLostFocus = savedValue;
            savedValue = null;
        }
    }
}
