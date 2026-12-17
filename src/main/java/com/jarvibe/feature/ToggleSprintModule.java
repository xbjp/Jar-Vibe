package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;


public class ToggleSprintModule extends Module {
    public static Boolean saved = null;
    private boolean pendingApply = false;

    public ToggleSprintModule() {
        super("Toggle Sprint");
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
            if (saved == null) {
                saved = mc.options.toggleSprint().get();
            }
            mc.options.toggleSprint().set(true);
            pendingApply = false;
        } else if (saved != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && saved != null) {
            mc.options.toggleSprint().set(saved);
            saved = null;
        }
        pendingApply = false;
    }
}
