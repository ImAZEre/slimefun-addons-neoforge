# exoticgarden

NeoForge port of [ExoticGarden](https://github.com/Slimefun-Addon-Community/ExoticGarden) (upstream TheBusyBiscuit / Slimefun-Addon-Community).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## This PR — first playable slice

Not a full addon. Only a coherent starter pack is registered:

### Ported (registered + Minecraft-bound)

| Kind | IDs (`exoticgarden:…`) |
| --- | --- |
| Berries / plants (items) | `grape`, `blueberry`, `strawberry`, `tomato`, `lettuce`, `tea_leaf` |
| Bushes (blocks) | `grape_bush`, `blueberry_bush`, `strawberry_bush` |
| Misc / drinks / food | `ice_cube`, `grape_juice`, `blueberry_juice`, `strawberry_juice`, `grape_smoothie`, `tomato_soup`, `strawberry_salad` |
| Recipe types | `harvest_bush`, `breaking_grass`, `juicer` |
| Recipes (stubs) | Bush→berry harvests; plant grass drops; juices; smoothie; tomato soup; strawberry salad |

Registration goes through core `SlimefunApi` + a module-local `MinecraftItemBridge` (same pattern as InfinityExpansion / core bridges).

### Remaining (explicit TODOs)

- Rest of berries (elderberry, raspberry, blackberry, cranberry, cowberry) and plants (cabbage, onion, garlic, corn, pineapple, …)
- Fruit trees / saplings / schematics
- Full drink + food roster (kitchen dishes, iced teas, jelly sandwiches, pies, …)
- Kitchen multiblock / machine, crook, grass seeds, magical ore plants
- **World behaviour:** plant growth, harvest listeners, android compatibility
- **Food effects:** hunger / potion components once a food bridge exists
- Vanilla stack matching (ice → ice cube, grass break drops)
- Item groups / researches / guide UI
- Textures / player-head models (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :exoticgarden:build
```
