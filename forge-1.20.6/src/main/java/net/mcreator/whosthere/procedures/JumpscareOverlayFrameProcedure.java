package net.mcreator.whosthere.procedures;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.whosthere.init.WhosThereModMobEffects;

public class JumpscareOverlayFrameProcedure {
    private static final int EFFECT_DURATION = 150;
    private static final int TICKS_PER_FRAME = 29;

    public static boolean execute(Entity entity, int frame) {
        if (!(entity instanceof LivingEntity livingEntity))
            return false;
        MobEffectInstance effect = livingEntity
                .getEffect(WhosThereModMobEffects.JUMPSCARE.getHolder().orElseThrow());
        if (effect == null)
            return false;
        int elapsedTicks = Math.max(1, EFFECT_DURATION + 1 - effect.getDuration());
        return elapsedTicks >= frame * TICKS_PER_FRAME + 1
                && elapsedTicks <= (frame + 1) * TICKS_PER_FRAME;
    }
}
