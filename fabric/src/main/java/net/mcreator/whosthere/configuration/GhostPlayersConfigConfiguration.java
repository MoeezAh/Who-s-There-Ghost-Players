package net.mcreator.whosthere.configuration;

import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.loader.api.FabricLoader;

public class GhostPlayersConfigConfiguration {
    public static class ConfigValue<T> {
        private final String key;
        private final T defaultValue;
        ConfigValue(String key, T defaultValue) {
            this.key = key;
            this.defaultValue = defaultValue;
        }
        public T get() {
            return VALUES.containsKey(key) ? cast(VALUE_TYPES.get(key), VALUES.get(key), defaultValue) : defaultValue;
        }
        @SuppressWarnings("unchecked")
        private T cast(Class<?> type, String raw, T fallback) {
            try {
                if (type == Boolean.class) return (T) Boolean.valueOf(raw);
                if (type == Double.class) return (T) Double.valueOf(raw);
                if (type == String.class) return (T) raw.replace("\"", "");
                if (type == List.class) {
                    raw = raw.trim();
                    if (raw.startsWith("[") && raw.endsWith("]"))
                        raw = raw.substring(1, raw.length() - 1);
                    if (raw.isBlank()) return (T) List.of();
                    java.util.List<String> values = new java.util.ArrayList<>();
                    for (String item : raw.split(","))
                        values.add(item.trim().replace("\"", ""));
                    return (T) List.copyOf(values);
                }
            } catch (Exception ignored) {}
            return fallback;
        }
    }

    public static class Builder {
        private String section = "";
        public Builder push(String section) { this.section = section; return this; }
        public Builder pop() { section = ""; return this; }
        public Builder comment(String comment) { return this; }
        public <T> ConfigValue<T> define(String key, T defaultValue) {
            ConfigValue<T> value = new ConfigValue<>(section + "." + key, defaultValue);
            VALUE_TYPES.put(section + "." + key, defaultValue.getClass());
            return value;
        }
        public ConfigValue<List<? extends String>> defineList(String key, List<? extends String> defaultValue,
                java.util.function.Predicate<Object> validator) {
            ConfigValue<List<? extends String>> value = new ConfigValue<>(section + "." + key, defaultValue);
            VALUE_TYPES.put(section + "." + key, List.class);
            return value;
        }
        public Spec build() { return new Spec(); }
    }

    public static class Spec {}

    private static final Map<String, String> VALUES = new HashMap<>();
    private static final Map<String, Class<?>> VALUE_TYPES = new HashMap<>();

