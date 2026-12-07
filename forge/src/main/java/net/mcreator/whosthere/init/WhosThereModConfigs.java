package net.mcreator.whosthere.init;

import net.minecraftforge.fml.event.lifecycle.FMLConstructModEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import net.mcreator.whosthere.WhosThereMod;

@Mod.EventBusSubscriber(modid = WhosThereMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class WhosThereModConfigs {
    @SubscribeEvent
    public static void register(FMLConstructModEvent event) {
        event.enqueueWork(() -> {
        });
    }
}
