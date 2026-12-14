package net.mcreator.whosthere.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.network.Connection;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.PlayerList;
import net.mcreator.whosthere.network.WhosThereModVariables;
import net.mcreator.whosthere.procedures.PlayerJoinsProcedure;

@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    @Inject(method = "placeNewPlayer", at = @At("TAIL"))
    private void whosThere$onPlayerJoin(Connection connection, ServerPlayer player,
            CommonListenerCookie clientData, CallbackInfo ci) {
        PlayerJoinsProcedure.execute(player.level(), player);
        WhosThereModVariables.syncOnJoin(player);
    }
}
