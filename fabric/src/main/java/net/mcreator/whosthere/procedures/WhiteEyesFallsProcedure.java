package net.mcreator.whosthere.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.entity.WhiteEyeEntity;
import net.mcreator.whosthere.entity.GhostPlayerEntity;
import net.mcreator.whosthere.entity.EmptySteveEntity;
import net.mcreator.whosthere.entity.EmptyAlexEntity;

public class WhiteEyesFallsProcedure {
	public static void execute(Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof WhiteEyeEntity || entity instanceof GhostPlayerEntity || entity instanceof EmptySteveEntity || entity instanceof EmptyAlexEntity) {
		}
	}
}
