package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class NoMenuBlurModule extends Module {
    public static Integer savedBlur = null;
    private boolean pendingApply = false;

    public NoMenuBlurModule() {
        super("No Menu Blur");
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
            if (savedBlur == null) {
                savedBlur = mc.options.menuBackgroundBlurriness().get();
            }
            mc.options.menuBackgroundBlurriness().set(0);
            pendingApply = false;
        } else if (savedBlur != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedBlur != null) {
            mc.options.menuBackgroundBlurriness().set(savedBlur);
            savedBlur = null;
        }
        pendingApply = false;
    }
}
