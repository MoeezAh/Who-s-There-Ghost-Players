package net.mcreator.whosthere.network;

import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.event.network.CustomPayloadEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.Capability;

import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ChunkHolder.PlayerProvider;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.nbt.Tag;
import net.minecraft.nbt.ByteTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.DoubleTag;
import net.minecraft.core.Direction;
import net.minecraft.client.Minecraft;

import javax.annotation.Nonnull;

import net.mcreator.whosthere.WhosThereMod;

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
                    WhosThereMod.PACKET_HANDLER.send(new SavedDataSyncMessage(0, mapdata),
                            PacketDistributor.PLAYER.with((ServerPlayer) event.getEntity()));
                if (worlddata != null)
                    WhosThereMod.PACKET_HANDLER.send(new SavedDataSyncMessage(1, worlddata),
                            PacketDistributor.PLAYER.with((ServerPlayer) event.getEntity()));
            }
        }

        @SubscribeEvent
        public static void onPlayerChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
            if (!event.getEntity().level().isClientSide()) {
                SavedData worlddata = WorldVariables.get(event.getEntity().level());
                if (worlddata != null)
                    WhosThereMod.PACKET_HANDLER.send(new SavedDataSyncMessage(1, worlddata),
                            PacketDistributor.PLAYER.with((ServerPlayer) event.getEntity()));
            }
        }
    }

    public static class WorldVariables extends SavedData {
        public static final String DATA_NAME = "whos_there_worldvars";

        public static WorldVariables load(CompoundTag tag, HolderLookup.Provider registries) {
            WorldVariables data = new WorldVariables();
            data.read(tag);
            return data;
        }

        public void read(CompoundTag nbt) {
        }

        @Override
        public CompoundTag save(@Nonnull CompoundTag nbt, HolderLookup.Provider registries) {
            return nbt;
        }

        public void syncData(LevelAccessor world) {
            this.setDirty();
            if (world instanceof Level level && !level.isClientSide())
                WhosThereMod.PACKET_HANDLER.send(new SavedDataSyncMessage(1, this),
                        PacketDistributor.DIMENSION.with(level.dimension()));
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

        public static MapVariables load(CompoundTag tag, HolderLookup.Provider registries) {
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
        public CompoundTag save(CompoundTag nbt, HolderLookup.Provider registries) {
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
                WhosThereMod.PACKET_HANDLER.send(new SavedDataSyncMessage(0, this),
                        PacketDistributor.ALL.noArg());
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

        public SavedDataSyncMessage(RegistryFriendlyByteBuf buffer) {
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

        public static void buffer(SavedDataSyncMessage message, RegistryFriendlyByteBuf buffer) {
            buffer.writeInt(message.type);
            if (message.data != null)
                buffer.writeNbt(message.data.save(new CompoundTag(), RegistryAccess.EMPTY));
        }

        public static void handler(SavedDataSyncMessage message, CustomPayloadEvent.Context context) {
            if (context.isClientSide() && message.data != null) {
                if (message.type == 0)
                    MapVariables.clientSide = (MapVariables) message.data;
                else
                    WorldVariables.clientSide = (WorldVariables) message.data;
            }
        }
    }

    public static final Capability<PlayerVariables> PLAYER_VARIABLES_CAPABILITY = CapabilityManager
            .get(new CapabilityToken<PlayerVariables>() {
            });

    @Mod.EventBusSubscriber
    private static class PlayerVariablesProvider implements ICapabilitySerializable<Tag> {
        @SubscribeEvent
        public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
            if (event.getObject() instanceof Player) {
                PlayerVariablesProvider provider = new PlayerVariablesProvider();
                event.addCapability(ResourceLocation.tryParse("whos_there:player_variables"), provider);
                event.addListener(provider.instance::invalidate);
            }
        }

        private final PlayerVariables playerVariables = new PlayerVariables();
        private final LazyOptional<PlayerVariables> instance = LazyOptional.of(() -> playerVariables);

        @Override
        public <T> LazyOptional<T> getCapability(Capability<T> cap, Direction side) {
            return cap == PLAYER_VARIABLES_CAPABILITY ? instance.cast() : LazyOptional.empty();
        }

        @Override
        public Tag serializeNBT(HolderLookup.Provider registries) {
            return playerVariables.writeNBT();
        }

        @Override
        public void deserializeNBT(HolderLookup.Provider registries, Tag nbt) {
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
                WhosThereMod.PACKET_HANDLER.send(new PlayerVariablesSyncMessage(this),
                        PacketDistributor.PLAYER.with(serverPlayer));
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

        public PlayerVariablesSyncMessage(RegistryFriendlyByteBuf buffer) {
            this.data = new PlayerVariables();
            this.data.readNBT(buffer.readNbt());
        }

        public PlayerVariablesSyncMessage(PlayerVariables data) {
            this.data = data;
        }

        public static void buffer(PlayerVariablesSyncMessage message, RegistryFriendlyByteBuf buffer) {
            buffer.writeNbt((CompoundTag) message.data.writeNBT());
        }

        public static void handler(PlayerVariablesSyncMessage message, CustomPayloadEvent.Context context) {
            Player player = Minecraft.getInstance().player;
            if (context.isClientSide() && player != null) {
                PlayerVariables variables = (PlayerVariables) player
                        .getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables());
                variables.GhostSpawn = message.data.GhostSpawn;
                variables.SpawnActive = message.data.SpawnActive;
                variables.randomEvent = message.data.randomEvent;
                variables.eventPlaying = message.data.eventPlaying;
                variables.randomEventChoose = message.data.randomEventChoose;
                variables.eyes = message.data.eyes;
            }
        }
    }
}
