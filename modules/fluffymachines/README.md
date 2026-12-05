# fluffymachines

NeoForge port of [FluffyMachines](https://github.com/NCBPFluffyBear/FluffyMachines) (upstream NCBPFluffyBear).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Deepen slice (this PR)

Expands the first playable slice with more machines/tools and **logical** tick/energy behaviours via core `MachineTickScheduler` + `EnergyNetwork`.

### Ported (registered + Minecraft-bound)

| Kind | IDs (`fluffymachines:…`) |
| --- | --- |
| Tools / misc (items) | `watering_can`, `scythe`, `fluffy_wrench`, `helicopter_hat`, `fireproof_rune`, `ancient_book`, `paxel`, `dolly`, `portable_charger` |
| Machines (blocks) | `auto_crafting_table`, `water_sprinkler`, `generator_core`, `mini_fluffy_barrel`, `dust_fabricator`, `table_saw`, `auto_ancient_altar`, `charging_bench`, `backpack_loader` |
| Recipes (stubs) | Enhanced-crafting / NULL stubs (SF-core ingredients not available yet) |
| Tick / energy | `DustFabricatorLogic`, `ChargingBenchLogic`, `GeneratorCoreLogic`, `WaterSprinklerLogic` registered on content load |

### Remaining (explicit TODOs)

- Rest of machines (auto forge/magic workbench, dust recycler, backpack unloader, advanced disenchanter, warp pad, smart factory, …)
- Crank generator / foundry / exp dispenser multiblocks + superheated furnace
- Barrel tier ladder, wrench upgrades, explosive tools, ender chest nodes
- **World behaviour:** BlockEntity placement spawning logics, machine inventories, FE capability on blocks, tool listeners
- Crafting fidelity once Slimefun core alloys/motors/capacitors exist
- Item groups / researches / guide UI
- Textures (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :fluffymachines:build -Pslimefun.path=../slimefun4-neoforge
```
