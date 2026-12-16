package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class FpsBoostModule extends Module {
    private Boolean savedVsync = null;
    private Integer savedLimit = null;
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
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && savedVsync != null) {
            mc.options.enableVsync().set(savedVsync);
            mc.options.framerateLimit().set(savedLimit);
        }
        savedVsync = null;
        savedLimit = null;
        pendingApply = false;
    }

    @Override
    public void onFirstTick(Minecraft mc) {
        if (!pendingApply || mc.options == null) {
            return;
        }
        savedVsync = mc.options.enableVsync().get();
        savedLimit = mc.options.framerateLimit().get();
        mc.options.enableVsync().set(false);
        mc.options.framerateLimit().set(260);
        pendingApply = false;
    }
}
