# gastronomicon

NeoForge port of [Gastronomicon](https://github.com/Mooy1/Gastronomicon) (upstream Mooy1/Gastronomicon).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Deepen batch (catalog registration)

**191** registered `gastronomicon:` IDs (first-slice IDs retained). Upstream `GastroStacks` has ~430 items — remainder in follow-up PRs.

### Ported

| Bucket | Examples |
| --- | --- |
| First-slice materials | `flour`, `dough`, `cheese`, `tomato`, `kitchen_knife`, `yeast`, `butter`, `bread_loaf`, `fermented_mash` |
| Crops / seeds / produce | `asparagus` … `chili_pepper_seeds`, grains, mushrooms, tree fruit, fish, meats |
| Tools | `baking_tray`, `blender`, `chefs_hat`, workstation tools, sickles |
| Workstations (blocks) | `grain_mill`, `refrigerator`, `multi_stove`, `electric_kitchen` (+ II/III), `fishing_net` (+ II/III), `hunting_trap`, `chef_android_trainer`; plus first-slice `culinary_workbench`, `electric_stove`, `fermenter` |
| Foods | Processed ingredients + **40** representative dishes (sandwiches, salads, soups, sushi, BBQ, etc.) |
| Tick / energy | `ElectricStoveLogic`, `FermenterLogic`, `GrainMillLogic`, `ElectricKitchenLogic` |

Recipes are stubs (`RecipeType.NULL`, machine types, or EG-style ingredient lists) until Slimefun core stack matching and GUIs land.

### Remaining (needs core API)

- Player hunger / custom food effects / chef android behaviour
- Crop growth, traps, fishing net world logic, fermenter water refill
- BlockEntity placement → spawn machine logics, FE capability
- Textures (`slimefun-resourcepack`)

## Build

```bash
./gradlew :gastronomicon:build -Pslimefun.path=/path/to/slimefun4-neoforge
```