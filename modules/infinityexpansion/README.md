# infinityexpansion

NeoForge port of [InfinityExpansion](https://github.com/Riley31415/InfinityExpansion) (upstream Mooy1 / Riley31415).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## This PR — first playable slice

Not a full addon. Only a coherent starter pack is registered:

### Ported (registered + Minecraft-bound)

| Kind | IDs (`infinityexpansion:…`) |
| --- | --- |
| Materials (items) | `void_bit`, `void_dust`, `void_ingot`, `magsteel`, `magsteel_plate`, `machine_circuit`, `machine_core`, `machine_plate`, `compressed_cobblestone_1`, `compressed_cobblestone_2` |
| Machines (blocks) | `void_harvester`, `cobble_press` |
| Recipe type | `infinityexpansion:void_harvester` |
| Recipes (stubs) | Void dust/ingot craft chains; MagSteel plate; Void Harvester / Cobble Press crafts (IE-only ingredients); Void Bit from Void Harvester; Cobble Press `cobble_1`→`cobble_2` |

Registration goes through core `SlimefunApi` + a module-local `MinecraftItemBridge` (same pattern as core bridge samples).

### Remaining (explicit TODOs)

- Rest of upstream materials (singularities, infinity ingot/circuit/core, strainers, ender essence, cobble 3–5, titanium / mythril / adamantite / magnonium, …)
- Full machine roster (farms, quarries, synthesizers, singularity constructor, …)
- Generators, gear, storage, mob data, infinity workbench, researches, guide groups
- **World behaviour:** BlockEntity tick, energy draw, machine inventories (core has no BlockEntity bridge yet)
- **Crafting fidelity:** recipes that need Slimefun core alloys (`MAGNESIUM_INGOT`, `STEEL_INGOT`, `GEO_MINER`, electric presses, …) once those exist in the NeoForge core
- Vanilla stack matching (e.g. 9 cobblestone → `compressed_cobblestone_1`)
- Textures / models (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))
- Upstream LiteXpansion / auto-update / Metrics hooks

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :infinityexpansion:build
```
