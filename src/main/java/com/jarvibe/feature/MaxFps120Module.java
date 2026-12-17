package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class MaxFps120Module extends Module {
    private static Integer savedValue = null;
    private boolean pendingApply = false;

    public MaxFps120Module() {
        super("Max FPS 120");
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
                savedValue = mc.options.framerateLimit().get();
            }
            mc.options.framerateLimit().set(120);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.framerateLimit().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
