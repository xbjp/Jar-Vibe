package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;

public class ChatScale100Module extends Module {
    private static Double savedValue = null;
    private boolean pendingApply = false;

    public ChatScale100Module() {
        super("Chat Scale 100%");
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
                savedValue = mc.options.chatScale().get();
            }
            mc.options.chatScale().set(1.0D);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.chatScale().set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
