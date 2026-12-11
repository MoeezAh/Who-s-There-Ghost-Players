package net.mcreator.whosthere;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import com.mojang.blaze3d.systems.RenderSystem;
import net.mcreator.whosthere.init.WhosThereModEntityRenderers;
import net.mcreator.whosthere.procedures.Eyes0DisplayOverlayIngameProcedure;
import net.mcreator.whosthere.procedures.Eyes1Procedure;
import net.mcreator.whosthere.procedures.Eyes2Procedure;
import net.mcreator.whosthere.procedures.Eyes3Procedure;
import net.mcreator.whosthere.procedures.Eyes4Procedure;

public class WhosThereModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        WhosThereModEntityRenderers.register();
        HudRenderCallback.EVENT.register((guiGraphics, tickDelta) -> {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.player == null)
                return;
            int width = minecraft.getWindow().getGuiScaledWidth();
            int height = minecraft.getWindow().getGuiScaledHeight();
            ResourceLocation texture = null;
            if (Eyes0DisplayOverlayIngameProcedure.execute(minecraft.player))
                texture = new ResourceLocation("whos_there", "textures/screens/eyes0.png");
            else if (Eyes1Procedure.execute(minecraft.player))
                texture = new ResourceLocation("whos_there", "textures/screens/eyes1.png");
            else if (Eyes2Procedure.execute(minecraft.player))
                texture = new ResourceLocation("whos_there", "textures/screens/eyes2.png");
            else if (Eyes3Procedure.execute(minecraft.player))
                texture = new ResourceLocation("whos_there", "textures/screens/eyes3.png");
            else if (Eyes4Procedure.execute(minecraft.player))
                texture = new ResourceLocation("whos_there", "textures/screens/eyes4.png");
            if (texture != null) {
                RenderSystem.disableDepthTest();
                RenderSystem.depthMask(false);
                RenderSystem.enableBlend();
                RenderSystem.setShader(GameRenderer::getPositionTexShader);
                guiGraphics.blit(texture, 0, 0, 0, 0, width, height, width, height);
                RenderSystem.depthMask(true);
                RenderSystem.enableDepthTest();
                RenderSystem.disableBlend();
            }
        });
        WhosThereMod.LOGGER.info("Client setup initialized for {}",
                Minecraft.getInstance().getUser().getName());
    }
}