    public static void load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve("Ghost Players Config.toml");
        if (!Files.exists(path))
            return;
        try {
            String section = "";
            for (String line : Files.readAllLines(path)) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#"))
                    continue;
                if (line.startsWith("[") && line.endsWith("]")) {
                    section = line.substring(1, line.length() - 1).trim();
                    continue;
                }
                int equals = line.indexOf('=');
                if (equals > 0) {
                    String key = line.substring(0, equals).trim();
                    String value = line.substring(equals + 1).trim();
                    VALUES.put(section + "." + key, value);
                }
            }
        } catch (Exception e) {
            throw new IllegalStateException("Failed to read " + path, e);
        }
    }

    public static final Spec SPEC;
    public static final ConfigValue<List<? extends String>> NAMELIST;
    public static final ConfigValue<Double> RECENTPLAYERNAMESCHANCE;
    public static final ConfigValue<Double> SPOOKYNAMECHANCE;
    public static final ConfigValue<Double> LISTNAMECHANCE;
    public static final ConfigValue<Boolean> GENERATERANDOMNAME;
    public static final ConfigValue<String> EMPTYPLAYERNAME;
    public static final ConfigValue<Boolean> ALLOWUSELIST;
    public static final ConfigValue<Boolean> ONLYLIST;
    public static final ConfigValue<Boolean> SPAWNWHITEEYES;
    public static final ConfigValue<Double> GHOSTSPAWNTIMER;
    public static final ConfigValue<Boolean> SPAWNEMPTYPLAYER;
    public static final ConfigValue<Double> EMPTYPLAYERCHANCE;
    public static final ConfigValue<Boolean> EMPTYPLAYERCANSPAWNSURFACE;
    public static final ConfigValue<Double> WHITEEYESCHANCE;
    public static final ConfigValue<Double> GHOSTPLAYERSIZE;
    public static final ConfigValue<Double> WHITEEYESSIZE;
    public static final ConfigValue<Double> EMPTYPLAYERSIZE;
    public static final ConfigValue<Double> EMPTYPLAYERSIZETOPLAYER;
    public static final ConfigValue<Double> WHITEEYESDESPAWN;
    public static final ConfigValue<Double> EMPTYPLAYERDESPAWN;
    public static final ConfigValue<Double> EMPTYPLAYERWALKCHANCE;
    public static final ConfigValue<Double> EMPTYPLAYERAGGRESSIVECHANCE;
    public static final ConfigValue<Double> WHITEEYESDESPAWNCHANCE;
    public static final ConfigValue<Boolean> RANDOMSOUNDEVENT;
    public static final ConfigValue<Boolean> BLOCKBREAKINGSOUND;
    public static final ConfigValue<Double> BLOCKBREAKINGCHANCE;
    public static final ConfigValue<Double> BLOCKBREAKINGDISTANCE;
    public static final ConfigValue<Double> EMPTYPLAYERPICKAXE;
    public static final ConfigValue<Double> WHITEEYESJUMPSCARE;
    public static final ConfigValue<Double> RANDOMSOUNDEVENTCHANCE;
    public static final ConfigValue<Double> EMPTYPLAYERWALKDISTANCE;
    public static final ConfigValue<Double> EMPTYPLAYERRUNDISTANCE;
    public static final ConfigValue<Boolean> EMPTYPLAYERDENYSPAWNS;
    static {
        Builder builder = new Builder();

        builder.push("Names");
        NAMELIST = builder.comment("A list of names ghost players will use").defineList("List of names", List.of(),
                entry -> true);
        RECENTPLAYERNAMESCHANCE = builder
                .comment("The chance of picking recent player names (1 is 100%). Highest priority (default = 0.1)")
                .define("Chance of a recent player name", (double) 0.1);
        SPOOKYNAMECHANCE = builder
                .comment("The chance of a spooky name being chosen (1 is 100%). Medium priority (default = 0.3)")
                .define("Chance of a spooky name", (double) 0.3);
        LISTNAMECHANCE = builder
                .comment("The chance of a name from the list being chosen (1 is 100%). Lowest priority (default = 0.5)")
                .define("Chance of a list name", (double) 0.5);
        GENERATERANDOMNAME = builder.comment(
                "If a random name should be generated when every other option fails (if false, will default to: .)")
                .define("Generate a random name", true);
        EMPTYPLAYERNAME = builder.comment("The name that empty players will use. Leave blank for no names")
                .define("Empty Player name", "Player");
        builder.pop();

        builder.push("List");
        ALLOWUSELIST = builder.comment("Whether the name list will be used or not")
                .define("Allow the name list to be used", false);
        ONLYLIST = builder.comment("Whether the name list is the only list that should be used or not")
                .define("Only use the name list", false);
        builder.pop();

        builder.push("Spawns");
        SPAWNWHITEEYES = builder.comment("If the white eyes should spawn").define("Spawn White Eyes", true);
        GHOSTSPAWNTIMER = builder.comment("The timer before a ghost spawns in ticks (default = 1200)")
                .define("Timer for Ghost Players", (double) 1200);
        SPAWNEMPTYPLAYER = builder.comment("If empty steve/alex should spawn naturally").define("Spawn Empty Player",
                true);
        EMPTYPLAYERCHANCE = builder.comment("The chance of an empty player spawning (default = 0.4) [1 is 100%]")
                .define("Chance of an Empty Player spawning", (double) 0.4);
        EMPTYPLAYERCANSPAWNSURFACE = builder.comment("If empty players should be able to spawn on the surface")
                .define("Empty Players can spawn on the surface", false);
        WHITEEYESCHANCE = builder
                .comment("The chance of a white eyes spawning instead of a ghost (default = 0.04) [1 is 100%]")
                .define("Chance of a White Eyes spawning", (double) 0.04);
        GHOSTPLAYERSIZE = builder.comment(
                "The area in which a ghost player cannot spawn next to another one (in blocks, both directions. For one direction, divide by 2) [default = 80]")
                .define("Separation between Ghost Players", (double) 80);
        WHITEEYESSIZE = builder.comment(
                "The area in which a white eyes cannot spawn next to another one (in blocks, both directions. For one direction, divide by 2) [default = 80]")
                .define("Separation between White Eyes", (double) 100);
        EMPTYPLAYERSIZE = builder.comment(
                "The area in which an empty player cannot spawn next to another one (in blocks, both directions. For one direction, divide by 2) [default = 80]")
                .define("Separation between Empty Players", (double) 80);
        EMPTYPLAYERSIZETOPLAYER = builder.comment(
                "The area in which an empty player cannot spawn next to the player (in blocks, both directions. For one direction, divide by 2) [default = 45]")
                .define("Separation between Empty Players and the player", (double) 45);
        WHITEEYESDESPAWN = builder.comment("The time it takes before a white eyes despawns (default = 800) [in ticks]")
                .define("Despawn time for White Eyes", (double) 800);
        EMPTYPLAYERDESPAWN = builder
                .comment("The time it takes before an empty player despawns (default = 2400) [in ticks]")
                .define("Despawn time for Empty Player", (double) 2400);
        EMPTYPLAYERWALKCHANCE = builder
                .comment("The chance of an empty player walking towards the nearest player (default = 0.1) [1 is 100%]")
                .define("Empty Player walking chance", (double) 0.1);
        EMPTYPLAYERAGGRESSIVECHANCE = builder.comment(
                "The chance of an empty player running towards the nearest player and attacking them (default = 0.1) [1 is 100%]")
                .define("Empty Player aggressive chance", (double) 0.1);
        WHITEEYESDESPAWNCHANCE = builder.comment(
                "The chance of a white eyes cancelling the spawn (to make the entity rarer) (default = 0.5) [1 is 100%]")
                .define("White Eyes despawn chance", (double) 0.5);
        builder.pop();

        builder.push("Misc");
        RANDOMSOUNDEVENT = builder.comment("If random sounds should play from time-to-time while in caves")
                .define("Do random sound event", true);
        BLOCKBREAKINGSOUND = builder.comment("If sounds of blocks being broken should play when a ghost players spawns")
                .define("Do block breaking sounds", true);
        BLOCKBREAKINGCHANCE = builder.comment(
                "The chance to play block breaking sounds when a ghost player spawns (default = 0.1) [1 is 100%]")
                .define("Chance of block breaking sounds", (double) 0.1);
        BLOCKBREAKINGDISTANCE = builder.comment(
                "The attenuation distance of the block breaking sounds, how far you can hear them (default = 3) [value of config * 16 is the true distance]")
                .define("Attenuation of the breaking sounds", (double) 3);
        EMPTYPLAYERPICKAXE = builder
                .comment("The chance of an empty player spawning with a pickaxe (default = 0.25) [1 is 100%]")
                .define("Chance of an Empty Player spawning with a pickaxe", (double) 0.25);
        WHITEEYESJUMPSCARE = builder
                .comment("The chance of a white eyes jumpscaring the player (default = 0.75) [1 is 100%]")
                .define("Chance for White Eyes to jumpscare", (double) 0.75);
        RANDOMSOUNDEVENTCHANCE = builder
                .comment("The chance for a random sound event to play each tick (default = 0.001) [1 is 100%]")
                .define("Chance for a random sound event to play", (double) 0.001);
        EMPTYPLAYERWALKDISTANCE = builder.comment(
                "How close the player needs to be to the empty player for the entity to start walking towards the player (default = 60) [in blocks, in an square area]")
                .define("Empty Player walk distance",
                        (double) 60);
        EMPTYPLAYERRUNDISTANCE = builder.comment(
                "How close the player needs to be to the empty player for the entity to start sprinting towards the player (default = 28) [in blocks, in an square area]")
                .define("Empty Player sprint distance",
                        (double) 28);
        EMPTYPLAYERDENYSPAWNS = builder
                .comment("If empty players should stop other mobs from spawning when they are around (default = false)")
                .define("Empty Players deny spawning", false);
        builder.pop();

        SPEC = builder.build();
    }
}
