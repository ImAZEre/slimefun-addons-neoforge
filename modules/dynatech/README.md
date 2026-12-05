# dynatech

NeoForge port of [DynaTech](https://github.com/ProfElements/DynaTech) (upstream ProfElements).

Depends on [slimefun4-neoforge](https://github.com/ImAZEre/slimefun4-neoforge) (MC **26.3** / NeoForge **26.3.0.119**).

## This PR — first playable slice

Not a full addon. Only a coherent starter pack is registered:

### Ported (registered + Minecraft-bound)

| Kind | IDs (`dynatech:…`) |
| --- | --- |
| Materials / components (items) | `wood_machine_core`, `stone_machine_core`, `iron_machine_core`, `stainless_steel_ingot`, `stainless_steel_rotor`, `bee`, `scoop` |
| Generators / machines (blocks) | `water_mill`, `wind_mill`, `growth_chamber` |
| Recipes (stubs) | Core progression, rotor craft, scoop→bee, generator/chamber crafts |

Registration goes through core `SlimefunApi` + a module-local `MinecraftItemBridge` (same pattern as other wave-1 first slices).

### Remaining (explicit TODOs)

- Higher cores (diamond/enchanted/ancient), energy components, degraded mills
- Rest of generators (hydro turbine, egg mills, culinary/chipping/stardust reactors)
- Growth chamber variants (ocean/nether/end + MK2), material hive, orechid, weather controller, antigravity bubble, wireless transfer/tesseract, kitchen auto-crafter, …
- Tools (picnic basket, angel gem, dimensional home, liquid tank, electrical stimulator, item bands)
- Robotic bees, star dust / meteors, vex gem integrations
- **World behaviour:** energy gen, waterlogging, growth ticks, scoop harvest
- Crafting fidelity once Slimefun core materials exist
- Textures (use [slimefun-resourcepack](https://github.com/ImAZEre/slimefun-resourcepack))

## Build

From the monorepo root (with composite core checkout):

```bash
./gradlew :dynatech:build
```
