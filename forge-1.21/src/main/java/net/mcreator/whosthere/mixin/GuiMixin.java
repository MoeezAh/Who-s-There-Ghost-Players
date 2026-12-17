package net.mcreator.whosthere.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.mcreator.whosthere.client.screens.EyesOverlayRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class GuiMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void whosThere$renderEyesOverlay(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        EyesOverlayRenderer.render(graphics);
    }
}
