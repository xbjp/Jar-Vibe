package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;


public class NoFovEffectsModule extends Module {
    public static Double saved = null;
    private boolean pendingApply = false;

    public NoFovEffectsModule() {
        super("No FOV Effects");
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
                saved = mc.options.fovEffectScale().get();
            }
            mc.options.fovEffectScale().set(0.0D);
            pendingApply = false;
        } else if (saved != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && saved != null) {
            mc.options.fovEffectScale().set(saved);
            saved = null;
        }
        pendingApply = false;
    }
}
