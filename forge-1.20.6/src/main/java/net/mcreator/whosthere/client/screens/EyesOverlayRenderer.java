package net.mcreator.whosthere.client.screens;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;

public final class EyesOverlayRenderer {
    private EyesOverlayRenderer() {
    }

    public static void render(GuiGraphics graphics) {
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }

        int width = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        int height = Minecraft.getInstance().getWindow().getGuiScaledHeight();
        Eyes0Overlay.render(graphics, player, width, height);
        Eyes1ScreenOverlay.render(graphics, player, width, height);
        Eyes2ScreenOverlay.render(graphics, player, width, height);
        Eyes3ScreenOverlay.render(graphics, player, width, height);
        Eyes4ScreenOverlay.render(graphics, player, width, height);
    }
}
