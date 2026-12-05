# dynatech

NeoForge port of [DynaTech](https://github.com/ProfElements/DynaTech) (upstream ProfElements).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Deepen slice (this PR)

Expands the first playable slice with higher cores, more machines, and **logical** tick/energy behaviours via core `MachineTickScheduler` + `EnergyNetwork`.

### Ported (registered + Minecraft-bound)

| Kind | IDs (`dynatech:…`) |
| --- | --- |
| Materials / components (items) | `wood/stone/iron/diamond/enchanted/ancient_machine_core`, `stainless_steel_ingot/rotor`, `energy_regulatory_circuit`, `bee`, `scoop` |
| Generators / machines (blocks) | `water_mill`, `wind_mill`, `hydro_turbine`, `culinary_generator`, `growth_chamber`, `growth_chamber_mk2`, `material_hive` |
| Recipes (stubs) | Core progression (wood→…→ancient), rotor / energy circuit, mill/turbine/chamber/hive crafts |
| Tick / energy | `WaterMillLogic`, `WindMillLogic`, `HydroTurbineLogic` (generators), `GrowthChamberLogic` MK1+MK2 (consumers) |

### Remaining (explicit TODOs)

- Degraded mills, egg mills, chipping/stardust reactors
- Growth chamber biome variants (ocean/nether/end), orechid, weather controller, antigravity bubble, wireless transfer/tesseract, kitchen auto-crafter
- Tools (picnic basket, angel gem, dimensional home, liquid tank, electrical stimulator, item bands)
- Robotic bees, star dust / meteors, vex gem integrations
- **World behaviour:** BlockEntity placement spawning logics, waterlogging for mills, FE capability, scoop harvest, plant inventories
- Crafting fidelity once Slimefun core materials exist
- Textures (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :dynatech:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```
