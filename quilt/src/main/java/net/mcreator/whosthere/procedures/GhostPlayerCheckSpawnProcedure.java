package net.mcreator.whosthere.procedures;

import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.BlockPos;

import net.mcreator.whosthere.network.WhosThereModVariables;
import net.mcreator.whosthere.init.WhosThereModEntities;
import net.mcreator.whosthere.entity.WhiteEyeEntity;
import net.mcreator.whosthere.entity.GhostPlayerEntity;
import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;

public class GhostPlayerCheckSpawnProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;
        boolean Check = false;
        boolean Restart = false;
        double CheckingX = 0;
        double CheckingZ = 0;
        double tries = 0;
        double CheckingY = 0;
        if (WhosThereModVariables.getPlayerVariables(entity).SpawnActive == true) {
            {
                boolean _setval = false;
                WhosThereModVariables.getPlayerVariables(entity).SpawnActive = _setval;
                WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
            }
            tries = 100;
            Check = false;
        }
        while (!(tries <= 0) || !Check) {
            if (tries <= 0) {
                break;
            } else {
                tries = tries - 1;
            }
            Restart = false;
            CheckingX = x + Mth.nextInt(RandomSource.create(), -40, 40);
            CheckingY = y + Mth.nextInt(RandomSource.create(), -40, 40);
            CheckingZ = z + Mth.nextInt(RandomSource.create(), -40, 40);
            if (CheckingY <= -64) {
                CheckingY = -63;
            } else if (CheckingY >= 50) {
                CheckingY = 49;
            }
            while (!((world.getBlockState(BlockPos.containing(CheckingX, CheckingY, CheckingZ)))
                    .getBlock() == Blocks.AIR
                    || (world.getBlockState(BlockPos.containing(CheckingX, CheckingY + 1, CheckingZ)))
                            .getBlock() == Blocks.AIR
                    || (world.getBlockState(BlockPos.containing(CheckingX, CheckingY, CheckingZ)))
                            .getBlock() == Blocks.CAVE_AIR
                    || (world.getBlockState(BlockPos.containing(CheckingX, CheckingY + 1, CheckingZ)))
                            .getBlock() == Blocks.CAVE_AIR)) {
                if (CheckingY == 318 || CheckingY == y + 33) {
                    Restart = true;
                    break;
                } else {
                    CheckingY = CheckingY + 1;
                }
            }
            if (Restart) {
                continue;
            }
            if (Math.random() < (double) GhostPlayersConfigConfiguration.WHITEEYESCHANCE.get()) {
                if (GhostPlayersConfigConfiguration.SPAWNWHITEEYES.get() == true) {
                    if (!world
                            .getEntitiesOfClass(WhiteEyeEntity.class,
                                    AABB.ofSize(new Vec3(x, y, z),
                                            ((double) GhostPlayersConfigConfiguration.WHITEEYESSIZE.get()),
                                            ((double) GhostPlayersConfigConfiguration.WHITEEYESSIZE.get()),
                                            ((double) GhostPlayersConfigConfiguration.WHITEEYESSIZE.get())),
                                    e -> true)
                            .isEmpty() == false) {
                        if (world instanceof ServerLevel _level) {
                            Entity entityToSpawn = WhosThereModEntities.WHITE_EYE.spawn(_level,
                                    BlockPos.containing(CheckingX, CheckingY, CheckingZ), MobSpawnType.MOB_SUMMONED);
                            if (entityToSpawn != null) {
                                entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
                            }
                        }
                    }
                } else {
                    if (!world.getEntitiesOfClass(GhostPlayerEntity.class,
                            AABB.ofSize(new Vec3(x, y, z),
                                    ((double) GhostPlayersConfigConfiguration.GHOSTPLAYERSIZE.get()),
                                    ((double) GhostPlayersConfigConfiguration.GHOSTPLAYERSIZE.get()),
                                    ((double) GhostPlayersConfigConfiguration.GHOSTPLAYERSIZE.get())),
                            e -> true).isEmpty() == false) {
                        if (world instanceof ServerLevel _level) {
                            Entity entityToSpawn = WhosThereModEntities.GHOST_PLAYER.spawn(_level,
                                    BlockPos.containing(CheckingX, CheckingY, CheckingZ), MobSpawnType.MOB_SUMMONED);
                            if (entityToSpawn != null) {
                                entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
                            }
                        }
                        if (GhostPlayersConfigConfiguration.BLOCKBREAKINGSOUND.get() == true) {
                            RandomSoundUponSpawningGhostProcedure.execute(world, x, y, z, entity);
                        }
                    }
                }
            } else {
                if (!world.getEntitiesOfClass(GhostPlayerEntity.class,
                        AABB.ofSize(new Vec3(x, y, z), ((double) GhostPlayersConfigConfiguration.GHOSTPLAYERSIZE.get()),
                                ((double) GhostPlayersConfigConfiguration.GHOSTPLAYERSIZE.get()),
                                ((double) GhostPlayersConfigConfiguration.GHOSTPLAYERSIZE.get())),
                        e -> true).isEmpty() == false) {
                    if (world instanceof ServerLevel _level) {
                        Entity entityToSpawn = WhosThereModEntities.GHOST_PLAYER.spawn(_level,
                                BlockPos.containing(CheckingX, CheckingY, CheckingZ), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setYRot(world.getRandom().nextFloat() * 360F);
                        }
                    }
                    if (GhostPlayersConfigConfiguration.BLOCKBREAKINGSOUND.get() == true) {
                        RandomSoundUponSpawningGhostProcedure.execute(world, x, y, z, entity);
                    }
                }
            }
        }
    }
}
