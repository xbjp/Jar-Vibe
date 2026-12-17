package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.CloudStatus;
import net.minecraft.server.level.ParticleStatus;

public class GraphicsFastModule extends Module {
    private static ParticleStatus savedParticles = null;
    private static CloudStatus savedClouds = null;
    private static Integer savedMipmap = null;
    private static Double savedEntityDistance = null;
    private boolean pendingApply = false;

    public GraphicsFastModule() {
        super("Graphics Fast");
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
            if (savedParticles == null) {
                savedParticles = mc.options.particles().get();
            }
            if (savedClouds == null) {
                savedClouds = mc.options.cloudStatus().get();
            }
            if (savedMipmap == null) {
                savedMipmap = mc.options.mipmapLevels().get();
            }
            if (savedEntityDistance == null) {
                savedEntityDistance = mc.options.entityDistanceScaling().get();
            }
            mc.options.particles().set(ParticleStatus.MINIMAL);
            mc.options.cloudStatus().set(CloudStatus.FAST);
            mc.options.mipmapLevels().set(0);
            mc.options.entityDistanceScaling().set(0.75D);
            pendingApply = false;
        } else if (savedParticles != null || savedClouds != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.options == null) {
            return;
        }
        if (savedParticles != null) {
            mc.options.particles().set(savedParticles);
            savedParticles = null;
        }
        if (savedClouds != null) {
            mc.options.cloudStatus().set(savedClouds);
            savedClouds = null;
        }
        if (savedMipmap != null) {
            mc.options.mipmapLevels().set(savedMipmap);
            savedMipmap = null;
        }
        if (savedEntityDistance != null) {
            mc.options.entityDistanceScaling().set(savedEntityDistance);
            savedEntityDistance = null;
        }
        pendingApply = false;
    }
}
