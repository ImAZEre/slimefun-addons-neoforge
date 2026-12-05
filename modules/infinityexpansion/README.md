# infinityexpansion

NeoForge port of [InfinityExpansion](https://github.com/Mooy1/InfinityExpansion) (upstream Mooy1 / Riley31415).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Full catalog (this PR)

Registers essentially the full upstream item/machine/recipe surface that fits the current Slimefun NeoForge API, with logical tick/energy for generators and consumers.

### Ported (registered + Minecraft-bound)

| Kind | Coverage |
| --- | --- |
| Materials | Void chain, machine components, alloys, cobble 1–5, infinity components, **all singularities**, strainers |
| Machines | Void/infinite harvesters, cobble press, synthesizer, constructors, farms/tree growers, bedrock, geo quarry, freezer, dust/ingot lines, uranium, decompressor, gear transformer, cobble/obsidian gens, stoneworks |
| Generators | Hydro (+reinforced), geothermal (+reinforced), solar panels (basic→infinity), infinity reactor |
| Gear | Armor, tools, matrix, shield, bow, vein-miner rune, ender flame |
| Storage | Forge + basic→infinity storage units |
| Blocks | Strainer base, advanced anvil, infinity workbench (+ recipe type) |
| Quarries | Basic→infinity quarries + diamond/redstone/lapis/quartz/emerald oscillators |
| Mob data | Empty card, infuser, chamber, **19** typed data cards |
| SF extensions | Advanced geo/smeltery/charger/enchanter/disenchanter/reactor, infinity charger/enchanter/disenchanter, void/infinity capacitors |
| Tick / energy | Void harvesters, cobble press, quarry, synthesizer, singularity constructor, virtual farm, geo quarry, mob sim; **all 10** generators; void/infinity capacitors as `CAPACITOR` nodes |

### Remaining gaps (need core / world API)

See the project store gap list `internal/ie-full-catalog-gaps.md`. Short version:

- World BlockEntity spawn, machine inventories, FE on blocks
- Infinity Workbench 6×6 UI, strainer multi-block, storage unit networks
- Gear combat/enchants, mob-sim drops, oscillator-biased quarry rolls
- Crafting fidelity vs Slimefun-core alloys once those exist
- Researches / guide groups, textures (resource pack)

## Build

```bash
./gradlew :infinityexpansion:build -Pslimefun.path=../slimefun4-neoforge
```
