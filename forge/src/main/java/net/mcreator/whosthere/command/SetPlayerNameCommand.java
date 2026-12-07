
package net.mcreator.whosthere.command;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.common.util.FakePlayerFactory;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.commands.Commands;

import net.mcreator.whosthere.procedures.SetPlayerNameProcedureProcedure;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.arguments.DoubleArgumentType;

@Mod.EventBusSubscriber
public class SetPlayerNameCommand {
    @SubscribeEvent
    public static void registerCommand(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("setplayername").requires(s -> s.hasPermission(4))
                .then(Commands.argument("playerNumber_1to4", DoubleArgumentType.doubleArg(1, 4))
                        .then(Commands.argument("playerName", StringArgumentType.word()).executes(arguments -> {
                            Level world = arguments.getSource().getUnsidedLevel();
                            double x = arguments.getSource().getPosition().x();
                            double y = arguments.getSource().getPosition().y();
                            double z = arguments.getSource().getPosition().z();
                            Entity entity = arguments.getSource().getEntity();
                            if (entity == null && world instanceof ServerLevel _servLevel)
                                entity = FakePlayerFactory.getMinecraft(_servLevel);
                            Direction direction = Direction.DOWN;
                            if (entity != null)
                                direction = entity.getDirection();

                            SetPlayerNameProcedureProcedure.execute(world, arguments, entity);
                            return 0;
                        }))));
    }
}
