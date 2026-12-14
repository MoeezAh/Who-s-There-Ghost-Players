
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.core.registries.Registries;

import net.mcreator.whosthere.potion.JumpscareMobEffect;
import net.mcreator.whosthere.WhosThereMod;

public class WhosThereModMobEffects {
    public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT,
            WhosThereMod.MOD_ID);
    public static final DeferredHolder<MobEffect, MobEffect> JUMPSCARE = REGISTRY.register("jumpscare",
            () -> new JumpscareMobEffect());
}
