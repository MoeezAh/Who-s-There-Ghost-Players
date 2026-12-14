
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;

import net.mcreator.whosthere.WhosThereMod;

public class WhosThereModItems {
    public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(Registries.ITEM,
            WhosThereMod.MOD_ID);
    public static final DeferredHolder<Item, Item> GHOST_PLAYER_SPAWN_EGG = REGISTRY.register("ghost_player_spawn_egg",
            () -> new DeferredSpawnEggItem(WhosThereModEntities.GHOST_PLAYER, -1, -1, new Item.Properties()));
    public static final DeferredHolder<Item, Item> WHITE_EYE_SPAWN_EGG = REGISTRY.register("white_eye_spawn_egg",
            () -> new DeferredSpawnEggItem(WhosThereModEntities.WHITE_EYE, -1, -1, new Item.Properties()));
    public static final DeferredHolder<Item, Item> EMPTY_STEVE_SPAWN_EGG = REGISTRY.register("empty_steve_spawn_egg",
            () -> new DeferredSpawnEggItem(WhosThereModEntities.EMPTY_STEVE, -1, -11652070, new Item.Properties()));
    public static final DeferredHolder<Item, Item> EMPTY_ALEX_SPAWN_EGG = REGISTRY.register("empty_alex_spawn_egg",
            () -> new DeferredSpawnEggItem(WhosThereModEntities.EMPTY_ALEX, -1, -1733313, new Item.Properties()));
    // Start of user code block custom items
    // End of user code block custom items
}
