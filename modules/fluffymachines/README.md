# fluffymachines

NeoForge port of [FluffyMachines](https://github.com/NCBPFluffyBear/FluffyMachines) (upstream NCBPFluffyBear).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## This PR — first playable slice

Not a full addon. Only a coherent starter pack is registered:

### Ported (registered + Minecraft-bound)

| Kind | IDs (`fluffymachines:…`) |
| --- | --- |
| Tools / misc (items) | `watering_can`, `scythe`, `fluffy_wrench`, `helicopter_hat`, `fireproof_rune`, `ancient_book` |
| Machines (blocks) | `auto_crafting_table`, `water_sprinkler`, `generator_core`, `mini_fluffy_barrel` |
| Recipes (stubs) | Enhanced-crafting / NULL stubs (SF-core ingredients not available yet) |

Registration goes through core `SlimefunApi` + a module-local `MinecraftItemBridge` (same pattern as InfinityExpansion / ExoticGarden).

### Remaining (explicit TODOs)

- Rest of machines (auto altar/forge/magic workbench/table saw, dust fabricator/recycler, backpack loader/unloader, advanced disenchanter, charging bench, warp pad, smart factory, …)
- Crank generator / foundry / exp dispenser multiblocks + superheated furnace
- Barrel tier ladder, portable chargers, wrench upgrades, explosive tools, paxel, dolly, ender chest nodes
- **World behaviour:** BlockEntity tick, energy, inventories, tool listeners
- Crafting fidelity once Slimefun core alloys/motors/capacitors exist
- Item groups / researches / guide UI
- Textures (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :fluffymachines:build
```
