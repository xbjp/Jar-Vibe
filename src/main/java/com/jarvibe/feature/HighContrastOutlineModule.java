package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class HighContrastOutlineModule extends Module {
    private static Boolean savedValue = null;
    private boolean pendingApply = false;

    public HighContrastOutlineModule() {
        super("High Contrast Outline");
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
                savedValue = mc.options.highContrastBlockOutline().get();
            }
            mc.options.highContrastBlockOutline().set(true);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.highContrastBlockOutline().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
