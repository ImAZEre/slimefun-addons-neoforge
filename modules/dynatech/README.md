# dynatech

NeoForge port of [DynaTech](https://github.com/ProfElements/DynaTech) (upstream ProfElements).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Full catalog (this PR)

Ports essentially the entire upstream DynaTech item catalog into the NeoForge module with **logical** tick/energy behaviours via core `MachineTickScheduler` + `EnergyNetwork`. Deepen IDs retained for `hydro_turbine`, `growth_chamber_mk2`, and `energy_regulatory_circuit`. `food_generator` aligned to upstream (was deepen `culinary_generator`).

### Ported (registered + Minecraft-bound)

| Kind | Coverage |
| --- | --- |
| Materials | Machine cores, energy components, degraded mills, stainless/coke, bees, scraps, star dust, ghostly essence, livingrock/wood, fluid bottles/buckets |
| Generators | Water/wind/hydro/egg mills + turbines, chipping, culinary, stardust reactor |
| Machines | Full growth-chamber line (incl. ocean/nether/end MK1+MK2), hive, kitchen, orechid, weather, antigravity, wireless blocks, tesseract, etc. |
| Tools | Stimulator, flight gem, picnic baskets, bands, dimensional home, tesseract binder, upgrades, tanks |
| Tick / energy | Deepen logics + shared `GeneratorLogic` / `ConsumerLogic` for remaining electric machines |

### Remaining TODOs (world APIs)

See `/cursor/stores/.../internal/dt-full-catalog-gaps.md` (project store). Short list:

- Waterlogging / BlockEntity spawn for mills
- Bee scoop harvest + Material Hive inventories
- Wireless energy/item transfer + tesseract linking
- Player tools (angel gem flight, picnic auto-feed, dimensional home)
- Crafting fidelity once Slimefun core materials exist
- Textures (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :dynatech:build -Pslimefun.path=../slimefun4-neoforge
```
