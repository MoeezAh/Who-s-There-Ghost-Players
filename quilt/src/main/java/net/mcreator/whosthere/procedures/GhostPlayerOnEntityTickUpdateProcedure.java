package net.mcreator.whosthere.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.network.EntityPersistentData;

public class GhostPlayerOnEntityTickUpdateProcedure {
    private static final String NOTICE_VANISH_TICKS = "notice_vanish_ticks";

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;

        var data = EntityPersistentData.get(entity);
        if (data.getBoolean("noticed")) {
            int remainingTicks = data.getInt(NOTICE_VANISH_TICKS);
            if (remainingTicks <= 1) {
                entity.discard();
                return;
            }
            data.putInt(NOTICE_VANISH_TICKS, remainingTicks - 1);
        }

        double pathX = data.getDouble("random_pathx");
        double pathY = data.getDouble("random_pathy");
        double pathZ = data.getDouble("random_pathz");
        if ((pathX != 0 || pathY != 0 || pathZ != 0) && entity instanceof Mob mob) {
            mob.getNavigation().moveTo(
                    x + pathX,
                    y + pathY,
                    z + pathZ,
                    1);
        }

        String lifetimeKey = "ghost_player_lifetime_ticks";
        if (!data.contains(lifetimeKey))
            data.putInt(lifetimeKey, 240);
        int lifetimeTicks = data.getInt(lifetimeKey);
        if (lifetimeTicks <= 1)
            entity.discard();
        else
            data.putInt(lifetimeKey, lifetimeTicks - 1);
    }
}
