# supreme

NeoForge port of [Supreme](https://github.com/Slimefun-Addon-Community/Supreme).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Deepen catalog (this PR)

Expands the first playable slice toward a fuller catalog: alloys/plates/thornium/cetrus/cores, quarries/forges/altars/collectors/gardens, generators/capacitors, and sample gear items. Logical tick/energy for key machines + generators.

### Coverage

| Kind | Count |
| --- | ---: |
| Registered items/blocks | 139 |
| Logical consumers | 8 (+ core forge / smeltery) |
| Logical generators | 4 |

First-slice IDs kept (`titanium_alloy`, `supreme_nugget`, cores, `core_forge`, …).

### Remaining (needs core API)

- Gear enchant/potion effects, multiblock fabricators, tech mutation behaviour
- Quarry world drops / inventories, BlockEntity spawn, FE on blocks
- Full card/gene/mob-tech trees, attribute bombs
- Textures → slimefun-resourcepack

## Build

```bash
./gradlew :supreme:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```
