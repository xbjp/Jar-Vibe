package com.jarvibe.mixin;

import com.jarvibe.JarVibeClient;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {

    @Inject(method = "hasFoil()Z", at = @At("HEAD"), cancellable = true)
    private void jarvibe$noGlint(CallbackInfoReturnable<Boolean> cir) {
        if (JarVibeClient.flagEnabled("No Glint")) {
            cir.setReturnValue(false);
        }
    }
}
