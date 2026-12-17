package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class EntityDistanceMaxModule extends Module {
    private static Double savedValue = null;
    private boolean pendingApply = false;

    public EntityDistanceMaxModule() {
        super("Entity Distance Max");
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
                savedValue = mc.options.entityDistanceScaling().get();
            }
            mc.options.entityDistanceScaling().set(2.0D);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.entityDistanceScaling().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
