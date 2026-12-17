package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class OperatorItemsTabModule extends Module {
    private static Boolean savedValue = null;
    private boolean pendingApply = false;

    public OperatorItemsTabModule() {
        super("Operator Items Tab");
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
                savedValue = mc.options.operatorItemsTab().get();
            }
            mc.options.operatorItemsTab().set(true);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.operatorItemsTab().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
