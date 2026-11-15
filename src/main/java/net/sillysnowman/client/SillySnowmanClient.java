package net.sillysnowman.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.sillysnowman.registry.ModEntities;

public class SillySnowmanClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.SILLY_SNOWMAN, SillySnowmanRenderer::new);
    }
}
