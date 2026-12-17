package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class MinimalParticlesModule extends Module {
    private static net.minecraft.server.level.ParticleStatus savedValue = null;
    private boolean pendingApply = false;

    public MinimalParticlesModule() {
        super("Minimal Particles");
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
                savedValue = mc.options.particles().get();
            }
            mc.options.particles().set(net.minecraft.server.level.ParticleStatus.MINIMAL);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.particles().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
