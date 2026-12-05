# foxymachines

NeoForge port of [FoxyMachines](https://github.com/ElectromechanicalPotato/FoxyMachines) (upstream ElectromechanicalPotato/FoxyMachines).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## First playable slice (this PR)

Utility materials + Electric Furnace / Improvement Chamber with logical tick/energy.

### Ported (registered + Minecraft-bound)

| Kind | IDs (`foxymachines:…`) |
| --- | --- |
| Materials / components (items) | `schematic`, `improvement_core`, `wireless_transmitter`, `electric_motor_frame`, `heat_coil`, `stability_crystal`, `boosted_ingot`, `improved_part` |
| Machines (blocks) | `electric_furnace`, `improvement_chamber`, `chunk_loader` |
| Recipes (stubs) | Component crafts, furnace/chamber MACHINE outputs |
| Tick / energy | `ElectricFurnaceLogic` (consumer → smelts), `ImprovementChamberLogic` (consumer → upgrades) |

### Remaining (explicit TODOs)

- Full machine roster (boosted furnaces, forcefields, etc.)
- Chunk loader world keep-alive
- **World behaviour:** BlockEntity placement spawning logics, FE capability
- Crafting fidelity once Slimefun core materials exist
- Textures (use slimefun-resourcepack)

## Build

```bash
./gradlew :foxymachines:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```
