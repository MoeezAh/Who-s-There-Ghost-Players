package net.mcreator.whosthere.init;

import net.neoforged.fml.event.lifecycle.FMLConstructModEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.SubscribeEvent;

import net.mcreator.whosthere.WhosThereMod;

@Mod.EventBusSubscriber(modid = WhosThereMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class WhosThereModConfigs {
    @SubscribeEvent
    public static void register(FMLConstructModEvent event) {
        event.enqueueWork(() -> {
        });
    }
}
