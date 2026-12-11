package net.mcreator.whosthere.procedures;

import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.network.WhosThereModVariables;

public class Eyes4Procedure {
    public static boolean execute(Entity entity) {
        if (entity == null)
            return false;
        if (WhosThereModVariables.getPlayerVariables(entity).eyes <= 145
                && WhosThereModVariables.getPlayerVariables(entity).eyes > 116) {
            return true;
        }
        return false;
    }
}
