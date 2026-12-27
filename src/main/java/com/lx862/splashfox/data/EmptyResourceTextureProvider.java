package com.lx862.splashfox.data;

import com.lx862.splashfox.SplashFox;
import net.minecraft.client.renderer.texture.*;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Unique;

import java.io.IOException;

/**
 * Used to replace the mojang logo to hide it.
 */
public class EmptyResourceTextureProvider extends TextureProvider2d {
    @Unique
    private static final Identifier EMPTY_LOGO = SplashFox.id("textures/empty.png");

    public EmptyResourceTextureProvider() {
    }

    @Override
    public TextureContents prepareState(final ResourceManager resourceManager, final Identifier identifier) throws IOException {
        return TextureContents.load(resourceManager, EMPTY_LOGO);
    }
}
