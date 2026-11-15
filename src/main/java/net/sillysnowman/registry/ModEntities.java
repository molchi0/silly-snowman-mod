package net.sillysnowman.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.sillysnowman.SillySnowmanMod;
import net.sillysnowman.entity.SillySnowman;

public final class ModEntities {
    private ModEntities() {}

    public static final EntityType<SillySnowman> SILLY_SNOWMAN = register(
            "silly_snowman",
            EntityType.Builder.<SillySnowman>of(SillySnowman::new, MobCategory.MONSTER)
                    .sized(0.7F, 1.9F)
                    .clientTrackingRange(8)
    );

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, SillySnowmanMod.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    /** Вызов нужен, чтобы статические поля инициализировались в нужный момент. */
    public static void init() {}
}
