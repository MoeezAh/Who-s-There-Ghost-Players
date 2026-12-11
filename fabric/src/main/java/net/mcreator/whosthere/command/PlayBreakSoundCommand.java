
package net.mcreator.whosthere.command;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.Direction;
import net.minecraft.commands.Commands;

import net.mcreator.whosthere.procedures.RandomSoundUponSpawningGhostProcedure;

public class PlayBreakSoundCommand {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registry, environment) ->
            dispatcher.register(Commands.literal("playbreaksound").requires(s -> s.hasPermission(4)).executes(arguments -> {
                        Level world = arguments.getSource().getLevel();
                        double x = arguments.getSource().getPosition().x();
                        double y = arguments.getSource().getPosition().y();
                        double z = arguments.getSource().getPosition().z();
                        Entity entity = arguments.getSource().getEntity();
                        Direction direction = Direction.DOWN;
                        if (entity != null)
                            direction = entity.getDirection();

                        RandomSoundUponSpawningGhostProcedure.execute(world, x, y, z, entity);
                        return 0;
                    })));
    }
}
