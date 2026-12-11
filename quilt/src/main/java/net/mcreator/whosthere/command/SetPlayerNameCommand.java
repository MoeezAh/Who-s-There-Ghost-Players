package net.mcreator.whosthere.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.mcreator.whosthere.procedures.SetPlayerNameProcedureProcedure;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;

public class SetPlayerNameCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("setplayername").requires(s -> s.hasPermission(4))
                .then(Commands.argument("playerNumber_1to4", DoubleArgumentType.doubleArg(1, 4))
                        .then(Commands.argument("playerName", StringArgumentType.word()).executes(arguments -> {
                            Level world = arguments.getSource().getLevel();
                            Entity entity = arguments.getSource().getEntity();
                            SetPlayerNameProcedureProcedure.execute(world, arguments, entity);
                            return 0;
                        }))));
    }
}
