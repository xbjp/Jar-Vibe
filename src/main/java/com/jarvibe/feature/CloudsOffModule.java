package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;

public class CloudsOffModule extends Module {
    public static String savedClouds = null;
    private boolean pendingApply = false;

    public CloudsOffModule() {
        super("Clouds Off");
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
            if (savedClouds == null) {
                savedClouds = mc.options.cloudStatus().get().name();
            }
            mc.options.cloudStatus().set(CloudStatus.OFF);
            pendingApply = false;
        } else if (savedClouds != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedClouds != null) {
            mc.options.cloudStatus().set(CloudStatus.valueOf(savedClouds));
            savedClouds = null;
        }
        pendingApply = false;
    }
}
