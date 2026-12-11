package net.mcreator.whosthere.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandSourceStack;
import net.mcreator.whosthere.procedures.SetGhostSpawnProcedureProcedure;

public class SetGhostSpawnCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("spawnghost").requires(s -> s.hasPermission(4)).executes(arguments -> {
            SetGhostSpawnProcedureProcedure.execute(arguments.getSource().getEntity());
            return 0;
        }));
    }
}
