# exoticgarden

NeoForge port of [ExoticGarden](https://github.com/Slimefun-Addon-Community/ExoticGarden) (upstream TheBusyBiscuit / Slimefun-Addon-Community).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## This PR — full catalog

Registers essentially the entire upstream ExoticGarden item roster (plants, fruits, foods, related machines/recipes) with working logical registration + tick where applicable.

### Ported (registered + Minecraft-bound)

| Kind | Count / notes |
| --- | --- |
| Berries | 8 berries × (fruit, bush, juice, smoothie, jelly sandwich, pie) |
| Plants | 14 plants × (crop + plant bush block) |
| Trees | 11 fruits + saplings + juices (+ pies except coconut) |
| Magical plants | 19 × (plant block + essence) |
| FoodRegistry | 103 drinks / foods / misc ingredients |
| Tools / machines | `ice_cube`, `crook`, `grass_seeds`, `kitchen` |
| **Total items** | **264** |
| Recipe types | `harvest_bush`, `harvest_tree`, `breaking_grass`, `juicer`, `kitchen` |
| Tick behaviours | `BushGrowthLogic` ×22 (all berry/plant bushes) + `KitchenLogic` |

Registration goes through core `SlimefunApi` + a module-local `MinecraftItemBridge`. Growth / Kitchen logics use `MachineTickScheduler` / `TickingMachine`.

### Explicit TODOs (need new core / world APIs)

- World BlockEntity placement auto-spawning tickers
- Plant growth / harvest listeners / android compatibility
- Sapling-use tree growth (structure NBT packs for worldgen are shipped)
- Food hunger / potion components (food bridge)
- Vanilla + Slimefun-core stack matching in recipes (ice, flour, cheese, dusts, …)
- Kitchen multiblock interaction (furnace/dispenser layout)
- Item groups / researches / guide UI
- Textures / player-head models ([slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :exoticgarden:build -Pslimefun.path=../slimefun4-neoforge
```
