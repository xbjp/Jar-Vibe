package com.jarvibe.mixin;

import com.jarvibe.JarVibeClient;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    @Inject(method = "bobHurt(Lcom/mojang/blaze3d/vertex/PoseStack;F)V",
            at = @At("HEAD"), cancellable = true)
    private void jarvibe$noHurtCam(PoseStack pose, float partialTick, CallbackInfo ci) {
        if (JarVibeClient.flagEnabled("No Hurt Cam")) {
            ci.cancel();
        }
    }
}
