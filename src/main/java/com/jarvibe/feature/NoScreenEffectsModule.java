package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class NoScreenEffectsModule extends Module {
    public static Double savedScale = null;
    private boolean pendingApply = false;

    public NoScreenEffectsModule() {
        super("No Screen Effects");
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
            if (savedScale == null) {
                savedScale = mc.options.screenEffectScale().get();
            }
            mc.options.screenEffectScale().set(0.0);
            pendingApply = false;
        } else if (savedScale != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedScale != null) {
            mc.options.screenEffectScale().set(savedScale);
            savedScale = null;
        }
        pendingApply = false;
    }
}
