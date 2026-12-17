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
            "Mobile ready!", "Vibe responsibly!", "Now with 209 modules!"
    };
    private static final String[] LABELS = {"SINGLEPLAYER", "MULTIPLAYER", "Options...", "Quit Game"};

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
        int ty = 12;
        jarvibe$moon(g, this.width / 2 - 10, 2, accent);
        g.pose().pushMatrix();
        g.pose().scale(ts, ts);
        g.drawString(f, "JARVIBE", (int) ((this.width - nameW * ts) / (2 * ts)) + 1, (int) ((ty + 1) / ts), 0xFF000000, true);
        g.drawString(f, "JAR", (int) ((this.width - nameW * ts) / (2 * ts)), (int) (ty / ts), accent, true);
        g.drawString(f, "VIBE", (int) ((this.width - nameW * ts) / (2 * ts)) + f.width("JAR"), (int) (ty / ts), 0xFFF3EFE8, true);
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
            boolean primary = i < 2;
            int fill = primary ? (hov ? brighten(accent) : 0xE614120F) : (hov ? 0xFF323238 : 0xCC131316);
            int text = primary ? 0xFFF3EFE8 : (hov ? 0xFFF2EDE7 : 0xFF9A938B);
            com.jarvibe.util.Ui.roundRect(g, r[0], r[1], r[2], r[3], 4, fill);
            if (primary) {
                com.jarvibe.util.Ui.roundRect(g, r[0], r[1], r[2], 1, 0, (accent & 0x00FFFFFF) | 0x90000000);
            } else {
                com.jarvibe.util.Ui.roundOutline(g, r[0], r[1], r[2], r[3], 4,
                        (accent & 0x00FFFFFF) | 0x50000000);
            }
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

    private void jarvibe$moon(GuiGraphics g, int x, int y, int accent) {
        for (int py = 0; py < 9; py++) {
            for (int px = 0; px < 9; px++) {
                int ax = px - 4;
                int ay = py - 4;
                int bx = px - 6;
                boolean inDiscA = ax * ax + ay * ay <= 16;
                boolean inDiscB = bx * bx + ay * ay <= 16;
                if (inDiscA && !inDiscB) {
                    g.fill(x + px, y + py, x + px + 1, y + py + 1, accent);
                }
            }
        }
    }

    private int brighten(int color) {
        int r = Math.min(255, ((color >> 16) & 0xFF) + 30);
        int gr = Math.min(255, ((color >> 8) & 0xFF) + 30);
        int b = Math.min(255, (color & 0xFF) + 30);
        return 0xFF000000 | (r << 16) | (gr << 8) | b;
    }

    private int[][] jarvibe$rects() {
        int bw = Math.min(190, this.width - 24);
        int bx = (this.width - bw) / 2;
        int bigH = this.height < 130 ? 14 : 17;
        int smallH = this.height < 130 ? 12 : 14;
        int gap = 4;
        int total = bigH * 2 + gap * 2 + smallH;
        int top = Math.max(this.height - 16 - total, 36);
        int[][] rects = new int[4][4];
        rects[0] = new int[]{bx, top, bw, bigH};
        rects[1] = new int[]{bx, top + bigH + gap, bw, bigH};
        int half = (bw - gap) / 2;
        int smallY = top + (bigH + gap) * 2;
        rects[2] = new int[]{bx, smallY, half, smallH};
        rects[3] = new int[]{bx + half + gap, smallY, bw - half - gap, smallH};
        return rects;
    }
}
