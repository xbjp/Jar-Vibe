package com.jarvibe.mixin;

import com.jarvibe.JarVibeClient;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {

    @Inject(method = "addSkyPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lnet/minecraft/client/Camera;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
            at = @At("HEAD"), cancellable = true)
    private void jarvibe$skyOff(FrameGraphBuilder frameGraphBuilder, Camera camera,
                                GpuBufferSlice fogBuffer, CallbackInfo ci) {
        if (JarVibeClient.flagEnabled("Sky Off")) {
            ci.cancel();
        }
    }

    @Inject(method = "addWeatherPass(Lcom/mojang/blaze3d/framegraph/FrameGraphBuilder;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
            at = @At("HEAD"), cancellable = true)
    private void jarvibe$weatherOff(FrameGraphBuilder frameGraphBuilder, GpuBufferSlice fogBuffer, CallbackInfo ci) {
        if (JarVibeClient.flagEnabled("Weather Off")) {
            ci.cancel();
        }
    }
}
