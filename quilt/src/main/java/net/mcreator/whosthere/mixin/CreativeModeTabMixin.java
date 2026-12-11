package net.mcreator.whosthere.mixin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.mcreator.whosthere.init.WhosThereModItems;

@Mixin(CreativeModeTab.class)
public abstract class CreativeModeTabMixin {
    @Shadow
    private Collection<ItemStack> displayItems;

    @Shadow
    private Set<ItemStack> displayItemsSearchTab;

    @Inject(method = "buildContents", at = @At("TAIL"))
    private void whosThere$addSpawnEggs(CreativeModeTab.ItemDisplayParameters parameters, CallbackInfo ci) {
        if ((Object) this != BuiltInRegistries.CREATIVE_MODE_TAB.get(
                CreativeModeTabsAccessor.whosThere$getSpawnEggs()))
            return;

        List<ItemStack> spawnEggs = List.of(
                new ItemStack(WhosThereModItems.GHOST_PLAYER_SPAWN_EGG),
                new ItemStack(WhosThereModItems.WHITE_EYE_SPAWN_EGG),
                new ItemStack(WhosThereModItems.EMPTY_STEVE_SPAWN_EGG),
                new ItemStack(WhosThereModItems.EMPTY_ALEX_SPAWN_EGG));
        List<ItemStack> updatedItems = new ArrayList<>(displayItems);
        updatedItems.addAll(spawnEggs);
        displayItems = updatedItems;

        Set<ItemStack> updatedSearchItems = new LinkedHashSet<>(displayItemsSearchTab);
        updatedSearchItems.addAll(spawnEggs);
        displayItemsSearchTab = updatedSearchItems;
    }
}
