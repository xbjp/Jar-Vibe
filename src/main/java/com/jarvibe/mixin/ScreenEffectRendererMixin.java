package com.jarvibe.mixin;

import com.jarvibe.JarVibeClient;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ScreenEffectRenderer.class)
public abstract class ScreenEffectRendererMixin {

    @Shadow
    private static void renderFire(PoseStack poseStack, MultiBufferSource buffer, TextureAtlasSprite sprite) {
        throw new AssertionError();
    }

    private static boolean jarvibe$renderingLowFire = false;

    @Inject(method = "renderFire(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V",
            at = @At("HEAD"), cancellable = true)
    private static void jarvibe$lowFire(PoseStack poseStack, MultiBufferSource buffer,
                                        TextureAtlasSprite sprite, CallbackInfo ci) {
        if (JarVibeClient.flagEnabled("No Fire Overlay")) {
            ci.cancel();
            return;
        }
        if (JarVibeClient.flagEnabled("Low Fire") && !jarvibe$renderingLowFire) {
            ci.cancel();
            jarvibe$renderingLowFire = true;
            try {
                poseStack.pushPose();
                poseStack.translate(0.25F, 0.35F, 0.25F);
                poseStack.scale(0.5F, 0.5F, 0.5F);
                renderFire(poseStack, buffer, sprite);
                poseStack.popPose();
            } finally {
                jarvibe$renderingLowFire = false;
            }
        }
    }
}
