package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class GraphicsFastModule extends Module {
    private static net.minecraft.client.GraphicsPreset savedValue = null;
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
            if (savedValue == null) {
                savedValue = mc.options.graphicsPreset().get();
            }
            mc.options.graphicsPreset().set(net.minecraft.client.GraphicsPreset.FAST);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.graphicsPreset().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
