
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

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
                CreativeModeTab.builder(CreativeModeTab.Row.TOP, 11)
                        .title(net.minecraft.network.chat.Component.literal("Who's There")).build());
    }
}
