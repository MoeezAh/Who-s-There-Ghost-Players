package net.mcreator.whosthere.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

@Mixin(EntityRenderers.class)
public interface EntityRenderersAccessor {
    @Invoker("register")
    static <T extends Entity> void whosThere$register(EntityType<? extends T> type,
            EntityRendererProvider<T> rendererProvider) {
        throw new AssertionError();
    }
}
