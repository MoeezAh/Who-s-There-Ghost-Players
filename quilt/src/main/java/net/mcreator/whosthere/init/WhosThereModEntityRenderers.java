
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.mcreator.whosthere.client.renderer.WhiteEyeRenderer;
import net.mcreator.whosthere.client.renderer.GhostPlayerRenderer;
import net.mcreator.whosthere.client.renderer.EmptySteveRenderer;
import net.mcreator.whosthere.client.renderer.EmptyAlexRenderer;
import net.mcreator.whosthere.mixin.EntityRenderersAccessor;

public class WhosThereModEntityRenderers {
    public static void register() {
        register(WhosThereModEntities.GHOST_PLAYER, GhostPlayerRenderer::new);
        register(WhosThereModEntities.WHITE_EYE, WhiteEyeRenderer::new);
        register(WhosThereModEntities.EMPTY_STEVE, EmptySteveRenderer::new);
        register(WhosThereModEntities.EMPTY_ALEX, EmptyAlexRenderer::new);
    }

    private static <T extends Entity> void register(EntityType<? extends T> type,
            EntityRendererProvider<T> rendererProvider) {
        EntityRenderersAccessor.whosThere$register(type, rendererProvider);
    }
}
