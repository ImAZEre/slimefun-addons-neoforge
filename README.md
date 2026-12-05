# slimefun-addons-neoforge

Multi-module NeoForge monorepo for Slimefun addons depending on
[slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge).

## Versions

| Component | Version |
| --- | --- |
| Minecraft | **26.3** |
| NeoForge | **26.3.0.119** |
| Java toolchain | **25** |
| ModDevGradle | **2.0.149** |
| Core artifact | `io.github.imazere.slimefun:slimefun:0.0.1-SNAPSHOT` |

Aligned with [slimefun4-neoforge `main`](https://github.com/ImAZEre/slimefun4-neoforge).

## Modules

| Module | Status |
| --- | --- |
| `simpleutils` | First playable slice (utilities + auto crafter/placer) |
| `infinityexpansion` | First playable slice (void materials + 2 machines) |
| `exoticgarden` | First playable slice (berries/plants + juices/foods) |
| `fluffymachines` | First playable slice (tools/misc + early machines) |
| `dynatech` | First playable slice (cores/materials + generators) |
| `galactifun` | First playable slice (workshop + oxygen/circuits) |
| `slimefunwarfare` | First playable slice (ballistics + press/synth) |
| `foxymachines` | First playable slice (furnace + improvement) |
| `gastronomicon` | First playable slice (kitchen + stove/fermenter) |
| `supreme` | First playable slice (cores + forge/smeltery) |
| `compressioncraft` | First playable slice (compressed mats + compactors) |
| `ultimategenerators2` | First playable slice (bio/solar/ender generators) |
| `betternucleargenerator` | First playable slice (fuel rods + nuclear reactor) |
| `fastmachines` | First playable slice (speed circuits + fast machines) |
| `extratools` | First playable slice (utility tools + tool forge) |
| `advancedtech` | First playable slice (circuits + assembler/generator) |
| `fnamplifications` | First playable slice (scrap + amplifier/generator) |
| `electricspawners` | First playable slice (essences + electric spawners) |
| `soundmuffler` | First playable slice (acoustic mats + mufflers) |
| `slimefunorechunks` | First playable slice (ore chunks + grinder/washer) |
| `coloredenderchests` | First playable slice (colored ender chests + linker) |
| `geneticchickengineering` | First playable slice (genes + incubator/mutation) |
| `transcendence` | First playable slice (end mats + void/horizon machines) |
| `sfcalc` | First playable slice (calc chips + recipe analyzer) |
| `worldeditslimefun` | First playable slice (bridge tokens + schematic binder) |

Sibling resource pack: [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack).

Excludes: Pylon runtime, full PlaceholderAPI port.

### Mechanization (separate stack)

| Path | Status |
| --- | --- |
| `mechanization/` (top-level, **not** under `modules/`) | Isolated NeoForge port of ICY105/Mechanization; own Maven coords `io.github.imazere.mechanization:mechanization` |

Preferred layout is a dedicated `ImAZEre/mechanization-neoforge` repo; this monorepo hosts an isolated top-level module until `createRepository` is available.

## Depending on slimefun4-neoforge

Addons resolve `io.github.imazere.slimefun:slimefun` in this order of convenience:

### 1. Composite build (recommended for local / CI)

Clone the core as a sibling (or pass an absolute path):

```bash
# layout
# ../slimefun4-neoforge   ← core
# ./                      ← this repo

./gradlew build
```

`settings.gradle` auto-`includeBuild`s when it finds `../slimefun4-neoforge`,
`./slimefun4-neoforge`, or `-Pslimefun.path=/path/to/slimefun4-neoforge`.

Disable composite resolution with `-Pslimefun.composite=false`.

### 2. mavenLocal

```bash
# in slimefun4-neoforge
./gradlew publishToMavenLocal

# in this repo
./gradlew build -Pslimefun.composite=false
```

### 3. GitHub Packages

When the core publishes to GitHub Packages
(`https://maven.pkg.github.com/ImAZEre/slimefun4-neoforge`), set credentials and
disable composite:

```bash
export GITHUB_ACTOR=your-github-username
export GITHUB_TOKEN=your-pat-with-read:packages
./gradlew build -Pslimefun.composite=false
```

Or Gradle properties `gpr.user` / `gpr.key`.

## Build

```bash
./gradlew build
```

Build only one addon:

```bash
./gradlew :simpleutils:build
./gradlew :infinityexpansion:build
./gradlew :exoticgarden:build
./gradlew :fluffymachines:build
./gradlew :dynatech:build
./gradlew :mechanization:build
```

Requires network access for Gradle, NeoForge, and the Java 25 toolchain (Foojay resolver).
