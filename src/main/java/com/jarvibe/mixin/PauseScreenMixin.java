package com.jarvibe.mixin;

import com.jarvibe.gui.ClickGuiScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PauseScreen.class)
public abstract class PauseScreenMixin extends Screen {
    protected PauseScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void jarvibe$menuButton(CallbackInfo ci) {
        this.addRenderableWidget(Button.builder(Component.literal("JarVibe Menu"), button -> {
            if (this.minecraft != null) {
                this.minecraft.setScreen(new ClickGuiScreen());
            }
        }).bounds(4, 4, 100, 20).build());
    }
}
