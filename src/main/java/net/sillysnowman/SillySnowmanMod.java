package net.sillysnowman;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.Identifier;
import net.sillysnowman.entity.SillySnowman;
import net.sillysnowman.registry.ModEntities;
import net.sillysnowman.registry.ModItems;

public class SillySnowmanMod implements ModInitializer {
    public static final String MOD_ID = "silly_snowman";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        // Порядок важен: предметы ссылаются на сущности.
        ModEntities.init();
        ModItems.init();

        FabricDefaultAttributeRegistry.register(ModEntities.SILLY_SNOWMAN, SillySnowman.createAttributes());

        // Естественного спавна нет совсем (ни по биомам, ни во время грозы):
        // только по команде /summon или из яйца призыва.
    }
}
