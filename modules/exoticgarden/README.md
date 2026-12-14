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

### Sapling → tree growth (this fidelity slice)

- `SaplingGrowthLogic` ×11 saplings + `MachineDefinition` place→BE factories
- Item-use / block-interact / break listeners for all saplings
- Structure NBT packs under `data/exoticgarden/structure/trees/` converted from upstream GPL `*_TREE.schematic` (paste via schematicId)
- Tree fruits register as **BoundBlock** and are embedded in tree NBT palettes (`exoticgarden:<fruit>`); pack placeholders on `main` cover blockstates (published v0.1.0 zip still purple/black until v0.1.1+)

### Explicit TODOs (need new core / world APIs)

- In-world StructureTemplate paste on grow (logical tick + NBT shipped; live paste residual)
- Harvest listeners / android compatibility beyond claim stubs
- Food hunger / potion components (food bridge)
- Invent soft-ids (`*_BERRY` / vegetable `*_PLANT`) — never upstream-registered; skip
- Vanilla + Slimefun-core stack matching in recipes (ice, flour, cheese, dusts, …)
- Kitchen multiblock interaction (furnace/dispenser layout)
- Textures / player-head models ([slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :exoticgarden:build -Pslimefun.path=../slimefun4-neoforge
```
