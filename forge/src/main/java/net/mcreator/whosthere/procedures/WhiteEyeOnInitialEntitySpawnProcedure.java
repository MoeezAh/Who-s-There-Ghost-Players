package net.mcreator.whosthere.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;

import net.mcreator.whosthere.entity.WhiteEyeEntity;
import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class WhiteEyeOnInitialEntitySpawnProcedure {
	@SubscribeEvent
	public static void onEntitySpawned(EntityJoinLevelEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof WhiteEyeEntity whiteEye && whiteEye.getSpawnType() != null
				&& whiteEye.getSpawnType() != MobSpawnType.SPAWN_EGG
				&& Math.random() < GhostPlayersConfigConfiguration.WHITEEYESDESPAWNCHANCE.get()) {
			if (event != null && event.isCancelable()) {
				event.setCanceled(true);
			} else if (event != null && event.hasResult()) {
				event.setResult(Event.Result.DENY);
			}
		}
	}
}
