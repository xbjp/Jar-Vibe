package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class CinematicModule extends Module {
    public static Boolean savedSmoothCamera = null;
    private boolean pendingApply = false;

    public CinematicModule() {
        super("Cinematic");
        enabled = false;
    }

    @Override
    protected void onEnabled() {
        pendingApply = true;
    }

    @Override
    protected void onDisabled() {
        restore();
        pendingApply = false;
    }

    @Override
    public void onFirstTick(Minecraft mc) {
        if (mc.options == null) {
            return;
        }
        if (enabled) {
            if (!pendingApply) {
                return;
            }
            if (savedSmoothCamera == null) {
                savedSmoothCamera = mc.options.smoothCamera;
            }
            mc.options.smoothCamera = true;
            pendingApply = false;
        } else if (savedSmoothCamera != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedSmoothCamera != null) {
            mc.options.smoothCamera = savedSmoothCamera;
            savedSmoothCamera = null;
        }
        pendingApply = false;
    }
}
