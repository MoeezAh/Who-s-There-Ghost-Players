/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import net.mcreator.whosthere.entity.EmptyAlexEntity;
import net.mcreator.whosthere.entity.EmptySteveEntity;
import net.mcreator.whosthere.entity.GhostPlayerEntity;
import net.mcreator.whosthere.entity.WhiteEyeEntity;

public class WhosThereModEntities {
    public static EntityType<GhostPlayerEntity> GHOST_PLAYER;
    public static EntityType<WhiteEyeEntity> WHITE_EYE;
    public static EntityType<EmptySteveEntity> EMPTY_STEVE;
    public static EntityType<EmptyAlexEntity> EMPTY_ALEX;

    public static void register() {
        GHOST_PLAYER = register("ghost_player",
                EntityType.Builder.<GhostPlayerEntity>of(GhostPlayerEntity::new, MobCategory.MONSTER)
                        .fireImmune().sized(0.6f, 1.8f));
        WHITE_EYE = register("white_eye",
                EntityType.Builder.<WhiteEyeEntity>of(WhiteEyeEntity::new, MobCategory.MONSTER)
                        .fireImmune().sized(0.6f, 1.8f));
        EMPTY_STEVE = register("empty_steve",
                EntityType.Builder.<EmptySteveEntity>of(EmptySteveEntity::new, MobCategory.AMBIENT)
                        .fireImmune().sized(0.6f, 1.8f));
        EMPTY_ALEX = register("empty_alex",
                EntityType.Builder.<EmptyAlexEntity>of(EmptyAlexEntity::new, MobCategory.AMBIENT)
                        .fireImmune().sized(0.6f, 1.8f));

        FabricDefaultAttributeRegistry.register(GHOST_PLAYER, GhostPlayerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(WHITE_EYE, WhiteEyeEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(EMPTY_STEVE, EmptySteveEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(EMPTY_ALEX, EmptyAlexEntity.createAttributes());
        GhostPlayerEntity.init();
        WhiteEyeEntity.init();
        EmptySteveEntity.init();
        EmptyAlexEntity.init();
    }

    private static <T extends net.minecraft.world.entity.Entity> EntityType<T> register(String name,
            EntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE,
                new ResourceLocation("whos_there", name), builder.build(name));
    }
}
