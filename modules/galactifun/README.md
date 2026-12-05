# galactifun

NeoForge port of [Galactifun](https://github.com/Slimefun-Addon-Community/Galactifun).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Deepen catalog

**68** registered IDs: workshop/planet materials, launch/stargate blocks, and electric machines with logical tick/energy. First-slice IDs preserved (`oxygen_collector`, etc.).

| Kind | Count |
| --- | ---: |
| Materials | 49 |
| Machines (blocks) | 19 |
| Tick / energy logics | 7 |

Build:

```bash
./gradlew :galactifun:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```

Remaining: rockets-as-items, suits, planet worldgen behaviour, multiblock/GUI, BlockEntity spawn, resource pack.
