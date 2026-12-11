package net.mcreator.whosthere;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.mcreator.whosthere.command.PlayBreakSoundCommand;
import net.mcreator.whosthere.command.PlayerNameListCommand;
import net.mcreator.whosthere.command.SetGhostSpawnCommand;
import net.mcreator.whosthere.command.SetPlayerNameCommand;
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
import net.mcreator.whosthere.procedures.PlayerJoinsProcedure;
import net.mcreator.whosthere.procedures.PlayerLooksProcedure;
import net.mcreator.whosthere.procedures.RandomEventsProcedure;
import net.minecraft.server.MinecraftServer;

public class WhosThereMod implements ModInitializer {
    public static final String MOD_ID = "whos_there";
    public static final Logger LOGGER = LogUtils.getLogger();

    private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();

    @Override
    public void onInitialize() {
        GhostPlayersConfigConfiguration.load();
        WhosThereModSounds.register();
        WhosThereModEntities.register();
        WhosThereModItems.register();
        WhosThereModMobEffects.register();
        WhosThereModTabs.register();
        WhosThereModVariables.register();

        PlayBreakSoundCommand.register();
        PlayerNameListCommand.register();
        SetGhostSpawnCommand.register();
        SetPlayerNameCommand.register();

        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            PlayerJoinsProcedure.execute(handler.getPlayer().level(), handler.getPlayer());
            WhosThereModVariables.syncOnJoin(handler.getPlayer());
        });

        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity instanceof net.minecraft.world.entity.player.Player player)
                WhosThereModVariables.ensurePlayerVariables(player);
        });

        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, aliveAfter) -> {
            if (!aliveAfter)
                WhosThereModVariables.getPlayerVariables(newPlayer).reset();
        });

        ServerTickEvents.END_SERVER_TICK.register(this::tick);
        LOGGER.info("Fabric setup initialized.");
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
