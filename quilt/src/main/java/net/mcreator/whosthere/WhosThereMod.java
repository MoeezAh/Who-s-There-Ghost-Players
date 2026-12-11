package net.mcreator.whosthere;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import org.quiltmc.loader.api.ModContainer;
import org.quiltmc.qsl.base.api.entrypoint.ModInitializer;
import org.quiltmc.qsl.entity.event.api.ServerEntityLoadEvents;
import org.quiltmc.qsl.entity.event.api.ServerPlayerEntityCopyCallback;
import org.quiltmc.qsl.lifecycle.api.event.ServerTickEvents;
import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;
import net.mcreator.whosthere.init.WhosThereModEntities;
import net.mcreator.whosthere.init.WhosThereModItems;
import net.mcreator.whosthere.init.WhosThereModMobEffects;
import net.mcreator.whosthere.init.WhosThereModSounds;
import net.mcreator.whosthere.init.WhosThereModTabs;
import net.mcreator.whosthere.network.WhosThereModVariables;
import net.mcreator.whosthere.procedures.GhostPlayerCheckSpawnProcedure;
import net.mcreator.whosthere.procedures.GhostPlayerSpawnProcedure;
import net.mcreator.whosthere.procedures.PlayDeepslateBreakSoundsProcedure;
import net.mcreator.whosthere.procedures.PlayerLooksProcedure;
import net.mcreator.whosthere.procedures.RandomEventsProcedure;
import net.minecraft.server.MinecraftServer;

public class WhosThereMod implements ModInitializer {
    public static final String MOD_ID = "whos_there";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();

    @Override
    public void onInitialize(ModContainer mod) {
        GhostPlayersConfigConfiguration.load();
        WhosThereModSounds.register();
        WhosThereModEntities.register();
        WhosThereModItems.register();
        WhosThereModMobEffects.register();
        WhosThereModTabs.register();
        WhosThereModVariables.register();

        ServerEntityLoadEvents.AFTER_LOAD.register((entity, world) -> {
            if (entity instanceof net.minecraft.world.entity.player.Player player)
                WhosThereModVariables.ensurePlayerVariables(player);
        });

        ServerPlayerEntityCopyCallback.EVENT.register((copy, original, wasDeath) -> {
            if (wasDeath) {
                WhosThereModVariables.PlayerVariables variables =
                        WhosThereModVariables.getPlayerVariables(copy);
                variables.reset();
                variables.syncPlayerVariables(copy);
            }
        });

        ServerTickEvents.END.register(this::tick);
        LOGGER.info("Quilt setup initialized.");
    }

    private void tick(MinecraftServer server) {
        server.getPlayerList().getPlayers().forEach(player -> {
            GhostPlayerCheckSpawnProcedure.execute(player.level(), player.getX(), player.getY(), player.getZ(), player);
            GhostPlayerSpawnProcedure.execute(player.level(), player.getX(), player.getY(), player.getZ(), player);
            PlayDeepslateBreakSoundsProcedure.execute(player.level(), player.getX(), player.getY(), player.getZ(), player);
            PlayerLooksProcedure.execute(player.level(), player.getX(), player.getY(), player.getZ(), player);
            RandomEventsProcedure.execute(player.level(), player.getX(), player.getY(), player.getZ(), player);
        });

        List<AbstractMap.SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();
        workQueue.forEach(work -> {
            work.setValue(work.getValue() - 1);
            if (work.getValue() == 0)
                actions.add(work);
        });
        actions.forEach(e -> e.getKey().run());
        workQueue.removeAll(actions);
    }

    public static void queueServerWork(int tick, Runnable action) {
        workQueue.add(new AbstractMap.SimpleEntry<>(action, tick));
    }
}
