package net.mcreator.whosthere.init;

import net.mcreator.whosthere.configuration.GhostPlayersConfigConfiguration;

public class WhosThereModConfigs {
    public static void register() {
        GhostPlayersConfigConfiguration.load();
    }
}
