package net.mcreator.whosthere;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiConsumer;
import java.util.function.Function;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;
import net.mcreator.whosthere.init.WhosThereModEntities;
import net.mcreator.whosthere.init.WhosThereModItems;
import net.mcreator.whosthere.init.WhosThereModMobEffects;
import net.mcreator.whosthere.init.WhosThereModSounds;
import net.mcreator.whosthere.init.WhosThereModTabs;
import net.mcreator.whosthere.procedures.JumpscareEffectExpiresProcedure;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.event.network.CustomPayloadEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.util.thread.SidedThreadGroups;
import net.minecraftforge.network.Channel;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.SimpleChannel;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(WhosThereMod.MOD_ID)
public class WhosThereMod {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "whos_there";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public WhosThereMod(FMLJavaModLoadingContext context) {
        // Start of user code block mod constructor
        // End of user code block mod constructor

        IEventBus bus = context.getModEventBus();

        // Register the commonSetup method for modloading
        bus.addListener(this::commonSetup);

        // Register the Deferred Register to the mod event bus so sounds get registered
        WhosThereModSounds.REGISTRY.register(bus);
        // Register the Deferred Register to the mod event bus so items get registered
        WhosThereModItems.REGISTRY.register(bus);
        // Register the Deferred Register to the mod event bus so entities get
        // registered
        WhosThereModEntities.REGISTRY.register(bus);
        // Register the Deferred Register to the mod event bus so tabs get registered
        WhosThereModTabs.REGISTRY.register(bus);
        // Register the Deferred Register to the mod event bus so effects get registered
        WhosThereModMobEffects.REGISTRY.register(bus);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, GhostPlayersConfigConfiguration.SPEC,
                "Ghost Players Config.toml");

        // Start of user code block mod init
        // End of user code block mod init
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("Server setup initialized.");
    }

    // Start of user code block mod methods
    // End of user code block mod methods
    private static final int PROTOCOL_VERSION = 1;
    public static final SimpleChannel PACKET_HANDLER = ChannelBuilder
            .named(ResourceLocation.tryParse(MOD_ID + ":" + MOD_ID))
            .networkProtocolVersion(PROTOCOL_VERSION)
            .acceptedVersions(Channel.VersionTest.exact(PROTOCOL_VERSION))
            .simpleChannel();
    private static int messageID = 0;

    public static <T> void addNetworkMessage(Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder,
            Function<FriendlyByteBuf, T> decoder, BiConsumer<T, CustomPayloadEvent.Context> messageConsumer) {
        PACKET_HANDLER.messageBuilder(messageType, messageID++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(encoder)
                .decoder(decoder)
                .consumerMainThread(messageConsumer)
                .add();
    }

    private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();

    public static void queueServerWork(int tick, Runnable action) {
        if (Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER)
            workQueue.add(new AbstractMap.SimpleEntry<>(action, tick));
    }

    @SubscribeEvent
    public void tick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            List<AbstractMap.SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();
            workQueue.forEach(work -> {
                work.setValue(work.getValue() - 1);
                if (work.getValue() == 0)
                    actions.add(work);
            });
            actions.forEach(e -> e.getKey().run());
            workQueue.removeAll(actions);
        }
    }

    @SubscribeEvent
    public void onJumpscareEffectRemoved(MobEffectEvent.Remove event) {
        if (event.getEffect() == WhosThereModMobEffects.JUMPSCARE.get() && !event.getEntity().level().isClientSide()) {
            var entity = event.getEntity();
            queueServerWork(1, () -> {
                if (!entity.hasEffect(WhosThereModMobEffects.JUMPSCARE.get()))
                    JumpscareEffectExpiresProcedure.execute(entity);
            });
        }
    }
}
