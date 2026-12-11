package net.mcreator.whosthere.procedures;

import java.util.Comparator;

import net.minecraftforge.registries.ForgeRegistries;

import net.minecraft.client.Minecraft;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;

public class EmptySteveOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;

        var data = entity.getPersistentData();
        Vec3 position = new Vec3(x, y, z);
        if (data.getBoolean("watch")) {
            Player nearestPlayer = getNearestPlayer(world, position, 25);
            if (nearestPlayer != null && !isCreativeOrSpectator(nearestPlayer)) {
                if (!entity.level().isClientSide())
                    entity.discard();
                playCaveSound(world, position);
            }
        }

        if (data.getBoolean("menacing") && !data.getBoolean("aggressive")) {
            Player nearestPlayer = getNearestPlayer(world, position, 12);
            if (nearestPlayer != null && !isCreativeOrSpectator(nearestPlayer)) {
                if (!entity.level().isClientSide())
                    entity.discard();
                playCaveSound(world, position);
            }
        }

        if (data.getBoolean("aggressive") && data.getBoolean("menacing")) {
            Player nearestPlayer = getNearestPlayer(world, position, 4);
            if (nearestPlayer != null && !isCreativeOrSpectator(nearestPlayer)) {
                nearestPlayer.hurt(
                        new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                                .getHolderOrThrow(DamageTypes.PLAYER_ATTACK)),
                        (float) ((LivingEntity) entity)
                                .getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE)
                                .getValue());
                if (entity instanceof LivingEntity livingEntity)
                    livingEntity.swing(InteractionHand.MAIN_HAND, true);
                if (!entity.level().isClientSide())
                    entity.discard();
                playCaveSound(world, position);
            }
        }

        double walkDistance = GhostPlayersConfigConfiguration.EMPTYPLAYERWALKDISTANCE.get();
        Player nearestWalkTarget = getNearestPlayer(world, position, walkDistance);
        if (nearestWalkTarget != null) {
            entity.lookAt(EntityAnchorArgument.Anchor.EYES,
                    new Vec3(nearestWalkTarget.getX(), nearestWalkTarget.getY() + 1.6, nearestWalkTarget.getZ()));
            if (data.getBoolean("menacing") && !isCreativeOrSpectator(nearestWalkTarget)
                    && entity instanceof Mob mob) {
                mob.getNavigation().moveTo(
                        nearestWalkTarget.getX(),
                        nearestWalkTarget.getY(),
                        nearestWalkTarget.getZ(),
                        0.76);
            }
        }

        if (data.getBoolean("aggressive")) {
            double runDistance = GhostPlayersConfigConfiguration.EMPTYPLAYERRUNDISTANCE.get();
            Player nearestRunTarget = getNearestPlayer(world, position, runDistance);
            if (nearestRunTarget != null && !isCreativeOrSpectator(nearestRunTarget)) {
                if (entity instanceof LivingEntity livingEntity && !livingEntity.level().isClientSide())
                    livingEntity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 5, 4, false, false));
                if (Math.random() < 0.3
                        && world.getBlockState(BlockPos.containing(x, y - 0.2, z)).canOcclude()) {
                    entity.setDeltaMovement(new Vec3(
                            Math.sin(Math.toRadians(entity.getYRot() + 180)) * 0.8,
                            0.3,
                            Math.cos(Math.toRadians(entity.getYRot())) * 0.8));
                }
            }
        }

        if (!entity.level().isClientSide()) {
            String lifetimeKey = "empty_player_lifetime_ticks";
            if (!data.contains(lifetimeKey))
                data.putInt(lifetimeKey, (int) (double) GhostPlayersConfigConfiguration.EMPTYPLAYERDESPAWN.get());
            int lifetimeTicks = data.getInt(lifetimeKey);
            if (lifetimeTicks <= 1)
                entity.discard();
            else
                data.putInt(lifetimeKey, lifetimeTicks - 1);
        }
    }

    private static Player getNearestPlayer(LevelAccessor world, Vec3 position, double searchSize) {
        AABB bounds = AABB.ofSize(position, searchSize, searchSize, searchSize);
        return world.getEntitiesOfClass(Player.class, bounds, player -> true)
                .stream()
                .min(Comparator.comparingDouble(player -> player.distanceToSqr(position)))
                .orElse(null);
    }

    private static boolean isCreativeOrSpectator(Entity entity) {
        if (entity instanceof ServerPlayer serverPlayer) {
            GameType gameMode = serverPlayer.gameMode.getGameModeForPlayer();
            return gameMode == GameType.CREATIVE || gameMode == GameType.SPECTATOR;
        }
        if (entity.level().isClientSide() && entity instanceof Player player) {
            var connection = Minecraft.getInstance().getConnection();
            if (connection == null)
                return false;
            var playerInfo = connection.getPlayerInfo(player.getGameProfile().getId());
            if (playerInfo == null)
                return false;
            GameType gameMode = playerInfo.getGameMode();
            return gameMode == GameType.CREATIVE || gameMode == GameType.SPECTATOR;
        }
        return false;
    }

    private static void playCaveSound(LevelAccessor world, Vec3 position) {
        if (world instanceof Level level) {
            var sound = ForgeRegistries.SOUND_EVENTS
                    .getValue(ResourceLocation.tryParse("minecraft:ambient.cave"));
            float pitch = (float) Mth.nextDouble(RandomSource.create(), 0.8, 1);
            if (!level.isClientSide()) {
                level.playSound(null, BlockPos.containing(position), sound, SoundSource.AMBIENT, 2, pitch);
            } else {
                level.playLocalSound(position.x, position.y, position.z, sound, SoundSource.AMBIENT, 2, pitch, false);
            }
        }
    }
}
