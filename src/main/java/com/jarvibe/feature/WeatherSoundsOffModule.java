package com.jarvibe.feature;

import com.jarvibe.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundSource;
public class WeatherSoundsOffModule extends Module {
    private static Double savedValue = null;
    private boolean pendingApply = false;

    public WeatherSoundsOffModule() {
        super("Weather Sounds Off");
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
                savedValue = mc.options.getSoundSourceOptionInstance(net.minecraft.sounds.SoundSource.WEATHER).get();
            }
            mc.options.getSoundSourceOptionInstance(net.minecraft.sounds.SoundSource.WEATHER).set(0.0D);
            pendingApply = false;
        } else if (savedValue != null) {
            restore();
        }
    }

    private void restore() {
        Minecraft mc = Minecraft.getInstance();
        if (mc != null && mc.options != null && savedValue != null) {
            mc.options.getSoundSourceOptionInstance(net.minecraft.sounds.SoundSource.WEATHER).set(savedValue);
            savedValue = null;
        }
        pendingApply = false;
    }
}
