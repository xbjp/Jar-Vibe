package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.Minecraft;

public class AttackIndicatorOffModule extends Module {
    public static AttackIndicatorStatus saved = null;
    private boolean pendingApply = false;

    public AttackIndicatorOffModule() {
        super("Attack Indicator Off");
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
                saved = mc.options.attackIndicator().get();
            }
            mc.options.attackIndicator().set(AttackIndicatorStatus.OFF);
            pendingApply = false;
        } else if (saved != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && saved != null) {
            mc.options.attackIndicator().set(saved);
            saved = null;
        }
        pendingApply = false;
    }
}
