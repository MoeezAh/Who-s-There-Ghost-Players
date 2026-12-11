package net.mcreator.whosthere.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandSourceStack;
import net.mcreator.whosthere.procedures.GetNameListProcedure;

public class PlayerNameListCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("playernamelist").requires(s -> s.hasPermission(4)).executes(arguments -> {
            GetNameListProcedure.execute(arguments.getSource().getLevel(),
                    arguments.getSource().getEntity());
            return 0;
        }));
    }
}
