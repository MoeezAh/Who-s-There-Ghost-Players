package net.mcreator.whosthere.procedures;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Mth;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import net.mcreator.whosthere.network.WhosThereModVariables;
import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;
import net.mcreator.whosthere.WhosThereMod;

public class RandomEventsProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;
        if (GhostPlayersConfigConfiguration.RANDOMSOUNDEVENT.get() == true) {
            if (y < 50 && !world.canSeeSkyFromBelowWater(BlockPos.containing(x, y, z))) {
                if (WhosThereModVariables.getPlayerVariables(entity).randomEvent == false) {
                    if (Math.random() < (double) GhostPlayersConfigConfiguration.RANDOMSOUNDEVENTCHANCE.get()) {
                        {
                            boolean _setval = true;
                            WhosThereModVariables.getPlayerVariables(entity).randomEvent = _setval;
                            WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
                        }
                    }
                }
            }
            if (WhosThereModVariables.getPlayerVariables(entity).randomEvent == true) {
                {
                    double _setval = Mth.nextInt(RandomSource.create(), 1, 2);
                    WhosThereModVariables.getPlayerVariables(entity).randomEventChoose = _setval;
                    WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
                }
                if (WhosThereModVariables.getPlayerVariables(entity).randomEventChoose == 1) {
                    if (WhosThereModVariables.getPlayerVariables(entity).eventPlaying == false) {
                        {
                            boolean _setval = true;
                            WhosThereModVariables.getPlayerVariables(entity).eventPlaying = _setval;
                            WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
                        }
                        net.mcreator.whosthere.network.EntityPersistentData.get(entity).putDouble("whos_there:stonebreak",
                                (Mth.nextInt(RandomSource.create(), -15, 15)));
                        if (world instanceof Level _level) {
                            if (!_level.isClientSide()) {
                                _level.playSound(null,
                                        BlockPos.containing(
                                                net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak"),
                                                net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak"),
                                                net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                        SoundEvents.STONE_HIT,
                                        SoundSource.BLOCKS, (float) 1.4, 1);
                            } else {
                                _level.playLocalSound((net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                        (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                        (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                        SoundEvents.STONE_HIT,
                                        SoundSource.BLOCKS, (float) 1.4, 1, false);
                            }
                        }
                        WhosThereMod.queueServerWork(15, () -> {
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null,
                                            BlockPos.containing(
                                                    net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak"),
                                                    net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak"),
                                                    net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            SoundEvents.STONE_HIT,
                                            SoundSource.BLOCKS, (float) 1.4, 1);
                                } else {
                                    _level.playLocalSound(
                                            (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            SoundEvents.STONE_HIT,
                                            SoundSource.BLOCKS, (float) 1.4, 1, false);
                                }
                            }
                        });
                        WhosThereMod.queueServerWork(30, () -> {
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null,
                                            BlockPos.containing(
                                                    net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak"),
                                                    net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak"),
                                                    net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            SoundEvents.STONE_HIT,
                                            SoundSource.BLOCKS, (float) 1.4, 1);
                                } else {
                                    _level.playLocalSound(
                                            (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            SoundEvents.STONE_HIT,
                                            SoundSource.BLOCKS, (float) 1.4, 1, false);
                                }
                            }
                        });
                        WhosThereMod.queueServerWork(45, () -> {
                            if (world instanceof Level _level) {
                                if (!_level.isClientSide()) {
                                    _level.playSound(null,
                                            BlockPos.containing(
                                                    net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak"),
                                                    net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak"),
                                                    net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            SoundEvents.STONE_BREAK,
                                            SoundSource.BLOCKS, (float) 1.4, 1);
                                } else {
                                    _level.playLocalSound(
                                            (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            (net.mcreator.whosthere.network.EntityPersistentData.get(entity).getDouble("whos_there:stonebreak")),
                                            SoundEvents.STONE_BREAK,
                                            SoundSource.BLOCKS, (float) 1.4, 1, false);
                                }
                            }
                            {
                                boolean _setval = false;
                                WhosThereModVariables.getPlayerVariables(entity).randomEvent = _setval;
                                WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
                            }
                            {
                                boolean _setval = false;
                                WhosThereModVariables.getPlayerVariables(entity).eventPlaying = _setval;
                                WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
                            }
                        });
                    }
                }
                if (WhosThereModVariables.getPlayerVariables(entity).randomEventChoose == 2) {
                    if (world instanceof Level _level) {
                        if (!_level.isClientSide()) {
                            _level.playSound(null,
                                    BlockPos.containing(entity.getX() + Mth.nextInt(RandomSource.create(), -15, 15),
                                            entity.getY() + Mth.nextInt(RandomSource.create(), -2, 2),
                                            entity.getZ() + Mth.nextInt(RandomSource.create(), -15, 15)),
                                    BuiltInRegistries.SOUND_EVENT.get(
                                            new ResourceLocation("whos_there", "cave_ambience")),
                                    SoundSource.BLOCKS, (float) 1.4,
                                    (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2));
                        } else {
                            _level.playLocalSound((entity.getX() + Mth.nextInt(RandomSource.create(), -15, 15)),
                                    (entity.getY() + Mth.nextInt(RandomSource.create(), -2, 2)),
                                    (entity.getZ() + Mth.nextInt(RandomSource.create(), -15, 15)),
                                    BuiltInRegistries.SOUND_EVENT.get(
                                            new ResourceLocation("whos_there", "cave_ambience")),
                                    SoundSource.BLOCKS, (float) 1.4,
                                    (float) Mth.nextDouble(RandomSource.create(), 0.8, 1.2), false);
                        }
                    }
                    {
                        boolean _setval = false;
                        WhosThereModVariables.getPlayerVariables(entity).randomEvent = _setval;
                        WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
                    }
                    {
                        boolean _setval = false;
                        WhosThereModVariables.getPlayerVariables(entity).eventPlaying = _setval;
                        WhosThereModVariables.getPlayerVariables(entity).syncPlayerVariables(entity);
                    }
                }
            }
        }
    }
}
