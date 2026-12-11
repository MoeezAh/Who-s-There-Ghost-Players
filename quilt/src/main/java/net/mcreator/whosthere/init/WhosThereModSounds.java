
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.whosthere.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

public class WhosThereModSounds {
    public static SoundEvent DOOR_KNOCK1;
    public static SoundEvent DOOR_KNOCK2;
    public static SoundEvent DOOR_KNOCK3;
    public static SoundEvent GHOST_BREATHE;
    public static SoundEvent GHOST_HEY;
    public static SoundEvent GHOST_SCREAM;
    public static SoundEvent CAVE_AMBIENCE;

    public static void register() {
        DOOR_KNOCK1 = register("door_knock1");
        DOOR_KNOCK2 = register("door_knock2");
        DOOR_KNOCK3 = register("door_knock3");
        GHOST_BREATHE = register("ghost_breathe");
        GHOST_HEY = register("ghost_hey");
        GHOST_SCREAM = register("ghost_scream");
        CAVE_AMBIENCE = register("cave_ambience");
    }

    private static SoundEvent register(String name) {
        return Registry.register(BuiltInRegistries.SOUND_EVENT,
                new ResourceLocation("whos_there", name),
                SoundEvent.createVariableRangeEvent(new ResourceLocation("whos_there", name)));
    }
}
