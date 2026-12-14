package net.mcreator.whosthere.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.mcreator.whosthere.init.WhosThereModMobEffects;
import net.mcreator.whosthere.procedures.JumpscareEffectExpiresProcedure;

@Mixin(LivingEntity.class)
public abstract class JumpscareEffectRemovalMixin {
    @Inject(method = "onEffectRemoved", at = @At("TAIL"))
    private void whosThere$resetOverlay(MobEffectInstance effect, CallbackInfo ci) {
        if (effect.getEffect() == WhosThereModMobEffects.JUMPSCARE)
            JumpscareEffectExpiresProcedure.execute((LivingEntity) (Object) this);
    }
}
