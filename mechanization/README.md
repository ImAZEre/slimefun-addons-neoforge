# Mechanization (NeoForge) - separate stack

Isolated NeoForge port of [ICY105/Mechanization](https://github.com/ICY105/Mechanization)
(technology datapack: energy, 60+ machines, 250+ items, nuclear, assembly/MSS).

## Layout choice

**Preferred:** dedicated GitHub repo `ImAZEre/mechanization-neoforge` with its own release cadence.

**This PR:** isolated **top-level** Gradle module `mechanization/` inside
`slimefun-addons-neoforge` (not under `modules/` Wave peers) because
`gh repo create` is blocked for the Cursor GitHub App (`createRepository`).

- Own Maven coordinates: `io.github.imazere.mechanization:mechanization`
- Own version property: `mechanization_version`
- Own publish task / release story
- Explicitly **not** a Wave 1-3 addon peer

When a user PAT can create repos, split this directory into
`https://github.com/ImAZEre/mechanization-neoforge` without changing the mod id.

## Build

```bash
# from monorepo root, with slimefun4-neoforge sibling or -Pslimefun.path
./gradlew :mechanization:build -Pslimefun.path=/path/to/slimefun4-neoforge
```

## Catalog

Registers base materials, machines, gadgets, nuclear, and assembly against the
slimefun4-neoforge core API (items, recipes, tick/energy, MachineDefinition place->BE,
BlockMenu presets, guide groups, reactor multiblock, listeners).

## Runtime parity (datapack-aligned)

- **Energy:** copper / conductive / super-conductive cables as `CONNECTOR` nodes with
  datapack transfer rates (256 / 2048 / max-int), multi-hop loss, neighbor auto-link,
  tick-time `MechEnergyDistributor`, steam-fed generator, and energy-relay path push
- **Fluids:** typed pipe edges + heat-exchanger ↔ steam-condenser steam loop; molten vial
  `PortableFluidContents` caps at 1000 mB + `Capabilities.Fluid.ITEM` vial events
- **MSS:** shared storage pool, item-filter whitelist, item-pipe reachability to drive bay / terminal
- **Nuclear:** fuel / control-rod / coolant / steam / radiation / spent-rod + radial heat rings /
  neutron flux / meltdown grief config on reactor core
- **Recipes:** alloy / arc / grinder / casting / centrifuge books + `ProcessingConsumerLogic` place→BE
- **Gadgets:** jetpack thrust, drill break-speed / area-mine offsets, EPAC shot drain via core `ItemCharge`
- **Worldgen:** tin / titanium / uranium ore defs (Y aligned to datapack) + logical chunk-scan helper
- **GUI:** arc / casting / charging-station presets + logical `MechMenuSync` + charging-station ItemCharge ticks
