package net.mcreator.whosthere.procedures;

import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;

import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.entity.WhiteEyeEntity;
import net.mcreator.whosthere.entity.GhostPlayerEntity;
import net.mcreator.whosthere.entity.EmptySteveEntity;
import net.mcreator.whosthere.entity.EmptyAlexEntity;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class WhiteEyesFallsProcedure {
	@SubscribeEvent
	public static void onEntityFall(LivingFallEvent event) {
		if (event != null && event.getEntity() != null) {
			execute(event, event.getEntity());
		}
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable ICancellableEvent event, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof WhiteEyeEntity || entity instanceof GhostPlayerEntity || entity instanceof EmptySteveEntity || entity instanceof EmptyAlexEntity) {
			if (event != null) {
				event.setCanceled(true);
			}
		}
	}
}
