package net.mcreator.whosthere.network;

import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistryV3;
import dev.onyxstudios.cca.api.v3.component.CopyableComponent;
import dev.onyxstudios.cca.api.v3.component.sync.AutoSyncedComponent;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentInitializer;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.saveddata.SavedData;

public class WhosThereModVariables implements EntityComponentInitializer {
    public static final ComponentKey<PlayerVariables> PLAYER_VARIABLES_CAPABILITY =
            ComponentRegistryV3.INSTANCE.getOrCreate(
                    new ResourceLocation("whos_there", "player_variables"),
                    PlayerVariables.class);

    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerFor(Player.class, PLAYER_VARIABLES_CAPABILITY, PlayerVariables::new);
    }

    public static void register() {}

    public static PlayerVariables getPlayerVariables(Entity entity) {
        return entity instanceof Player player
                ? PLAYER_VARIABLES_CAPABILITY.get(player)
                : new PlayerVariables();
    }

    public static void ensurePlayerVariables(Player player) {
        PLAYER_VARIABLES_CAPABILITY.get(player);
    }

    public static void syncOnJoin(ServerPlayer player) {
        PLAYER_VARIABLES_CAPABILITY.sync(player);
    }

    public static class WorldVariables extends SavedData {
        public static final String DATA_NAME = "whos_there_worldvars";

        public static WorldVariables load(CompoundTag tag) {
            return new WorldVariables();
        }

        @Override
        public CompoundTag save(CompoundTag nbt) {
            return nbt;
        }

        public void syncData(net.minecraft.world.level.LevelAccessor world) {
            setDirty();
        }

        private static WorldVariables clientSide = new WorldVariables();

        public static WorldVariables get(net.minecraft.world.level.LevelAccessor world) {
            if (world instanceof net.minecraft.server.level.ServerLevel level)
                return level.getDataStorage().computeIfAbsent(
                        new SavedData.Factory<>(WorldVariables::new, WorldVariables::load, DataFixTypes.LEVEL),
                        DATA_NAME);
            return clientSide;
        }
    }

    public static class MapVariables extends SavedData {
        public static final String DATA_NAME = "whos_there_mapvars";
        public String playerName1 = "EMPTY";
        public String playerName2 = "EMPTY";
        public String playerName3 = "EMPTY";
        public String playerName4 = "EMPTY";
        public double NameCount = 0;
        public double PlayerJoinCount = 0;

        public static MapVariables load(CompoundTag tag) {
            MapVariables data = new MapVariables();
            data.read(tag);
            return data;
        }

        public void read(CompoundTag nbt) {
            playerName1 = nbt.getString("playerName1");
            playerName2 = nbt.getString("playerName2");
            playerName3 = nbt.getString("playerName3");
            playerName4 = nbt.getString("playerName4");
            NameCount = nbt.getDouble("NameCount");
            PlayerJoinCount = nbt.getDouble("PlayerJoinCount");
        }

        @Override
        public CompoundTag save(CompoundTag nbt) {
            nbt.putString("playerName1", playerName1);
            nbt.putString("playerName2", playerName2);
            nbt.putString("playerName3", playerName3);
            nbt.putString("playerName4", playerName4);
            nbt.putDouble("NameCount", NameCount);
            nbt.putDouble("PlayerJoinCount", PlayerJoinCount);
            return nbt;
        }

        public void syncData(net.minecraft.world.level.LevelAccessor world) {
            setDirty();
        }

        private static MapVariables clientSide = new MapVariables();

        public static MapVariables get(net.minecraft.world.level.LevelAccessor world) {
            if (world instanceof ServerLevelAccessor serverLevelAcc)
                return serverLevelAcc.getLevel().getServer().getLevel(Level.OVERWORLD).getDataStorage()
                        .computeIfAbsent(
                                new SavedData.Factory<>(MapVariables::new, MapVariables::load, DataFixTypes.LEVEL),
                                DATA_NAME);
            return clientSide;
        }
    }

    public static class PlayerVariables implements AutoSyncedComponent, CopyableComponent<PlayerVariables> {
        public double GhostSpawn = 0;
        public boolean SpawnActive = false;
        public boolean randomEvent = false;
        public boolean eventPlaying = false;
        public double randomEventChoose = 0;
        public double eyes = 0;

        private Player player;

        public PlayerVariables() {}

        public PlayerVariables(Player player) {
            this.player = player;
        }

        public void syncPlayerVariables(Entity entity) {
            if (entity instanceof ServerPlayer player)
                PLAYER_VARIABLES_CAPABILITY.sync(player);
        }

        public void reset() {
            GhostSpawn = 0;
            SpawnActive = false;
            randomEvent = false;
            eventPlaying = false;
            randomEventChoose = 0;
            eyes = 0;
        }

        @Override
        public void readFromNbt(CompoundTag nbt) {
            GhostSpawn = nbt.getDouble("GhostSpawn");
            SpawnActive = nbt.getBoolean("SpawnActive");
            randomEvent = nbt.getBoolean("randomEvent");
            eventPlaying = nbt.getBoolean("eventPlaying");
            randomEventChoose = nbt.getDouble("randomEventChoose");
            eyes = nbt.getDouble("eyes");
        }

        @Override
        public void writeToNbt(CompoundTag nbt) {
            nbt.putDouble("GhostSpawn", GhostSpawn);
            nbt.putBoolean("SpawnActive", SpawnActive);
            nbt.putBoolean("randomEvent", randomEvent);
            nbt.putBoolean("eventPlaying", eventPlaying);
            nbt.putDouble("randomEventChoose", randomEventChoose);
            nbt.putDouble("eyes", eyes);
        }

        @Override
        public void copyFrom(PlayerVariables other) {
            GhostSpawn = other.GhostSpawn;
            SpawnActive = other.SpawnActive;
            randomEvent = other.randomEvent;
            eventPlaying = other.eventPlaying;
            randomEventChoose = other.randomEventChoose;
            eyes = other.eyes;
        }

        @Override
        public boolean shouldSyncWith(ServerPlayer player) {
            return true;
        }
    }
}
