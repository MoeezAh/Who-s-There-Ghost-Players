package net.mcreator.whosthere.procedures;

import net.minecraft.world.entity.Entity;

public class Eyes0DisplayOverlayIngameProcedure {
    public static boolean execute(Entity entity) {
        if (entity == null)
            return false;
        return JumpscareOverlayFrameProcedure.execute(entity, 0);
    }
}
