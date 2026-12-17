
package net.mcreator.whosthere.client.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import net.mcreator.whosthere.procedures.Eyes2Procedure;

public final class Eyes2ScreenOverlay {
    public static void render(GuiGraphics graphics, Player player, int width, int height) {
        if (Eyes2Procedure.execute(player)) {
            graphics.blit(ResourceLocation.tryParse("whos_there:textures/screens/eyes2.png"), 0, 0, 0, 0, width,
                    height, width, height);
        }
    }
}
