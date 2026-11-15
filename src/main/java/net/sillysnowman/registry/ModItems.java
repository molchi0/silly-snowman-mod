package net.sillysnowman.registry;

import java.util.function.Function;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.sillysnowman.SillySnowmanMod;

public final class ModItems {
    private ModItems() {}

    public static final Item SILLY_SNOWMAN_SPAWN_EGG = register(
            "silly_snowman_spawn_egg", SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntities.SILLY_SNOWMAN));

    private static Item register(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, SillySnowmanMod.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties.setId(key)));
    }

    public static void init() {}
}
