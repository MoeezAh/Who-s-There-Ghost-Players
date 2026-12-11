package net.mcreator.whosthere.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.network.WhosThereModVariables;

public class Eyes3Procedure {
    public static boolean execute(Entity entity) {
        if (entity == null)
            return false;
        if (WhosThereModVariables.getPlayerVariables(entity).eyes <= 116
                && WhosThereModVariables.getPlayerVariables(entity).eyes > 87) {
            return true;
        }
        return false;
    }
}
