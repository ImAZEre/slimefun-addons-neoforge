# infinityexpansion

NeoForge port of [InfinityExpansion](https://github.com/Mooy1/InfinityExpansion) (upstream Mooy1 / Riley31415).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## Parity status (MT-289)

**NOT CLEAN** — fillable mechanics improved; independent confirm pending.

- **146** registered ids (`UpstreamIe.ALL`).
- Menu I/O machines (harvester, press, synthesizer, singularities, geo quarry, mob sim, quarries, gens, storage sync), shaped `findCrafting` recipes, strict obtainability probe (`IeStrictParityTest`).
- Remaining **PARTIAL** items documented in Project `docs/infinityexpansion-parity-check.md` (Infinity Forge 6×6, strainer multiblock, armor attribute pipeline, oscillator quarry bias, etc.).

## Build

```bash
./gradlew :infinityexpansion:test -Pslimefun.path=../slimefun4-neoforge --no-configuration-cache
```