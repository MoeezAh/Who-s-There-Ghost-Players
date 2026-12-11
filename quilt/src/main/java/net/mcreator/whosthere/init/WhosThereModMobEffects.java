
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;

import net.mcreator.whosthere.potion.JumpscareMobEffect;

public class WhosThereModMobEffects {
    public static MobEffect JUMPSCARE;

    public static void register() {
        JUMPSCARE = Registry.register(BuiltInRegistries.MOB_EFFECT,
                new ResourceLocation("whos_there", "jumpscare"), new JumpscareMobEffect());
    }
}
