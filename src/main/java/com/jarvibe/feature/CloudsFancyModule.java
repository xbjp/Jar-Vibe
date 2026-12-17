package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class CloudsFancyModule extends Module {
    private static net.minecraft.client.CloudStatus savedValue = null;
    private boolean pendingApply = false;

    public CloudsFancyModule() {
        super("Clouds Fancy");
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
                savedValue = mc.options.cloudStatus().get();
            }
            mc.options.cloudStatus().set(net.minecraft.client.CloudStatus.FANCY);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.cloudStatus().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
