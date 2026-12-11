package net.mcreator.whosthere.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;

public class PlayDeepslateBreakSoundsProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (GhostPlayersConfigConfiguration.BLOCKBREAKINGSOUND.get() == true) {
			if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getBoolean("playBreakSoundBelow") == true && net.mcreator.whosthere.network.EntityPersistentData.get(entity).getBoolean("playBreakSoundAbove") == false) {
				PlaySoundBelowProcedure.execute(world, x, y, z, entity);
			} else if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getBoolean("playBreakSoundAbove") == true && net.mcreator.whosthere.network.EntityPersistentData.get(entity).getBoolean("playBreakSoundBelow") == false) {
				PlaySoundAboveProcedure.execute(world, x, y, z, entity);
			}
		}
	}
}
