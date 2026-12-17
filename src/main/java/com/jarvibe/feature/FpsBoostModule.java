package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class FpsBoostModule extends Module {
    public static Boolean savedVsync = null;
    public static Integer savedLimit = null;
    private boolean pendingApply = false;

    public FpsBoostModule() {
        super("FPS Boost");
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
            if (savedVsync == null) {
                savedVsync = mc.options.enableVsync().get();
            }
            if (savedLimit == null) {
                savedLimit = mc.options.framerateLimit().get();
            }
            mc.options.enableVsync().set(false);
            mc.options.framerateLimit().set(260);
            pendingApply = false;
        } else if (savedVsync != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedVsync != null && savedLimit != null) {
            mc.options.enableVsync().set(savedVsync);
            mc.options.framerateLimit().set(savedLimit);
            savedVsync = null;
            savedLimit = null;
        }
        pendingApply = false;
    }
}
