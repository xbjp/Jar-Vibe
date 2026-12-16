package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.GraphicsPreset;
import net.minecraft.client.Minecraft;

public class LowSpecModule extends Module {
    public static class Saved {
        public String graphics;
        public Boolean entityShadows;
        public Integer biomeBlend;
        public Double entityDistance;
        public Boolean vignette;
        public Boolean transparency;
        public Boolean cutoutLeaves;
    }

    public static Saved saved = null;
    private boolean pendingApply = false;

    public LowSpecModule() {
        super("Low Spec Mode");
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
                saved = new Saved();
                saved.graphics = mc.options.graphicsPreset().get().name();
                saved.entityShadows = mc.options.entityShadows().get();
                saved.biomeBlend = mc.options.biomeBlendRadius().get();
                saved.entityDistance = mc.options.entityDistanceScaling().get();
                saved.vignette = mc.options.vignette().get();
                saved.transparency = mc.options.improvedTransparency().get();
                saved.cutoutLeaves = mc.options.cutoutLeaves().get();
            }
            mc.options.graphicsPreset().set(GraphicsPreset.FAST);
            mc.options.entityShadows().set(false);
            mc.options.biomeBlendRadius().set(1);
            mc.options.entityDistanceScaling().set(Math.min(mc.options.entityDistanceScaling().get(), 0.75));
            mc.options.vignette().set(false);
            mc.options.improvedTransparency().set(false);
            mc.options.cutoutLeaves().set(false);
            pendingApply = false;
        } else if (saved != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.options == null || saved == null) {
            pendingApply = false;
            return;
        }
        if (saved.graphics != null) {
            mc.options.graphicsPreset().set(GraphicsPreset.valueOf(saved.graphics));
        }
        if (saved.entityShadows != null) {
            mc.options.entityShadows().set(saved.entityShadows);
        }
        if (saved.biomeBlend != null) {
            mc.options.biomeBlendRadius().set(saved.biomeBlend);
        }
        if (saved.entityDistance != null) {
            mc.options.entityDistanceScaling().set(saved.entityDistance);
        }
        if (saved.vignette != null) {
            mc.options.vignette().set(saved.vignette);
        }
        if (saved.transparency != null) {
            mc.options.improvedTransparency().set(saved.transparency);
        }
        if (saved.cutoutLeaves != null) {
            mc.options.cutoutLeaves().set(saved.cutoutLeaves);
        }
        saved = null;
        pendingApply = false;
    }
}
