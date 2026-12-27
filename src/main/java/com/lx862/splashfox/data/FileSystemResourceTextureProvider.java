package com.lx862.splashfox.data;

import com.lx862.splashfox.config.Config;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureProvider2d;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;

/**
 * A texture that reads an image on the user's filesystem.
 */
public class FileSystemResourceTextureProvider extends TextureProvider2d {
    private final String relativePath;

    public FileSystemResourceTextureProvider(String relativePath) {
        this.relativePath = relativePath;
    }

    @Override
    public TextureContents prepareState(final ResourceManager resourceManager, final Identifier identifier) throws IOException {
        try(InputStream input = Files.newInputStream(Config.CUSTOM_IMG_PATH.resolve(relativePath))) {
            return new TextureContents(NativeImage.read(input), new TextureMetadataSection(true, true, MipmapStrategy.MEAN, TextureMetadataSection.DEFAULT_ALPHA_CUTOFF_BIAS));
        }
    }
}