package net.mcreator.whosthere.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.entity.GhostPlayerEntity;

public class GhostPlayerHurtProcedure {
    public static void execute(Entity entity) {
        if (entity == null)
            return;
        if (entity instanceof GhostPlayerEntity) {
        }
    }
}
