package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class HideGuiModule extends Module {
    private static boolean saved = false;

    public HideGuiModule() {
        super("Hide GUI");
        enabled = false;
    }

    @Override
    protected void onEnabled() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null) {
            saved = mc.options.hideGui;
            mc.options.hideGui = true;
        }
    }

    @Override
    protected void onDisabled() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null) {
            mc.options.hideGui = saved;
        }
    }
}
