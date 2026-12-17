package net.mcreator.whosthere;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

// You can use EventBusSubscriber to automatically register all static methods in the class
// annotated with @SubscribeEvent
@EventBusSubscriber(modid = WhosThereMod.MOD_ID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class WhosThereModClient {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        WhosThereMod.LOGGER.info("Client setup initialized for {}",
                Minecraft.getInstance().getUser().getName());
    }
}
