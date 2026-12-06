# galactifun

NeoForge port of [Galactifun](https://github.com/Slimefun-Addon-Community/Galactifun).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Deepen catalog

**102** registered IDs: workshop/planet materials, launch/stargate blocks, and electric machines with logical tick/energy. First-slice IDs preserved (`oxygen_collector`, etc.).

| Kind | Count |
| --- | ---: |
| Materials | 49 |
| Machines (blocks) | 19 |
| Tick / energy logics | 7 |

Build:

```bash
./gradlew :galactifun:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```

Wave 2 fidelity: protection tiers 2/3, gases×10, relics×2, hatch/fan/door/forcefield/salvager. Skips: ENGINE/REACTOR/COMPUTER_RELIC (upstream-unregistered). Remaining: planet worldgen FX, oxygen atmosphere, resource pack.
