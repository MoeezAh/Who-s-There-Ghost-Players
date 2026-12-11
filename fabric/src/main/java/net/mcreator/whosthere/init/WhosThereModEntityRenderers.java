
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.mcreator.whosthere.client.renderer.WhiteEyeRenderer;
import net.mcreator.whosthere.client.renderer.GhostPlayerRenderer;
import net.mcreator.whosthere.client.renderer.EmptySteveRenderer;
import net.mcreator.whosthere.client.renderer.EmptyAlexRenderer;

public class WhosThereModEntityRenderers {
    public static void register() {
        EntityRendererRegistry.register(WhosThereModEntities.GHOST_PLAYER, GhostPlayerRenderer::new);
        EntityRendererRegistry.register(WhosThereModEntities.WHITE_EYE, WhiteEyeRenderer::new);
        EntityRendererRegistry.register(WhosThereModEntities.EMPTY_STEVE, EmptySteveRenderer::new);
        EntityRendererRegistry.register(WhosThereModEntities.EMPTY_ALEX, EmptyAlexRenderer::new);
    }
}
