package com.jarvibe.util;

import com.mojang.blaze3d.platform.NativeImage;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public final class WallpaperManager {
    public static final Identifier ID = Identifier.fromNamespaceAndPath("jarvibe", "wallpaper");
    private static final Path FILE = FabricLoader.getInstance().getConfigDir()
            .resolve("jar-vibe").resolve("wallpaper.png");

    private static long lastLoaded = Long.MIN_VALUE;

    private WallpaperManager() {
    }

    public static Path file() {
        return FILE;
    }

    public static boolean ready() {
        if (!Files.exists(FILE)) {
            return false;
        }
        long modified;
        try {
            modified = Files.getLastModifiedTime(FILE).toMillis();
        } catch (IOException e) {
            return false;
        }
        if (modified == lastLoaded) {
            return true;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc == null || mc.getTextureManager() == null) {
            return false;
        }
        try (InputStream in = Files.newInputStream(FILE)) {
            NativeImage image = NativeImage.read(in);
            mc.getTextureManager().register(ID, new DynamicTexture(
                    (java.util.function.Supplier<String>) () -> "JarVibe Wallpaper", image));
            lastLoaded = modified;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void draw(GuiGraphics g, int width, int height) {
        g.blit(ID, 0, 0, width, height, 0.0F, 0.0F, 1.0F, 1.0F);
        g.fill(0, 0, width, height, 0x66000000);
    }
}
