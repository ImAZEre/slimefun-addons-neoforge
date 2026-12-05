# galactifun

NeoForge port of [Galactifun](https://github.com/Slimefun-Addon-Community/Galactifun) (upstream Slimefun Addon Community).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## First playable slice (this PR)

Workshop materials + Assembly Table / Circuit Press / Oxygen Collector with **logical** tick/energy behaviours via core `MachineTickScheduler` + `EnergyNetwork`.

### Ported (registered + Minecraft-bound)

| Kind | IDs (`galactifun:…`) |
| --- | --- |
| Materials / components (items) | `aluminum_composite`, `aluminum_composite_sheet`, `heavy_duty_sheet`, `redstone_circuit`, `diamond_circuit`, `reinforced_channel`, `nozzle`, `fuel_tank`, `nose_cone`, `oxygen_canister` |
| Machines (blocks) | `assembly_table`, `circuit_press`, `oxygen_collector` |
| Recipes (stubs) | Sheet / circuit progression, machine crafts, oxygen collector MACHINE output |
| Tick / energy | `CircuitPressLogic` (consumer → circuits), `OxygenCollectorLogic` (consumer → oxygen) |

### Remaining (explicit TODOs)

- Rockets, engines, life-support modules, suits, worldgen planets / moons
- Chemical / fusion reactors, GEO miners in space, Assembly Table 6×6 UI
- **World behaviour:** BlockEntity placement spawning logics, FE capability
- Crafting fidelity once Slimefun core materials exist
- Textures (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

```bash
./gradlew :galactifun:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```
