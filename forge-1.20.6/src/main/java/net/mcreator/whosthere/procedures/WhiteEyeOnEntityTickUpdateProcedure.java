package net.mcreator.whosthere.procedures;

import java.util.Comparator;
import java.util.List;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;
import net.mcreator.whosthere.init.WhosThereModMobEffects;

public class WhiteEyeOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;

        Vec3 position = new Vec3(x, y, z);
        Player nearestPlayerWithin30 = getNearestPlayer(world, position, 30);
        if (nearestPlayerWithin30 == null) {
            Player nearestPlayerWithin60 = getNearestPlayer(world, position, 60);
            if (nearestPlayerWithin60 != null && entity instanceof Mob mob) {
                mob.getNavigation().moveTo(
                        nearestPlayerWithin60.getX(),
                        nearestPlayerWithin60.getY(),
                        nearestPlayerWithin60.getZ(),
                        3);
            }
        } else {
            boolean aggressive = entity.getPersistentData().getBoolean("whos_there:aggressive");
            if (!aggressive && world.getBlockState(BlockPos.containing(x, y - 1, z)).canOcclude())
                entity.setDeltaMovement(Vec3.ZERO);

            entity.lookAt(EntityAnchorArgument.Anchor.EYES,
                    new Vec3(nearestPlayerWithin30.getX(), nearestPlayerWithin30.getY(),
                            nearestPlayerWithin30.getZ()));
            if (aggressive && entity instanceof Mob mob) {
                mob.getNavigation().moveTo(
                        nearestPlayerWithin30.getX(),
                        nearestPlayerWithin30.getY(),
                        nearestPlayerWithin30.getZ(),
                        3);
            }
        }

        List<Player> nearbyPlayers = getNearbyPlayers(world, position, 4);
        boolean jumpscareArmed = true;
        if (entity instanceof Mob mob && mob.getSpawnType() == MobSpawnType.SPAWN_EGG) {
            var data = entity.getPersistentData();
            String jumpscareArmedKey = "whos_there:egg_spawn_jumpscare_armed";
            if (nearbyPlayers.isEmpty())
                data.putBoolean(jumpscareArmedKey, true);
            jumpscareArmed = data.getBoolean(jumpscareArmedKey);
        }
        if (!entity.level().isClientSide() && !nearbyPlayers.isEmpty() && jumpscareArmed
                && Math.random() < (double) GhostPlayersConfigConfiguration.WHITEEYESJUMPSCARE.get()) {
            List<Entity> nearbyEntities = world
                    .getEntitiesOfClass(Entity.class, new AABB(position, position).inflate(2), entityInRange -> true)
                    .stream()
                    .sorted(Comparator.comparingDouble(entityInRange -> entityInRange.distanceToSqr(position)))
                    .toList();
            for (Entity target : nearbyEntities) {
                if (target instanceof Player || target instanceof ServerPlayer) {
                    if (Math.random() < 0.45) {
                        if (target instanceof LivingEntity livingEntity && !livingEntity.level().isClientSide())
                            livingEntity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 340, 0));
                        if (target instanceof LivingEntity livingEntity && !livingEntity.level().isClientSide())
                            livingEntity.addEffect(new MobEffectInstance(
                                    WhosThereModMobEffects.JUMPSCARE.getHolder().orElseThrow(), 150, 0, false, false));
                        playGhostScream(world, target);
                        if (target instanceof LivingEntity livingEntity && !livingEntity.level().isClientSide())
                            livingEntity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 210, 0));
                        if (target instanceof LivingEntity livingEntity && !livingEntity.level().isClientSide())
                            livingEntity.addEffect(
                                    new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 280, 99, false, false));
                    } else {
                        if (target instanceof LivingEntity livingEntity && !livingEntity.level().isClientSide())
                            livingEntity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 120, 0));
                        target.hurt(
                                new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                                        .getHolderOrThrow(DamageTypes.PLAYER_ATTACK)),
                                (float) ((LivingEntity) entity)
                                        .getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE)
                                        .getValue());
                    }
                    if (!entity.level().isClientSide())
                        entity.discard();
                }
            }
        }

        if (!entity.level().isClientSide()) {
            var data = entity.getPersistentData();
            String lifetimeKey = "white_eye_lifetime_ticks";
            if (!data.contains(lifetimeKey))
                data.putInt(lifetimeKey, (int) (double) GhostPlayersConfigConfiguration.WHITEEYESDESPAWN.get());
            int lifetimeTicks = data.getInt(lifetimeKey);
            if (lifetimeTicks <= 1)
                entity.discard();
            else
                data.putInt(lifetimeKey, lifetimeTicks - 1);
        }
    }

    private static Player getNearestPlayer(LevelAccessor world, Vec3 position, double searchSize) {
        return getNearbyPlayers(world, position, searchSize)
                .stream()
                .min(Comparator.comparingDouble(player -> player.distanceToSqr(position)))
                .orElse(null);
    }

    private static List<Player> getNearbyPlayers(LevelAccessor world, Vec3 position, double searchSize) {
        return world.getEntitiesOfClass(
                Player.class,
                AABB.ofSize(position, searchSize, searchSize, searchSize),
                player -> true);
    }

    private static void playGhostScream(LevelAccessor world, Entity target) {
        if (world instanceof Level level) {
            var sound = ForgeRegistries.SOUND_EVENTS
                    .getValue(ResourceLocation.tryParse("whos_there:ghost_scream"));
            if (!level.isClientSide()) {
                level.playSound(null, BlockPos.containing(target.getX(), target.getY(), target.getZ()), sound,
                        SoundSource.NEUTRAL, 1, 1);
            } else {
                level.playLocalSound(target.getX(), target.getY(), target.getZ(), sound, SoundSource.NEUTRAL, 1, 1,
                        false);
            }
        }
    }
}
