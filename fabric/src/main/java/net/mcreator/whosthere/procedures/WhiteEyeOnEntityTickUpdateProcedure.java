package net.mcreator.whosthere.procedures;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.sounds.SoundSource;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.BlockPos;
import net.minecraft.commands.arguments.EntityAnchorArgument;

import net.mcreator.whosthere.init.WhosThereModMobEffects;
import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;

import java.util.List;
import java.util.Comparator;

public class WhiteEyeOnEntityTickUpdateProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;
        if (!world.getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(x, y, z), 30, 30, 30), e -> true)
                .isEmpty() == false) {
            if (!world.getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(x, y, z), 60, 60, 60), e -> true)
                    .isEmpty()) {
                if (entity instanceof Mob _entity)
                    _entity.getNavigation().moveTo((((Entity) world
                            .getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(x, y, z), 60, 60, 60), e -> true)
                            .stream().sorted(new Object() {
                                Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                                    return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                                }
                            }.compareDistOf(x, y, z)).findFirst().orElse(null)).getX()),
                            (((Entity) world.getEntitiesOfClass(Player.class,
                                    AABB.ofSize(new Vec3(x, y, z), 60, 60, 60), e -> true).stream()
                                    .sorted(new Object() {
                                        Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                                            return Comparator
                                                    .comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                                        }
                                    }.compareDistOf(x, y, z)).findFirst().orElse(null)).getY()),
                            (((Entity) world.getEntitiesOfClass(Player.class,
                                    AABB.ofSize(new Vec3(x, y, z), 60, 60, 60), e -> true).stream()
                                    .sorted(new Object() {
                                        Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                                            return Comparator
                                                    .comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                                        }
                                    }.compareDistOf(x, y, z)).findFirst().orElse(null)).getZ()),
                            3);
            }
        } else if (!world.getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(x, y, z), 30, 30, 30), e -> true)
                .isEmpty() == true) {
            if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getBoolean("whos_there:aggressive") == false) {
                if (world.getBlockState(BlockPos.containing(x, y - 1, z)).canOcclude()) {
                    entity.setDeltaMovement(new Vec3(0, 0, 0));
                }
            }
            entity.lookAt(EntityAnchorArgument.Anchor.EYES,
                    new Vec3((((Entity) world
                            .getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(x, y, z), 30, 30, 30), e -> true)
                            .stream().sorted(new Object() {
                                Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                                    return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                                }
                            }.compareDistOf(x, y, z)).findFirst().orElse(null)).getX()),
                            (((Entity) world.getEntitiesOfClass(Player.class,
                                    AABB.ofSize(new Vec3(x, y, z), 30, 30, 30), e -> true).stream()
                                    .sorted(new Object() {
                                        Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                                            return Comparator
                                                    .comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                                        }
                                    }.compareDistOf(x, y, z)).findFirst().orElse(null)).getY()),
                            (((Entity) world.getEntitiesOfClass(Player.class,
                                    AABB.ofSize(new Vec3(x, y, z), 30, 30, 30), e -> true).stream()
                                    .sorted(new Object() {
                                        Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                                            return Comparator
                                                    .comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                                        }
                                    }.compareDistOf(x, y, z)).findFirst().orElse(null)).getZ())));
            if (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getBoolean("whos_there:aggressive") == true) {
                if (entity instanceof Mob _entity)
                    _entity.getNavigation().moveTo((((Entity) world
                            .getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(x, y, z), 30, 30, 30), e -> true)
                            .stream().sorted(new Object() {
                                Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                                    return Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                                }
                            }.compareDistOf(x, y, z)).findFirst().orElse(null)).getX()),
                            (((Entity) world.getEntitiesOfClass(Player.class,
                                    AABB.ofSize(new Vec3(x, y, z), 30, 30, 30), e -> true).stream()
                                    .sorted(new Object() {
                                        Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                                            return Comparator
                                                    .comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                                        }
                                    }.compareDistOf(x, y, z)).findFirst().orElse(null)).getY()),
                            (((Entity) world.getEntitiesOfClass(Player.class,
                                    AABB.ofSize(new Vec3(x, y, z), 30, 30, 30), e -> true).stream()
                                    .sorted(new Object() {
                                        Comparator<Entity> compareDistOf(double _x, double _y, double _z) {
                                            return Comparator
                                                    .comparingDouble(_entcnd -> _entcnd.distanceToSqr(_x, _y, _z));
                                        }
                                    }.compareDistOf(x, y, z)).findFirst().orElse(null)).getZ()),
                            3);
            }
        }
        if (!world.getEntitiesOfClass(Player.class, AABB.ofSize(new Vec3(x, y, z), 4, 4, 4), e -> true).isEmpty()
                && Math.random() < (double) GhostPlayersConfigConfiguration.WHITEEYESJUMPSCARE.get()) {
            {
                final Vec3 _center = new Vec3(x, y, z);
                List<Entity> _entfound = world
                        .getEntitiesOfClass(Entity.class, new AABB(_center, _center).inflate(4 / 2d), e -> true)
                        .stream().sorted(Comparator.comparingDouble(_entcnd -> _entcnd.distanceToSqr(_center)))
                        .toList();
                for (Entity entityiterator : _entfound) {
                    if (entityiterator instanceof Player || entityiterator instanceof ServerPlayer) {
                        if (Math.random() < 0.45) {
                            if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
                                _entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 340, 0));
                            if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
                                _entity.addEffect(new MobEffectInstance(WhosThereModMobEffects.JUMPSCARE, 150, 0,
                                        false, false));
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null,
                                            BlockPos.containing(entityiterator.getX(), entityiterator.getY(),
                                                    entityiterator.getZ()),
                                            BuiltInRegistries.SOUND_EVENT
                                                    .get(new ResourceLocation("whos_there", "ghost_scream")),
                                            SoundSource.NEUTRAL, 1, 1);
                                } else {
                                    _level.playLocalSound((entityiterator.getX()), (entityiterator.getY()),
                                            (entityiterator.getZ()),
                                            BuiltInRegistries.SOUND_EVENT
                                                    .get(new ResourceLocation("whos_there", "ghost_scream")),
                                            SoundSource.NEUTRAL, 1, 1,
                                            false);
                                }
                            }
                            if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
                                _entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 210, 0));
                            if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
                                _entity.addEffect(
                                        new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 280, 99, false, false));
                        } else {
                            if (entityiterator instanceof LivingEntity _entity && !_entity.level().isClientSide())
                                _entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 120, 0));
                            entityiterator.hurt(
                                    new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE)
                                            .getHolderOrThrow(DamageTypes.PLAYER_ATTACK)),
                                    (float) ((LivingEntity) entity)
                                            .getAttribute(
                                                    net.minecraft.world.entity.ai.attributes.Attributes.ATTACK_DAMAGE)
                                            .getValue());
                        }
                        if (!entity.level().isClientSide())
                            entity.discard();
                    }
                }
            }
        }
        net.minecraft.nbt.CompoundTag data = net.mcreator.whosthere.network.EntityPersistentData.get(entity);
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
