package com.lx862.splashfox.data;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureProvider2d;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

import java.io.IOException;
import java.io.InputStream;

public class BuiltinResourceTextureProvider extends TextureProvider2d {
    private final Identifier textureToLoad;

    public BuiltinResourceTextureProvider(Identifier id) {
        this.textureToLoad = id;
    }

    @Override
    public TextureContents prepareState(final ResourceManager resourceManager, final Identifier identifier) throws IOException {
        final Identifier textureId = textureToLoad;
        final String path = "assets/" + textureId.getNamespace() + "/" + textureId.getPath();

        try(InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream(path)) {
            return new TextureContents(NativeImage.read(input), new TextureMetadataSection(true, true, MipmapStrategy.AUTO, TextureMetadataSection.DEFAULT_ALPHA_CUTOFF_BIAS));
        }
    }
}
