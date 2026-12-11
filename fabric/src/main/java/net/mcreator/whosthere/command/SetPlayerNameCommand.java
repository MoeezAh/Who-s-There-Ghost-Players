package net.mcreator.whosthere.command;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.mcreator.whosthere.procedures.SetPlayerNameProcedureProcedure;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;

public class SetPlayerNameCommand {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) ->
                dispatcher.register(Commands.literal("setplayername").requires(s -> s.hasPermission(4))
                        .then(Commands.argument("playerNumber_1to4", DoubleArgumentType.doubleArg(1, 4))
                                .then(Commands.argument("playerName", StringArgumentType.word()).executes(arguments -> {
                                    Level world = arguments.getSource().getLevel();
                                    Entity entity = arguments.getSource().getEntity();
                                    SetPlayerNameProcedureProcedure.execute(world, arguments, entity);
                                    return 0;
                                })))));
    }
}
