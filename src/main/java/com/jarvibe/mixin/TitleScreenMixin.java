package com.jarvibe.mixin;

import com.jarvibe.JarVibeClient;
import com.jarvibe.util.WallpaperManager;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.SafetyScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin extends Screen {
    private static final String[] SPLASHES = {
            "Also try Vanilla!", "Built on Fabric!", "Punch those FPS!", "Right Shift opens the menu!",
            "Mobile ready!", "Vibe responsibly!", "Now with 49 modules!"
    };
    private static final String[] LABELS = {"Singleplayer", "Multiplayer", "Options...", "Quit Game"};

    protected TitleScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = "init()V", at = @At("TAIL"))
    private void jarvibe$clearVanilla(CallbackInfo ci) {
        if (JarVibeClient.flagEnabled("Custom Menu")) {
            this.clearWidgets();
        }
    }

    @Inject(method = "render(Lnet/minecraft/client/gui/GuiGraphics;IIF)V",
            at = @At("HEAD"), cancellable = true)
    private void jarvibe$render(GuiGraphics g, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (!JarVibeClient.flagEnabled("Custom Menu")) {
            return;
        }
        int accent = JarVibeClient.getAccent();
        Font f = this.font;

        if (WallpaperManager.ready()) {
            WallpaperManager.draw(g, this.width, this.height);
        } else {
            g.fillGradient(0, 0, this.width, this.height, 0xFF191512, 0xFF0B0A08);
        }
        g.fill(0, 0, this.width, 1, accent);
        g.fill(0, this.height - 1, this.width, this.height, accent);

        float ts = this.width >= 260 ? 2.0f : 1.5f;
        int nameW = f.width("JARVIBE");
        int ty = 3;
        g.pose().pushMatrix();
        g.pose().scale(ts, ts);
        g.drawString(f, "JARVIBE", (int) ((this.width - nameW * ts) / (2 * ts)) + 1, (int) ((ty + 1) / ts), 0xFF000000, true);
        g.drawString(f, "JARVIBE", (int) ((this.width - nameW * ts) / (2 * ts)), (int) (ty / ts), accent, true);
        g.pose().popMatrix();

        int titleBottom = ty + (int) (9 * ts);
        g.fill(this.width / 2 - 30, titleBottom + 1, this.width / 2 + 30, titleBottom + 2, accent);

        String sub = "FABRIC CLIENT  •  " + (this.minecraft != null ? this.minecraft.getLaunchedVersion() : "1.21.11");
        g.drawCenteredString(f, sub, this.width / 2, titleBottom + 4, 0xFF9A938B);

        long slot = System.currentTimeMillis() / 3000L;
        String splash = SPLASHES[(int) (Math.abs(slot) % SPLASHES.length)];
        g.drawCenteredString(f, splash, this.width / 2, titleBottom + 14, accent);

        int[][] rects = jarvibe$rects();
        for (int i = 0; i < rects.length; i++) {
            int[] r = rects[i];
            boolean hov = mouseX >= r[0] && mouseX < r[0] + r[2] && mouseY >= r[1] && mouseY < r[1] + r[3];
            int fill = hov ? accent : 0xB314120F;
            int text = hov ? 0xFF16110C : 0xFFF2EDE7;
            int outline = (accent & 0x00FFFFFF) | (hov ? 0xFF000000 : 0x70000000);
            g.fill(r[0], r[1], r[0] + r[2], r[1] + r[3], fill);
            g.renderOutline(r[0], r[1], r[2], r[3], outline);
            g.drawCenteredString(f, LABELS[i], r[0] + r[2] / 2, r[1] + (r[3] - 8) / 2, text);
        }

        String left = "Minecraft " + (this.minecraft != null ? this.minecraft.getLaunchedVersion() : "");
        String right = "JarVibe v" + JarVibeClient.VERSION;
        g.drawString(f, left, 4, this.height - 11, 0xFF8A8279, true);
        g.drawString(f, right, this.width - f.width(right) - 4, this.height - 11, accent, true);

        ci.cancel();
    }

    @Inject(method = "mouseClicked(Lnet/minecraft/client/input/MouseButtonEvent;Z)Z",
            at = @At("HEAD"), cancellable = true)
    private void jarvibe$click(MouseButtonEvent event, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
        if (!JarVibeClient.flagEnabled("Custom Menu")) {
            return;
        }
        int mx = (int) event.x();
        int my = (int) event.y();
        int[][] rects = jarvibe$rects();
        for (int i = 0; i < rects.length; i++) {
            int[] r = rects[i];
            if (mx >= r[0] && mx < r[0] + r[2] && my >= r[1] && my < r[1] + r[3]) {
                TitleScreen self = (TitleScreen) (Object) this;
                switch (i) {
                    case 0 -> this.minecraft.setScreen(new SelectWorldScreen(self));
                    case 1 -> {
                        if (this.minecraft.options.skipMultiplayerWarning) {
                            this.minecraft.setScreen(new JoinMultiplayerScreen(self));
                        } else {
                            this.minecraft.setScreen(new SafetyScreen(self));
                        }
                    }
                    case 2 -> this.minecraft.setScreen(new OptionsScreen(self, this.minecraft.options));
                    case 3 -> this.minecraft.stop();
                }
                cir.setReturnValue(true);
                return;
            }
        }
    }

    private int[][] jarvibe$rects() {
        boolean grid = this.width < 230;
        int bh = this.height < 130 ? 14 : 20;
        int gap = this.height < 130 ? 3 : 4;
        int bw = Math.min(grid ? 170 : 200, this.width - 24);
        int bx = (this.width - bw) / 2;
        int[][] rects = new int[4][4];
        int total = grid ? 2 * bh + gap : 4 * bh + 3 * gap;
        int top = this.height - 16 - total;
        top = Math.max(top, 34);
        if (grid) {
            int cw = (bw - gap) / 2;
            rects[0] = new int[]{bx, top, cw, bh};
            rects[1] = new int[]{bx + cw + gap, top, bw - cw - gap, bh};
            rects[2] = new int[]{bx, top + bh + gap, cw, bh};
            rects[3] = new int[]{bx + cw + gap, top + bh + gap, bw - cw - gap, bh};
        } else {
            for (int i = 0; i < 4; i++) {
                rects[i] = new int[]{bx, top + i * (bh + gap), bw, bh};
            }
        }
        return rects;
    }
}
