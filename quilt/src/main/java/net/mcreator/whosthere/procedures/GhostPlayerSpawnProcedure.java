package net.mcreator.whosthere.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;

import net.mcreator.whosthere.network.WhosThereModVariables;
import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;

public class GhostPlayerSpawnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (y < 50 && !world.canSeeSkyFromBelowWater(BlockPos.containing(x, y, z)) && (entity.level().dimension()) == Level.OVERWORLD) {
			if (WhosThereModVariables.getPlayerVariables(entity).GhostSpawn >= (double) GhostPlayersConfigConfiguration.GHOSTSPAWNTIMER.get()
					&& WhosThereModVariables.getPlayerVariables(entity).SpawnActive == false) {
				{
					boolean _setval = true;
					WhosThereModVariables.getPlayerVariables(entity).SpawnActive = _setval;
					WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
				}
				{
					double _setval = 0;
					WhosThereModVariables.getPlayerVariables(entity).GhostSpawn = _setval;
					WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
				}
			} else {
				if (WhosThereModVariables.getPlayerVariables(entity).SpawnActive == false) {
					{
						double _setval = WhosThereModVariables.getPlayerVariables(entity).GhostSpawn + 1;
						WhosThereModVariables.getPlayerVariables(entity).GhostSpawn = _setval;
						WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
					}
				}
			}
		}
	}
}
