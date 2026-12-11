package net.mcreator.whosthere.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.network.WhosThereModVariables;

public class Eyes0DisplayOverlayIngameProcedure {
    public static boolean execute(Entity entity) {
        if (entity == null)
            return false;
        if (WhosThereModVariables.getPlayerVariables(entity).eyes <= 29
                && WhosThereModVariables.getPlayerVariables(entity).eyes > 0) {
            return true;
        }
        return false;
    }
}
