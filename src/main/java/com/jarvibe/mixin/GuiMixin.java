package com.jarvibe.mixin;

import com.jarvibe.JarVibeClient;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {

    @Inject(method = "renderPortalOverlay(Lnet/minecraft/client/gui/GuiGraphics;F)V",
            at = @At("HEAD"), cancellable = true)
    private void jarvibe$noPortal(GuiGraphics graphics, float alpha, CallbackInfo ci) {
        if (JarVibeClient.flagEnabled("No Portal Overlay")) {
            ci.cancel();
        }
    }

    @Inject(method = "renderConfusionOverlay(Lnet/minecraft/client/gui/GuiGraphics;F)V",
            at = @At("HEAD"), cancellable = true)
    private void jarvibe$noNausea(GuiGraphics graphics, float alpha, CallbackInfo ci) {
        if (JarVibeClient.flagEnabled("No Nausea")) {
            ci.cancel();
        }
    }

    @Inject(method = "renderTextureOverlay(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/resources/Identifier;F)V",
            at = @At("HEAD"), cancellable = true)
    private void jarvibe$noFreeze(GuiGraphics graphics, Identifier texture, float alpha, CallbackInfo ci) {
        if (JarVibeClient.flagEnabled("No Freeze Overlay")
                && "textures/misc/powder_snow_outline.png".equals(texture.getPath())) {
            ci.cancel();
        }
    }
}
