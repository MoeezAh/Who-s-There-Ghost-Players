
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;

public class WhosThereModItems {
    public static Item GHOST_PLAYER_SPAWN_EGG;
    public static Item WHITE_EYE_SPAWN_EGG;
    public static Item EMPTY_STEVE_SPAWN_EGG;
    public static Item EMPTY_ALEX_SPAWN_EGG;

    public static void register() {
        GHOST_PLAYER_SPAWN_EGG = Registry.register(BuiltInRegistries.ITEM,
                new ResourceLocation("whos_there", "ghost_player_spawn_egg"),
                new SpawnEggItem(WhosThereModEntities.GHOST_PLAYER, -1, -1, new Item.Properties()));
        WHITE_EYE_SPAWN_EGG = Registry.register(BuiltInRegistries.ITEM,
                new ResourceLocation("whos_there", "white_eye_spawn_egg"),
                new SpawnEggItem(WhosThereModEntities.WHITE_EYE, -1, -1, new Item.Properties()));
        EMPTY_STEVE_SPAWN_EGG = Registry.register(BuiltInRegistries.ITEM,
                new ResourceLocation("whos_there", "empty_steve_spawn_egg"),
                new SpawnEggItem(WhosThereModEntities.EMPTY_STEVE, -1, -11652070, new Item.Properties()));
        EMPTY_ALEX_SPAWN_EGG = Registry.register(BuiltInRegistries.ITEM,
                new ResourceLocation("whos_there", "empty_alex_spawn_egg"),
                new SpawnEggItem(WhosThereModEntities.EMPTY_ALEX, -1, -1733313, new Item.Properties()));
    }
}
