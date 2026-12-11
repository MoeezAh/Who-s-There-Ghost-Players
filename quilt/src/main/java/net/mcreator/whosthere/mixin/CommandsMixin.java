package net.mcreator.whosthere.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.mcreator.whosthere.command.PlayBreakSoundCommand;
import net.mcreator.whosthere.command.PlayerNameListCommand;
import net.mcreator.whosthere.command.SetGhostSpawnCommand;
import net.mcreator.whosthere.command.SetPlayerNameCommand;

@Mixin(Commands.class)
public abstract class CommandsMixin {
    @Shadow
    @Final
    private CommandDispatcher<CommandSourceStack> dispatcher;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void whosThere$registerCommands(Commands.CommandSelection environment,
            CommandBuildContext context, CallbackInfo ci) {
        PlayBreakSoundCommand.register(dispatcher);
        PlayerNameListCommand.register(dispatcher);
        SetGhostSpawnCommand.register(dispatcher);
        SetPlayerNameCommand.register(dispatcher);
    }
}
