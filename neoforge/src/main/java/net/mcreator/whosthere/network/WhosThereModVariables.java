package net.mcreator.whosthere.network;

import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.NetworkEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.AttachCapabilitiesEvent;
import net.neoforged.neoforge.common.util.LazyOptional;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.common.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.capabilities.ICapabilitySerializable;
import net.neoforged.neoforge.common.capabilities.CapabilityToken;
import net.neoforged.neoforge.common.capabilities.CapabilityManager;
import net.neoforged.neoforge.common.capabilities.Capability;

import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.Direction;
import net.minecraft.client.Minecraft;

import net.mcreator.whosthere.WhosThereMod;

import java.util.function.Supplier;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class WhosThereModVariables {
    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        WhosThereMod.addNetworkMessage(SavedDataSyncMessage.class, SavedDataSyncMessage::buffer,
                SavedDataSyncMessage::new, SavedDataSyncMessage::handler);
        WhosThereMod.addNetworkMessage(PlayerVariablesSyncMessage.class, PlayerVariablesSyncMessage::buffer,
                PlayerVariablesSyncMessage::new, PlayerVariablesSyncMessage::handler);
    }

    @SubscribeEvent
    public static void init(RegisterCapabilitiesEvent event) {
        event.register(PlayerVariables.class);
    }

    @Mod.EventBusSubscriber
    public static class EventBusVariableHandlers {
        @SubscribeEvent
        public static void onPlayerLoggedInSyncPlayerVariables(PlayerEvent.PlayerLoggedInEvent event) {
            if (!event.getEntity().level().isClientSide())
                ((PlayerVariables) event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null)
                        .orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
        }

        @SubscribeEvent
        public static void onPlayerRespawnedSyncPlayerVariables(PlayerEvent.PlayerRespawnEvent event) {
            if (!event.getEntity().level().isClientSide())
                ((PlayerVariables) event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null)
                        .orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
        }

        @SubscribeEvent
        public static void onPlayerChangedDimensionSyncPlayerVariables(PlayerEvent.PlayerChangedDimensionEvent event) {
            if (!event.getEntity().level().isClientSide())
                ((PlayerVariables) event.getEntity().getCapability(PLAYER_VARIABLES_CAPABILITY, null)
                        .orElse(new PlayerVariables())).syncPlayerVariables(event.getEntity());
        }

        @SubscribeEvent
        public static void clonePlayer(PlayerEvent.Clone event) {
            event.getOriginal().revive();
            PlayerVariables original = ((PlayerVariables) event.getOriginal()
                    .getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
            PlayerVariables clone = ((PlayerVariables) event.getEntity()
                    .getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
            if (!event.isWasDeath()) {
                clone.GhostSpawn = original.GhostSpawn;
                clone.SpawnActive = original.SpawnActive;
                clone.randomEvent = original.randomEvent;
                clone.eventPlaying = original.eventPlaying;
                clone.randomEventChoose = original.randomEventChoose;
                clone.eyes = original.eyes;
            }
        }

        @SubscribeEvent
        public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                SavedData mapdata = MapVariables.get(event.getEntity().level());
                SavedData worlddata = WorldVariables.get(event.getEntity().level());
                if (mapdata != null)
                    WhosThereMod.PACKET_HANDLER.send(
                            PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.getEntity()),
                            new SavedDataSyncMessage(0, mapdata));
                if (worlddata != null)
                    WhosThereMod.PACKET_HANDLER.send(
                            PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.getEntity()),
                            new SavedDataSyncMessage(1, worlddata));
            }
        }

        @SubscribeEvent
        public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                SavedData worlddata = WorldVariables.get(event.getEntity().level());
                if (worlddata != null)
                    WhosThereMod.PACKET_HANDLER.send(
                            PacketDistributor.PLAYER.with(() -> (ServerPlayer) event.getEntity()),
                            new SavedDataSyncMessage(1, worlddata));
            }
        }
    }

    public static class WorldVariables extends SavedData {
        public static final String DATA_NAME = "whos_there_worldvars";

        public static WorldVariables load(CompoundTag tag) {
            WorldVariables data = new WorldVariables();
            data.read(tag);
            return data;
        }

        public void read(CompoundTag nbt) {
        }

        @Override
        public CompoundTag save(CompoundTag nbt) {
            return nbt;
        }

        public void syncData(LevelAccessor world) {
            this.setDirty();
            if (world instanceof Level level && !level.isClientSide())
                WhosThereMod.PACKET_HANDLER.send(PacketDistributor.DIMENSION.with(level::dimension),
                        new SavedDataSyncMessage(1, this));
        }

        static WorldVariables clientSide = new WorldVariables();

        public static WorldVariables get(LevelAccessor world) {
            if (world instanceof ServerLevel level) {
                return level.getDataStorage().computeIfAbsent(
                        new SavedData.Factory<>(WorldVariables::new, WorldVariables::load, DataFixTypes.LEVEL),
                        DATA_NAME);
            } else {
                return clientSide;
            }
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

        public void syncData(LevelAccessor world) {
            this.setDirty();
            if (world instanceof Level && !world.isClientSide())
                WhosThereMod.PACKET_HANDLER.send(PacketDistributor.ALL.noArg(), new SavedDataSyncMessage(0, this));
        }

        static MapVariables clientSide = new MapVariables();

        public static MapVariables get(LevelAccessor world) {
            if (world instanceof ServerLevelAccessor serverLevelAcc) {
                return serverLevelAcc.getLevel().getServer().getLevel(Level.OVERWORLD).getDataStorage()
                        .computeIfAbsent(
                                new SavedData.Factory<>(MapVariables::new, MapVariables::load, DataFixTypes.LEVEL),
                                DATA_NAME);
            } else {
                return clientSide;
            }
        }
    }

    public static class SavedDataSyncMessage {
        private final int type;
        private SavedData data;

        public SavedDataSyncMessage(FriendlyByteBuf buffer) {
            this.type = buffer.readInt();
            CompoundTag nbt = buffer.readNbt();
            if (nbt != null) {
                this.data = this.type == 0 ? new MapVariables() : new WorldVariables();
                if (this.data instanceof MapVariables mapVariables)
                    mapVariables.read(nbt);
                else if (this.data instanceof WorldVariables worldVariables)
                    worldVariables.read(nbt);
            }
        }

        public SavedDataSyncMessage(int type, SavedData data) {
            this.type = type;
            this.data = data;
        }

        public static void buffer(SavedDataSyncMessage message, FriendlyByteBuf buffer) {
            buffer.writeInt(message.type);
            if (message.data != null)
                buffer.writeNbt(message.data.save(new CompoundTag()));
        }

        public static void handler(SavedDataSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
            NetworkEvent.Context context = contextSupplier.get();
            context.enqueueWork(() -> {
                if (!context.getDirection().getReceptionSide().isServer() && message.data != null) {
                    if (message.type == 0)
                        MapVariables.clientSide = (MapVariables) message.data;
                    else
                        WorldVariables.clientSide = (WorldVariables) message.data;
                }
            });
            context.setPacketHandled(true);
        }
    }

    public static final Capability<PlayerVariables> PLAYER_VARIABLES_CAPABILITY = CapabilityManager
            .get(new CapabilityToken<PlayerVariables>() {
            });

    @Mod.EventBusSubscriber
    private static class PlayerVariablesProvider implements ICapabilitySerializable<Tag> {
        @SubscribeEvent
        public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
            if (event.getObject() instanceof Player && !(event.getObject() instanceof FakePlayer))
                event.addCapability(new ResourceLocation("whos_there", "player_variables"),
                        new PlayerVariablesProvider());
        }

        private final PlayerVariables playerVariables = new PlayerVariables();
        private final LazyOptional<PlayerVariables> instance = LazyOptional.of(() -> playerVariables);

        @Override
        public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
            return cap == PLAYER_VARIABLES_CAPABILITY ? instance.cast() : LazyOptional.empty();
        }

        @Override
        public Tag serializeNBT() {
            return playerVariables.writeNBT();
        }

        @Override
        public void deserializeNBT(Tag nbt) {
            playerVariables.readNBT(nbt);
        }
    }

    public static class PlayerVariables {
        public double GhostSpawn = 0;
        public boolean SpawnActive = false;
        public boolean randomEvent = false;
        public boolean eventPlaying = false;
        public double randomEventChoose = 0;
        public double eyes = 0;

        public void syncPlayerVariables(Entity entity) {
            if (entity instanceof ServerPlayer serverPlayer)
                WhosThereMod.PACKET_HANDLER.send(PacketDistributor.PLAYER.with(() -> serverPlayer),
                        new PlayerVariablesSyncMessage(this));
        }

        public Tag writeNBT() {
            CompoundTag nbt = new CompoundTag();
            nbt.putDouble("GhostSpawn", GhostSpawn);
            nbt.putBoolean("SpawnActive", SpawnActive);
            nbt.putBoolean("randomEvent", randomEvent);
            nbt.putBoolean("eventPlaying", eventPlaying);
            nbt.putDouble("randomEventChoose", randomEventChoose);
            nbt.putDouble("eyes", eyes);
            return nbt;
        }

        public void readNBT(Tag tag) {
            CompoundTag nbt = (CompoundTag) tag;
            GhostSpawn = nbt.getDouble("GhostSpawn");
            SpawnActive = nbt.getBoolean("SpawnActive");
            randomEvent = nbt.getBoolean("randomEvent");
            eventPlaying = nbt.getBoolean("eventPlaying");
            randomEventChoose = nbt.getDouble("randomEventChoose");
            eyes = nbt.getDouble("eyes");
        }
    }

    public static class PlayerVariablesSyncMessage {
        private final PlayerVariables data;

        public PlayerVariablesSyncMessage(FriendlyByteBuf buffer) {
            this.data = new PlayerVariables();
            this.data.readNBT(buffer.readNbt());
        }

        public PlayerVariablesSyncMessage(PlayerVariables data) {
            this.data = data;
        }

        public static void buffer(PlayerVariablesSyncMessage message, FriendlyByteBuf buffer) {
            buffer.writeNbt((CompoundTag) message.data.writeNBT());
        }

        public static void handler(PlayerVariablesSyncMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
            NetworkEvent.Context context = contextSupplier.get();
            context.enqueueWork(() -> {
                if (!context.getDirection().getReceptionSide().isServer()) {
                    PlayerVariables variables = ((PlayerVariables) Minecraft.getInstance().player
                            .getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables()));
                    variables.GhostSpawn = message.data.GhostSpawn;
                    variables.SpawnActive = message.data.SpawnActive;
                    variables.randomEvent = message.data.randomEvent;
                    variables.eventPlaying = message.data.eventPlaying;
                    variables.randomEventChoose = message.data.randomEventChoose;
                    variables.eyes = message.data.eyes;
                }
            });
            context.setPacketHandled(true);
        }
    }
}
