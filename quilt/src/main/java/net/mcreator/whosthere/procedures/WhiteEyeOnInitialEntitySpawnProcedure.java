package net.mcreator.whosthere.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.entity.WhiteEyeEntity;
import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;

public class WhiteEyeOnInitialEntitySpawnProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof WhiteEyeEntity
				&& Math.random() < GhostPlayersConfigConfiguration.WHITEEYESDESPAWNCHANCE.get())
			entity.discard();
	}
}
