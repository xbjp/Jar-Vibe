package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class TelemetryMinimalModule extends Module {
    private static Boolean savedValue = null;
    private boolean pendingApply = false;

    public TelemetryMinimalModule() {
        super("Telemetry Minimal");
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
                savedValue = mc.options.telemetryOptInExtra().get();
            }
            mc.options.telemetryOptInExtra().set(false);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.telemetryOptInExtra().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
