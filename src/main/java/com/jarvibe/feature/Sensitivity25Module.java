package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class Sensitivity25Module extends Module {
    private static Double savedValue = null;
    private boolean pendingApply = false;

    public Sensitivity25Module() {
        super("Sensitivity 25%");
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
            if (savedValue == null) {
                savedValue = mc.options.sensitivity().get();
            }
            mc.options.sensitivity().set(0.25D);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.sensitivity().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
