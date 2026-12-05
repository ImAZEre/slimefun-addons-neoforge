# fluffymachines

NeoForge port of [FluffyMachines](https://github.com/NCBPFluffyBear/FluffyMachines) (upstream NCBPFluffyBear).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Full catalog

Registers essentially the entire upstream FluffyMachines item/machine roster (51 IDs) with Minecraft bindings, recipe stubs, and logical tick/energy for electric machines.

### Ported (registered + Minecraft-bound)

| Kind | Count | Notes |
| --- | ---: | --- |
| Tools / misc (items) | 21 | Wrenches ×3, portable chargers ×5, explosives, lumber axe, paxel, dolly, cargo manipulator, ACB card, … |
| Machines / blocks | 30 | Auto-crafters, dust fabricator/recycler, barrels ×7, multiblocks, ender chest nodes, warp pad, smart factory, … |
| Recipes (stubs) | 51 | Enhanced-crafting / NULL stubs (SF-core ingredients not available yet) |
| Tick / energy | 15 | Deepen logics + `ElectricConsumerLogic` for remaining electric consumers |

Deepen-slice path IDs retained where already shipped: `dust_fabricator`, `table_saw`, `charging_bench` (upstream names differ slightly).

### Remaining gaps (core API TODOs)

- **World behaviour:** BlockEntity placement spawning logics, machine inventories, FE capability on blocks, tool listeners
- **Multiblocks:** structure validation / click handlers for crank generator, foundry, exp dispenser
- **Crafting fidelity** once Slimefun core alloys/motors/capacitors exist
- **Recipe types:** `ANCIENT_ALTAR` (ancient book still `NULL`), magic workbench / armor forge types
- **Item groups / researches / guide UI**
- **Textures** (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))
- **Warp pad / elevator / barrel storage** gameplay (needs persistence + menus)

See `internal/fm-full-catalog-gaps.md` in the project store for the gap matrix.

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :fluffymachines:build -Pslimefun.path=../slimefun4-neoforge
```
