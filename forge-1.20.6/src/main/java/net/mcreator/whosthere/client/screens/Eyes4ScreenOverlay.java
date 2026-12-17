
package net.mcreator.whosthere.client.screens;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

import net.mcreator.whosthere.procedures.Eyes4Procedure;

public final class Eyes4ScreenOverlay {
    public static void render(GuiGraphics graphics, Player player, int width, int height) {
        if (Eyes4Procedure.execute(player)) {
            graphics.blit(ResourceLocation.tryParse("whos_there:textures/screens/eyes4.png"), 0, 0, 0, 0, width,
                    height, width, height);
        }
    }
}
