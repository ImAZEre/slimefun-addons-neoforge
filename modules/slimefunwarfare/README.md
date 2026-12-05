# slimefunwarfare

NeoForge port of [SlimefunWarfare](https://github.com/Seggan/SlimefunWarfare) (upstream Seggan/SlimefunWarfare).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## First playable slice (this PR)

Ballistics materials + Bullet Press / Explosive Synthesizer with logical tick/energy.

### Ported (registered + Minecraft-bound)

| Kind | IDs (`slimefunwarfare:…`) |
| --- | --- |
| Materials / components (items) | `gun_barrel`, `bullet_casing`, `gunpowder_charge`, `explosive_dust`, `reinforced_cloth`, `lead_ingot`, `steel_plate`, `scope_lens`, `basic_round`, `explosive_charge` |
| Machines (blocks) | `bullet_press`, `explosive_synthesizer`, `armory_bench` |
| Recipes (stubs) | Component crafts, press/synth MACHINE outputs |
| Tick / energy | `BulletPressLogic` (consumer → rounds), `ExplosiveSynthesizerLogic` (consumer → charges) |

### Remaining (explicit TODOs)

- Guns, turrets, suits, full ammo tiers
- World combat listeners / projectile entities
- **World behaviour:** BlockEntity placement spawning logics, FE capability
- Crafting fidelity once Slimefun core materials exist
- Textures (use slimefun-resourcepack)

## Build

```bash
./gradlew :slimefunwarfare:build -Pslimefun.path=/agent/repos/slimefun4-neoforge
```
