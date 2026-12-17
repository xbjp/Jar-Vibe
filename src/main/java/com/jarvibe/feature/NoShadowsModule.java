package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;


public class NoShadowsModule extends Module {
    public static Boolean saved = null;
    private boolean pendingApply = false;

    public NoShadowsModule() {
        super("No Shadows");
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
                saved = mc.options.entityShadows().get();
            }
            mc.options.entityShadows().set(true);
            pendingApply = false;
        } else if (saved != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && saved != null) {
            mc.options.entityShadows().set(saved);
            saved = null;
        }
        pendingApply = false;
    }
}
