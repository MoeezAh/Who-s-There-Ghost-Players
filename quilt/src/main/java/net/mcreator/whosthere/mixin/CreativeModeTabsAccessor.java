package net.mcreator.whosthere.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;

@Mixin(CreativeModeTabs.class)
public interface CreativeModeTabsAccessor {
    @Accessor("SPAWN_EGGS")
    static ResourceKey<CreativeModeTab> whosThere$getSpawnEggs() {
        throw new AssertionError();
    }
}
