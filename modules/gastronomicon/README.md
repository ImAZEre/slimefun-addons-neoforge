# gastronomicon

NeoForge port of [Gastronomicon](https://github.com/Mooy1/Gastronomicon) (upstream Mooy1/Gastronomicon).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## First playable slice (this PR)

Kitchen ingredients + Culinary Workbench / Electric Stove / Fermenter with logical tick/energy.

### Ported (registered + Minecraft-bound)

| Kind | IDs (`gastronomicon:…`) |
| --- | --- |
| Materials / foods (items) | `flour`, `dough`, `cheese`, `tomato`, `kitchen_knife`, `yeast`, `butter`, `bread_loaf`, `fermented_mash` |
| Machines (blocks) | `culinary_workbench`, `electric_stove`, `fermenter` |
| Recipes (stubs) | Ingredient crafts, stove/fermenter MACHINE outputs |
| Tick / energy | `ElectricStoveLogic` (consumer → cook cycles), `FermenterLogic` (consumer → mash) |

### Remaining (explicit TODOs)

- Full food catalog, restaurants, research trees
- Player hunger / custom food effects
- **World behaviour:** BlockEntity placement spawning logics, FE capability
- Crafting fidelity once Slimefun core materials exist
- Textures (use slimefun-resourcepack)

## Build

```bash
./gradlew :gastronomicon:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```
