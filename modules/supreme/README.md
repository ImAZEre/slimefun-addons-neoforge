# supreme

NeoForge port of [Supreme](https://github.com/ydavidchen/Supreme) (upstream Supreme Slimefun addon).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## First playable slice (this PR)

High-tier cores/alloys + Core Forge / Supreme Smeltery with logical tick/energy.

### Ported (registered + Minecraft-bound)

| Kind | IDs (`supreme:…`) |
| --- | --- |
| Materials / components (items) | `titanium_alloy`, `supreme_nugget`, `core_of_nature`, `core_of_death`, `core_of_life`, `alloy_plate`, `supreme_dust`, `refined_core` |
| Machines (blocks) | `core_forge`, `supreme_smeltery`, `gear_fabricator` |
| Recipes (stubs) | Core progression, forge/smeltery MACHINE outputs |
| Tick / energy | `CoreForgeLogic` (consumer → refined cores), `SupremeSmelteryLogic` (consumer → alloys) |

### Remaining (explicit TODOs)

- Full supreme gear / armor / tool tiers
- Multi-block structures and rituals
- **World behaviour:** BlockEntity placement spawning logics, FE capability
- Crafting fidelity once Slimefun core materials exist
- Textures (use slimefun-resourcepack)

## Build

```bash
./gradlew :supreme:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```
