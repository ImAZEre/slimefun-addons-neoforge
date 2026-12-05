# slimefunwarfare

NeoForge port of [SlimefunWarfare](https://github.com/Seggan/SlimefunWarfare).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge).

## Deepen slice

**90** registered ids: upstream-aligned catalog plus first-slice aliases (`gun_barrel`, `armory_bench`, …).

- Explosives/chem, slimesteel chain, guns (`gun_*`), ammo, power-suit armor items
- Machines: `air_liquefier`, `boominator_9000`, `ion_exchange_separator`, `meteor_attractor`, `elemental_reactor`, `element_forge`, `module_manipulator`, …
- Logical tick/energy: Bullet Press, Explosive Synthesizer, Air Liquefier

Combat, grenades, and suit energy still need core event/world APIs.

## Build

```bash
./gradlew :slimefunwarfare:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```
