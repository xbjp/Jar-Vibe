package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class GuiScaleAutoModule extends Module {
    private static Integer savedValue = null;
    private boolean pendingApply = false;

    public GuiScaleAutoModule() {
        super("GUI Scale Auto");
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
                savedValue = mc.options.guiScale().get();
            }
            mc.options.guiScale().set(0);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.guiScale().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
