
package net.mcreator.whosthere.client.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import net.mcreator.whosthere.procedures.Eyes0DisplayOverlayIngameProcedure;

public final class Eyes0Overlay {
    public static void render(GuiGraphics graphics, Player player, int width, int height) {
        if (Eyes0DisplayOverlayIngameProcedure.execute(player)) {
            graphics.blit(ResourceLocation.tryParse("whos_there:textures/screens/eyes0.png"), 0, 0, 0, 0, width,
                    height, width, height);
        }
    }
}
