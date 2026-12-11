
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
public class WhosThereModTabs {
    public static CreativeModeTab TAB;

    public static void register() {
        TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                new ResourceLocation("whos_there", "whos_there"),
                CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0).title(net.minecraft.network.chat.Component.literal("Who's There")).build());
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.SPAWN_EGGS).register(entries -> {
            entries.accept(WhosThereModItems.GHOST_PLAYER_SPAWN_EGG);
            entries.accept(WhosThereModItems.WHITE_EYE_SPAWN_EGG);
            entries.accept(WhosThereModItems.EMPTY_STEVE_SPAWN_EGG);
            entries.accept(WhosThereModItems.EMPTY_ALEX_SPAWN_EGG);
        });
    }
}
