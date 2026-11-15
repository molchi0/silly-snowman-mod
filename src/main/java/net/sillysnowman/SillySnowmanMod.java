package net.sillysnowman;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.Identifier;
import net.sillysnowman.entity.SillySnowman;
import net.sillysnowman.registry.ModEntities;
import net.sillysnowman.registry.ModItems;
import net.sillysnowman.spawn.StormSpawner;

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

        // Естественного спавна по биомам нет: дурные снеговики приходят с грозой, в любом биоме.
        ServerTickEvents.END_SERVER_TICK.register(StormSpawner::tick);
    }
}
