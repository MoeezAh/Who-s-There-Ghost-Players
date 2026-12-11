package net.mcreator.whosthere.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.mcreator.whosthere.WhosThereModClient;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void whosThere$renderEyesOverlay(GuiGraphics guiGraphics, float partialTick, CallbackInfo ci) {
        WhosThereModClient.renderEyesOverlay(guiGraphics);
    }
}
