# infinityexpansion

NeoForge port of [InfinityExpansion](https://github.com/Riley31415/InfinityExpansion) (upstream Mooy1 / Riley31415).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Deepen slice (this PR)

Expands the first playable slice with more materials/machines and **logical** tick/energy behaviours via core `MachineTickScheduler` + `EnergyNetwork`.

### Ported (registered + Minecraft-bound)

| Kind | IDs (`infinityexpansion:…`) |
| --- | --- |
| Materials (items) | `void_bit/dust/ingot`, `magsteel` (+ plate), `machine_circuit/core/plate`, cobble `1`–`5`, `titanium`, `mythril`, `adamantite`, `magnonium`, `ender_essence`, `infinity_ingot/circuit/core` |
| Machines (blocks) | `void_harvester`, `cobble_press`, `quarry`, `resource_synthesizer`, `singularity_constructor`, `data_infuser` |
| Recipe types | `void_harvester`, `quarry`, `resource_synthesizer` |
| Tick / energy | `VoidHarvesterLogic`, `CobblePressLogic`, `QuarryLogic`, `ResourceSynthesizerLogic` registered on content load (consumers; idle without stored SF energy) |

### Remaining (explicit TODOs)

- Singularities roster, strainers, gear, storage, mob data, generators, infinity workbench, researches, guide groups
- **World behaviour:** BlockEntity placement spawning logics, machine inventories, FE capability on blocks
- Crafting fidelity once Slimefun core alloys / GEO_MINER / presses exist
- Vanilla stack matching (9 cobblestone → cobble_1)
- Textures / models (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

```bash
./gradlew :infinityexpansion:build -Pslimefun.path=../slimefun4-neoforge
```
