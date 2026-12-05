# exoticgarden

NeoForge port of [ExoticGarden](https://github.com/Slimefun-Addon-Community/ExoticGarden) (upstream TheBusyBiscuit / Slimefun-Addon-Community).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## This PR — deepen slice

Builds on the first playable slice with more plants/foods and logical bush growth ticks. Still not a full addon.

### Ported (registered + Minecraft-bound)

| Kind | IDs (`exoticgarden:…`) |
| --- | --- |
| Berries / plants (items) | `grape`, `blueberry`, `strawberry`, `raspberry`, `blackberry`, `cranberry`, `elderberry`, `tomato`, `lettuce`, `tea_leaf`, `cabbage`, `onion`, `corn`, `pineapple` |
| Bushes (blocks) | `grape_bush`, `blueberry_bush`, `strawberry_bush`, `raspberry_bush`, `blackberry_bush`, `elderberry_bush` |
| Misc / drinks / food | `ice_cube`, juices (`grape`/`blueberry`/`strawberry`/`raspberry`/`blackberry`/`cranberry`/`elderberry`/`pineapple`), `iced_tea`, `jelly_sandwich`, `grape_smoothie`, `tomato_soup`, `strawberry_salad` |
| Recipe types | `harvest_bush`, `breaking_grass`, `juicer` |
| Recipes (stubs) | Bush→berry harvests; plant/grass drops; juices; iced tea; jelly sandwich stub; smoothie; tomato soup; strawberry salad |
| Tick behaviours | `BushGrowthLogic` ×3 (grape / blueberry / strawberry bushes) via `PlantBehaviors` — no energy; advances to `harvestReady` every 40 ticks |

Registration goes through core `SlimefunApi` + a module-local `MinecraftItemBridge`. Growth logics use `MachineTickScheduler` / `TickingMachine` (same deepen pattern as InfinityExpansion machines, without energy).

### Remaining (explicit TODOs)

- Rest of berries (cowberry, …) and plants (garlic, …)
- Fruit trees / saplings / schematics
- Full drink + food roster (kitchen dishes, more iced teas, pies, …)
- Kitchen multiblock / machine, crook, grass seeds, magical ore plants
- **World behaviour:** plant growth BlockEntities, harvest listeners, android compatibility (logical tickers exist; world wiring does not)
- **Food effects:** hunger / potion components once a food bridge exists
- Vanilla stack matching (ice → ice cube, grass break drops)
- Item groups / researches / guide UI
- Textures / player-head models (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :exoticgarden:build -Pslimefun.path=/path/to/slimefun4-neoforge
```
