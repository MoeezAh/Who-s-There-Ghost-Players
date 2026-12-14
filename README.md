# Who's There?: Ghost Players

[![Build](https://github.com/MoeezAh/Who-s-There-Ghost-Players/actions/workflows/build.yml/badge.svg?branch=1.20.2-multiloader)](https://github.com/MoeezAh/Who-s-There-Ghost-Players/actions/workflows/build.yml)

**A cave-horror mod that adds ghost-like players, empty player silhouettes, and lurking white eyes to Minecraft.**

This branch contains loader ports for **Minecraft 1.20.2**. It currently includes Forge, NeoForge, Fabric, and Quilt implementations.

> **Original mod:** [Who's There?: Ghost Players on CurseForge](https://www.curseforge.com/minecraft/mc-mods/whos-there-ghost-players)

## Original mod description

*You are in a cave, a very deep cave. You have been mining for many hours in search of diamonds. It's getting late, you are tired. Suddenly you see a white square in the corner of your screen and it disappears as quickly as it appeared. You swear it looked like the name of another player, but you brush it off as a simple rendering bug...*

**But what if it wasn't?**

*Who's There?* adds entities that sometimes appear while exploring caves. They are invisible and have names that look like player names. They walk around you and make noises to make you uneasy while you are mining.

On top of that, a variant of the Ghost Player simply named **White Eyes** can spawn and stalk the player through the caves.

*In the distance you see what looks like another player. You rub your eyes, telling yourself that such a thing is impossible, you're in singleplayer! When you look back at your screen, the figure is still there, standing completely still. You heard of Herobrine before, but that thing isn't Herobrine, it's different somehow...*

## Supported Minecraft versions

The current branch targets Minecraft **1.20.2** for all four loaders. Other Minecraft versions are developed in separate repository branches and will be added gradually as each port is completed.

To find a version that supports your Minecraft release:

1. Open the repository's **Branches** page on GitHub.
2. Select the branch for the Minecraft version you want to use.
3. Download the matching loader jar from that branch's releases or build it locally.

Branches for newer Minecraft releases will become available gradually as each port is completed. A branch is not considered supported until its loader projects build and pass the relevant gameplay checks.

## What the mod does

The mod adds unsettling encounters while exploring caves:

- **Ghost Players** appear near a player underground, use player-like names, wander briefly, and disappear.
- **Empty Steve/Alex entities** resemble inactive or threatening players and may watch, approach, attack, or vanish.
- **White Eyes** lurk in the darkness and may trigger a randomized jumpscare, visual overlay, status effects, or damage.
- **Ambient cave events** can play stone-breaking or cave sounds without visible mobs.
- **Spawn eggs** allow every custom entity to be spawned directly for testing or creative use.

The mod is designed around randomness. An encounter may be harmless, atmospheric, or dangerous, and no two sessions will behave exactly the same.

## Player guide

### Where encounters happen

Most natural events occur in the **Overworld**, below Y=50, when the player cannot see the sky. The mod does not normally create these encounters in the Nether, End, or on the surface.

Empty Steve/Alex entities are normally cave-only as well. The configuration can allow them to spawn on the surface.

### Ghost Players

Ghost Players are player-shaped entities with randomized or player-derived names. They:

- Spawn near the player in a valid underground location.
- Wander toward a random nearby position.
- Look at nearby players.
- Last for approximately **12 seconds** by default.
- Disappear after being looked at for approximately **2 seconds**.
- Can produce a cave, stone, or creeper-related sound when they are noticed, depending on their name.

Ghost Players do not deal damage. A player can also make one disappear by attacking it.

#### Names

The mod records up to four recent player names. By default, ghost names are selected from:

1. A recent player name: **10% chance**
2. A spooky preset name: **30% chance**
3. A generated random name: when the preceding choices do not select a name

The name list is disabled by default. It can be enabled in the configuration, and the optional name list can also be made the only source of names.

### Empty Steve and Empty Alex

Empty players are silent, player-shaped entities that can appear in caves. Their behavior is selected when they spawn:

- **90%** are watchers: they remain still and disappear when a Survival or Adventure player approaches within 25 blocks.
- **9%** are menacing: they walk toward a nearby Survival or Adventure player and disappear when the player approaches within 12 blocks.
- **1%** are aggressive: they walk toward the player, sprint intermittently, attack at close range, and then disappear.

The default 10% chance for a player to be menacing includes the 1% aggressive branch.

The entities may hold:

- An iron pickaxe: **25% chance**
- An iron sword: **18.75% chance**, because the sword branch is evaluated only when the first pickaxe roll fails
- No weapon: the remaining chance
- A torch in the off-hand: **10% chance** when a weapon is selected

By default, Empty Steve/Alex entities:

- Have 20 health.
- Deal 1 damage when aggressive.
- Last for **120 seconds**.
- Ignore most environmental damage and explosions.
- Do not attack players in Creative or Spectator mode.
- Disappear when attacked by a player unless they are aggressive.

### White Eyes

White Eyes are a rare, floating, player-shaped entity with glowing eyes. They:

- Prefer to remain near the player.
- Follow a nearby player from up to 60 blocks away.
- Become aggressive when the player looks at them, with a **0.8% chance per checked position** along the player's gaze.
- Disappear after **40 seconds** by default.
- Disappear immediately after a successful close-range encounter.

When a White Eye is within 4 blocks of a player, it checks every tick for an encounter. Each check has a **75% chance** to trigger. If it triggers:

- **45% chance:** full jumpscare
  - A scream plays.
  - Darkness lasts 17 seconds.
  - Blindness lasts 10.5 seconds.
  - Severe slowdown lasts 14 seconds.
  - A sequence of five full-screen eye textures appears for 7.5 seconds.
- **55% chance:** darkness and damage
  - Darkness lasts 6 seconds.
  - The player takes 3 attack damage.
  - No full-screen eye sequence appears.

The eye overlay is not a gradual transparency fade. It advances through five textures as the custom jumpscare effect ticks, then resets when the effect ends.

Because the encounter check runs repeatedly, the entity normally triggers quickly once it gets within range. It is not guaranteed to trigger on its first touch.

### Cave ambience

While underground, the mod can occasionally play:

- Stone-hit and stone-break sounds.
- A cave ambience sound.
- Block-breaking sounds associated with a newly spawned Ghost Player.

The default chance for a random cave event is **0.1% per server tick**, while the player is below Y=50 and cannot see the sky. The event selects either a sequence of stone sounds or cave ambience.

### Spawn eggs

The creative inventory's **Spawn Eggs** tab contains:

- Ghost Player Spawn Egg
- White Eyes Spawn Egg
- Empty Steve Spawn Egg
- Empty Alex Spawn Egg

Spawn eggs bypass the normal White Eyes cancellation roll. An egg-spawned White Eye will not immediately trigger its close-range encounter while a player remains nearby; it arms after all players leave its 4-block-wide proximity check area, then behaves normally when a player approaches again. This lets the spawned entity remain visible instead of immediately triggering a jumpscare and disappearing.

## Installation

### Requirements

| Loader | Minecraft | Required dependencies |
| --- | --- | --- |
| Forge | 1.20.2 | Forge |
| NeoForge | 1.20.2 | NeoForge |
| Fabric | 1.20.2 | Fabric Loader, Fabric API, Cardinal Components API |
| Quilt | 1.20.2 | Quilt Loader, required QSL modules, Cardinal Components API |

Java 17 is required.

### Players

1. Install the matching Minecraft launcher profile and loader.
2. Install the loader dependencies listed above.
3. Download the jar for your loader and Minecraft version.
4. Put the jar in the instance's `mods` folder.
5. Start the game once to create the mod configuration directory.
6. Reopen the game and verify that **Who's There?: Ghost Players** appears in the mod list.

Do not place multiple loader versions of the same mod in the `mods` folder. Use only one jar for the active loader.

### Configuration

The configuration file is named:

```text
config/Ghost Players Config.toml
```

Forge and NeoForge generate this file automatically. Fabric and Quilt read it when it already exists; if it is absent, all defaults are used.

The file contains sections for names, spawn behavior, timing, distances, and miscellaneous effects. Important defaults include:

| Setting | Default |
| --- | --- |
| Ghost spawn timer | 1200 ticks / 60 seconds |
| White Eyes spawn chance | 4% |
| White Eyes cancellation chance | 50% |
| White Eyes lifetime | 800 ticks / 40 seconds |
| White Eyes jumpscare chance | 75% |
| Empty player spawn chance | 40% |
| Empty player lifetime | 2400 ticks / 120 seconds |
| Empty player walking chance | 10% |
| Empty player aggressive chance | 10% of walking entities |
| Random cave event chance | 0.1% per tick |

Restart the game after changing configuration values.

## Admin and developer commands

All commands require permission level 4.

| Command | Purpose |
| --- | --- |
| `/spawnghost` | Sets the calling player's ghost timer to the configured spawn timer, allowing the next eligible spawn check to begin a ghost spawn attempt. |
| `/playernamelist` | Displays the four stored recent-player names used by ghost name selection. |
| `/setplayername <1-4> <name>` | Replaces one of the four stored names. Names are single-word arguments. |
| `/playbreaksound` | Tests the block-breaking sound behavior near a nearby Ghost Player. |

The commands are registered for the active loader. Forge and NeoForge use their standard command registration APIs; Fabric uses Fabric API; Quilt uses a Quilt-owned mixin because the selected QSL modules do not provide the required command hook.

## Technical overview

### Repository layout

```text
.
|-- forge/       # Forge implementation
|-- neoforge/    # NeoForge implementation
|-- fabric/      # Fabric implementation
|-- quilt/       # Native Quilt implementation
|-- settings.gradle
`-- gradle.properties
```

Each loader project has its own source and resource trees. Loader-specific code is intentionally kept separate so that a change in one loader does not force the other loaders to adopt a different API.

### Current support

| Project | Minecraft | Loader/API |
| --- | --- | --- |
| Forge | 1.20.2 | ForgeGradle, official Mojang mappings |
| NeoForge | 1.20.2 | NeoGradle, native NeoForge APIs |
| Fabric | 1.20.2 | Fabric Loom, Fabric API, Cardinal Components API |
| Quilt | 1.20.2 | Quilt Loom, QSL modules, Cardinal Components API |

The Gradle projects are configured directly for Minecraft 1.20.2; there is no alternate Minecraft target in this branch.

### Persistent data

World- and map-level values use Minecraft `SavedData` for every loader. Player-specific values are stored with each loader's native persistent-data mechanism:

- **Forge and NeoForge:** player capabilities attached to player entities.
- **Fabric and Quilt:** Cardinal Components API player components with synchronization and copy-on-respawn support.

Player data includes the ghost spawn timer, spawn-active state, random cave-event state, and current eye-overlay progress. Entity-specific state is stored in persistent entity NBT, including:

- Lifetime counters
- Ghost notice state
- Empty-player behavior mode
- White Eyes aggression state

This keeps the state with the world/player save and preserves player values across respawns through the loader-specific clone/copy lifecycle.

### Loader implementation notes

- **Forge:** uses Forge event and configuration APIs.
- **NeoForge:** uses NeoForge's native packages, registries, configuration, and event APIs for 1.20.2.
- **Fabric:** uses Fabric API events and Cardinal Components API.
- **Quilt:** uses native Quilt Loader/QSL entrypoints and lifecycle/entity events. Quilt-owned mixins cover hooks that are not available in the selected minimal QSL module set, including command registration, HUD rendering, creative-tab insertion, entity attributes, and renderer registration.

The Quilt project intentionally uses official Mojang mappings because the source was originally generated and maintained against Mojang names. Quilt Loader does not require Quilt mappings.

### Build

Requirements:

- JDK 21
- Gradle Wrapper included with the repository

Build all four projects for Minecraft 1.20.2:

```bash
./gradlew build
```

On Windows:

```powershell
.\gradlew.bat build
```

Build a single loader:

```bash
./gradlew :forge:build
./gradlew :neoforge:build
./gradlew :fabric:build
./gradlew :quilt:build
```

Artifacts are written to each loader project's `build/libs` directory.
The GitHub Actions workflow runs the same build on every push and pull request and uploads only the runtime jars (not source jars).

### Run development clients

```bash
./gradlew :forge:runClient
./gradlew :neoforge:runClient
./gradlew :fabric:runClient
./gradlew :quilt:runClient
```

Run configurations use the project-local `run` directory and may download Minecraft assets on their first launch.

## Troubleshooting

### The mod does not load

- Confirm that the jar matches both the loader and Minecraft version.
- Confirm that Java 17 is installed and selected.
- Install all required dependencies.
- Remove duplicate loader variants of the mod.
- Read the latest.log or crash report for a missing dependency or metadata error.

### No entities appear

- Stay in the Overworld below Y=50.
- Make sure you are underground and cannot see the sky.
- Confirm that the relevant spawn options are enabled.
- Verify that the player is not in Creative or Spectator mode.
- Check the config for changed spawn chances or separation distances.
- Give the spawn timer enough time to reach its configured threshold.

### The White Eyes only apply darkness

This is expected. A close-range encounter has a 55% chance to apply darkness and damage instead of the full jumpscare sequence.

### The eye overlay does not fade smoothly

The original behavior uses five discrete textures and changes them as the jumpscare effect advances. It does not use a continuously interpolated alpha fade.

## Porting roadmap

The repository is structured to support additional Minecraft versions without changing the other loader projects:

1. Update each loader's Gradle plugin and API versions.
2. Add or update a target-specific properties file.
3. Compile all loader projects against the selected Minecraft mappings.
4. Resolve changed Minecraft APIs and entity/rendering behavior.
5. Run client, server, and gameplay tests.
6. Inspect the output jars for the correct loader metadata and resources.
7. Publish only after all supported targets pass.

Future Minecraft ports should preserve the documented gameplay probabilities and behavior unless a deliberate gameplay change is approved.

## License and credits

- **License:** MIT
- **Port author:** Moeez Ahmed
- **Original mod author:** [Sombrius](https://www.curseforge.com/members/sombrius/projects)
- **Original mod:** [Who's There?: Ghost Players](https://www.curseforge.com/minecraft/mc-mods/whos-there-ghost-players)

## Contributing

When changing gameplay behavior:

- Keep the documented defaults synchronized with the configuration classes.
- Apply behavior changes consistently across Forge, NeoForge, Fabric, and Quilt.
- Add or update tests for deterministic logic where practical.
- Build all affected loader projects.
- Run a development client and verify entity spawning, rendering, overlays, commands, and persistence.
- Inspect the final jar metadata and resources.
