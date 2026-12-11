
package net.mcreator.whosthere.command;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.Entity;
import net.minecraft.commands.Commands;

import net.mcreator.whosthere.procedures.RandomSoundUponSpawningGhostProcedure;

public class PlayBreakSoundCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("playbreaksound").requires(s -> s.hasPermission(4)).executes(arguments -> {
            Level world = arguments.getSource().getLevel();
            double x = arguments.getSource().getPosition().x();
            double y = arguments.getSource().getPosition().y();
            double z = arguments.getSource().getPosition().z();
            Entity entity = arguments.getSource().getEntity();

            RandomSoundUponSpawningGhostProcedure.execute(world, x, y, z, entity);
            return 0;
        }));
    }
}
