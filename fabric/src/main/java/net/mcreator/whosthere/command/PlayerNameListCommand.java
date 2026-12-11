package net.mcreator.whosthere.command;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.mcreator.whosthere.procedures.GetNameListProcedure;

public class PlayerNameListCommand {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) ->
                dispatcher.register(Commands.literal("playernamelist").requires(s -> s.hasPermission(4)).executes(arguments -> {
                    GetNameListProcedure.execute(arguments.getSource().getLevel(),
                            arguments.getSource().getEntity());
                    return 0;
                })));
    }
}
