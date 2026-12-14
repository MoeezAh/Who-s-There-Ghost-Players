package net.mcreator.whosthere.procedures;

import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.ICancellableEvent;
import net.neoforged.neoforge.event.entity.living.LivingAttackEvent;

import net.minecraft.world.entity.Entity;

import net.mcreator.whosthere.entity.GhostPlayerEntity;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class GhostPlayerHurtProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingAttackEvent event) {
        if (event != null && event.getEntity() != null) {
            execute(event, event.getEntity());
        }
    }

    public static void execute(Entity entity) {
        execute(null, entity);
    }

    private static void execute(@Nullable ICancellableEvent event, Entity entity) {
        if (entity == null)
            return;
        if (entity instanceof GhostPlayerEntity) {
            if (event != null) {
                event.setCanceled(true);
            }
        }
    }
}
