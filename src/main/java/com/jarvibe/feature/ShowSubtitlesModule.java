package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class ShowSubtitlesModule extends Module {
    private static Boolean savedValue = null;
    private boolean pendingApply = false;

    public ShowSubtitlesModule() {
        super("Show Subtitles");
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
                savedValue = mc.options.showSubtitles().get();
            }
            mc.options.showSubtitles().set(true);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.showSubtitles().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
