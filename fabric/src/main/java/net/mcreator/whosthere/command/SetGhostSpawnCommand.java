package net.mcreator.whosthere.command;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.mcreator.whosthere.procedures.SetGhostSpawnProcedureProcedure;

public class SetGhostSpawnCommand {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) ->
                dispatcher.register(Commands.literal("spawnghost").requires(s -> s.hasPermission(4)).executes(arguments -> {
                    SetGhostSpawnProcedureProcedure.execute(arguments.getSource().getEntity());
                    return 0;
                })));
    }
}
