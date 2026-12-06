# foxymachines

NeoForge port of [FoxyMachines](https://github.com/GallowsDove/FoxyMachines) (upstream `GallowsDove/FoxyMachines`).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Deepen catalog (this branch)

Registers **84** Slimefun item IDs (upstream `Items.java` stacks plus first-slice deepen aliases), with Minecraft bindings, recipe stubs, and four logical electric consumers.

### First-slice IDs (retained)

`schematic`, `electric_motor_frame`, `heat_coil`, `stability_crystal`, `boosted_ingot`, `improved_part`, `electric_furnace`, `improvement_chamber`

### Upstream-facing additions

| Bucket | Examples |
| --- | --- |
| Materials | `damienium`, `demonic_ingot/plate`, `magic_lump_4/5`, shards, blood/bone/pixie mats, rails prep |
| Machines | `improvement_forge`, `electric_gold_refinery`, `potion_mixer`, forcefield trio, sacrificial altar blocks |
| Gear | swords, bow, armor, frames |
| Tools | staves, wands, fishing rod, `ghost_block_remover` |

### Tick / energy (logical only)

`ElectricFurnaceLogic`, `ImprovementChamberLogic`, `ElectricGoldRefineryLogic`, `PotionMixerLogic`

### Explicitly skipped

Dynamic `GHOST_BLOCK_*` Material family and `_UI_*` menu panes (cosmetic / ARR). One
`ghost_block_remover` is registered; forcefield engines seed gameplay ghosts into
`GhostBlockStore` for remover UX.

### Remaining (needs core API)

Chunk keep-alive, forcefield world barrier / FallingBlock entities, full altar depth beyond
catalyst deposit, tool/weapon world FX, textures (`slimefun-resourcepack`).

## Build

```bash
./gradlew :foxymachines:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```