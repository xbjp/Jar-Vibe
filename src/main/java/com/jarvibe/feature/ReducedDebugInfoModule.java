package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class ReducedDebugInfoModule extends Module {
    private static Boolean savedValue = null;
    private boolean pendingApply = false;

    public ReducedDebugInfoModule() {
        super("Reduced Debug Info");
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
                savedValue = mc.options.reducedDebugInfo().get();
            }
            mc.options.reducedDebugInfo().set(true);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.reducedDebugInfo().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
