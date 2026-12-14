#!/usr/bin/env python3
"""Generate GastroFood edibles + effects from upstream GastroStacks / ItemSetup."""

from __future__ import annotations

import re
from pathlib import Path

UP = Path("/tmp/gastronomicon-upstream/src/main/java")
PORT = Path("modules/gastronomicon/src/main/java/io/github/imazere/gastronomicon")
ITEMS = PORT / "items"
STACKS = (UP / "io/github/schntgaispock/gastronomicon/core/slimefun/GastroStacks.java").read_text()
SETUP = (UP / "io/github/schntgaispock/gastronomicon/core/setup/ItemSetup.java").read_text()

PORT_IDS: dict[str, tuple[str, str]] = {}
for jf in ITEMS.glob("*.java"):
    if jf.name.startswith("Gastro") or jf.name.startswith("Upstream"):
        continue
    text = jf.read_text()
    cls = jf.stem
    for m in re.finditer(
        r"public static final SlimefunItemId (\w+) = GastroIds\.id\(\"([^\"]+)\"\)", text
    ):
        PORT_IDS[m.group(2)] = (cls, m.group(1))
        PORT_IDS[m.group(1)] = (cls, m.group(1))

PORT_IDS["chicken_noodle_soup_with_bok_hoy"] = PORT_IDS["chicken_noodle_soup_with_bok_choy"]

POTION_MAP = {
    "INCREASE_DAMAGE": "minecraft:strength",
    "DAMAGE_RESISTANCE": "minecraft:resistance",
    "REGENERATION": "minecraft:regeneration",
    "SPEED": "minecraft:speed",
    "ABSORPTION": "minecraft:absorption",
    "SATURATION": "minecraft:saturation",
    "NIGHT_VISION": "minecraft:night_vision",
    "GLOWING": "minecraft:glowing",
    "JUMP": "minecraft:jump_boost",
    "FAST_DIGGING": "minecraft:haste",
    "SLOW": "minecraft:slowness",
    "SLOW_DIGGING": "minecraft:mining_fatigue",
    "CONFUSION": "minecraft:nausea",
    "BLINDNESS": "minecraft:blindness",
    "DARKNESS": "minecraft:darkness",
    "HUNGER": "minecraft:hunger",
    "WEAKNESS": "minecraft:weakness",
    "POISON": "minecraft:poison",
    "WITHER": "minecraft:wither",
    "LEVITATION": "minecraft:levitation",
    "SLOW_FALLING": "minecraft:slow_falling",
    "FIRE_RESISTANCE": "minecraft:fire_resistance",
    "WATER_BREATHING": "minecraft:water_breathing",
    "INVISIBILITY": "minecraft:invisibility",
}


def gn_path(const: str) -> str:
    if const == "CHICKEN_NOODLE_SOUP_WITH_BOK_HOY":
        return "chicken_noodle_soup_with_bok_choy"
    return const.lower()


def port_ref(path: str) -> str | None:
    hit = PORT_IDS.get(path)
    if hit:
        return f"{hit[0]}.{hit[1]}"
    return None


def split_top(s: str) -> list[str]:
    out, buf, depth = [], [], 0
    for ch in s:
        if ch == "(":
            depth += 1
            buf.append(ch)
        elif ch == ")":
            depth -= 1
            buf.append(ch)
        elif ch == "," and depth == 0:
            tok = "".join(buf).strip()
            if tok:
                out.append(tok)
            buf = []
        else:
            buf.append(ch)
    tok = "".join(buf).strip()
    if tok:
        out.append(tok)
    return out


def extract_effects_raw(body: str) -> str | None:
    m = re.search(r"\.effects\s*\(", body)
    if not m:
        return None
    i = m.end()
    depth = 1
    buf = []
    while i < len(body) and depth:
        ch = body[i]
        if ch == "(":
            depth += 1
            buf.append(ch)
        elif ch == ")":
            depth -= 1
            if depth:
                buf.append(ch)
        else:
            buf.append(ch)
        i += 1
    return "".join(buf).strip()


def parse_one_effect(expr: str, chance: float = 1.0) -> list[dict]:
    expr = expr.strip().rstrip(",")
    m = re.fullmatch(
        r"FoodEffect\.chanceOf\((.*),\s*([0-9.]+)\)", expr, re.S
    )
    if m:
        return parse_one_effect(m.group(1).strip(), chance * float(m.group(2)))
    m = re.fullmatch(r"FoodEffect\.heal\((\d+)\)", expr)
    if m:
        return [{"kind": "heal", "amount": int(m.group(1)), "chance": chance}]
    m = re.fullmatch(r"FoodEffect\.warm\((\d+)\)", expr)
    if m:
        return [{"kind": "warm", "amount": int(m.group(1)), "chance": chance}]
    m = re.fullmatch(r"FoodEffect\.teleport\((\d+)\)", expr)
    if m:
        return [{"kind": "teleport", "radius": int(m.group(1)), "chance": chance}]
    m = re.fullmatch(
        r"FoodEffect\.removePotionEffect\(PotionEffectType\.(\w+)\)", expr
    )
    if m:
        return [{"kind": "remove", "potion": POTION_MAP[m.group(1)], "chance": chance}]
    m = re.fullmatch(
        r"FoodEffect\.(positive|negative)PotionEffect\(PotionEffectType\.(\w+)\s*,\s*(\d+)(?:\s*,\s*(\d+))?\)",
        expr,
    )
    if m:
        amp = int(m.group(4) or 0)
        return [
            {
                "kind": "potion",
                "potion": POTION_MAP[m.group(2)],
                "seconds": int(m.group(3)),
                "amp": amp,
                "chance": chance,
            }
        ]
    raise ValueError(f"unparsed effect: {expr}")


def flatten_versioned_effects(raw: str) -> str:
    """Keep the Minecraft 1.19+ branch of version-gated FoodEffect arrays."""
    m = re.search(
        r"Slimefun\.getMinecraftVersion\(\)\.isAtLeast\([^)]+\)\s*\?\s*new FoodEffect\[\]\s*\{([\s\S]*?)\}\s*:\s*new FoodEffect\[\]\s*\{[\s\S]*?\}",
        raw,
    )
    if m:
        return m.group(1).strip()
    return raw


def parse_effects(raw: str | None) -> list[dict]:
    if not raw:
        return []
    raw = flatten_versioned_effects(raw)
    out = []
    for tok in split_top(raw):
        if tok:
            out.extend(parse_one_effect(tok))
    return out


def food_stacks() -> dict[str, dict]:
    foods = {}
    for m in re.finditer(
        r"public static final FoodItemStack (\w+) = new FoodItemStackBuilder\(\)([\s\S]*?)\.build\(\);",
        STACKS,
    ):
        const, body = m.group(1), m.group(2)
        path = gn_path(const)
        foods[const] = {
            "const": const,
            "path": path,
            "ref": port_ref(path),
            "effects": parse_effects(extract_effects_raw(body)),
        }
    return foods


def gastro_food_consts() -> list[str]:
    return re.findall(
        r"new GastroFoodBuilder\(\)[\s\S]*?\.item\(GastroStacks\.(\w+)\)", SETUP
    )


def java_potion_effect(eff: dict) -> str:
    ticks = eff["seconds"] * 20
    chance = eff["chance"]
    if chance == 1.0:
        return f'builder.effect(FoodEffect.of("{eff["potion"]}", {ticks}, {eff["amp"]}));'
    return (
        f'builder.effect(new FoodEffect("{eff["potion"]}", {ticks}, {eff["amp"]}, {chance}f));'
    )


def java_special(eff: dict) -> str:
    kind = eff["kind"]
    chance = eff["chance"]
    prefix = ""
    suffix = ""
    if chance != 1.0:
        prefix = f"if (player.getRandom().nextFloat() <= {chance}f) {{ "
        suffix = " }"
    if kind == "heal":
        return f"{prefix}heal(player, {eff['amount']}, perfect);{suffix}"
    if kind == "warm":
        return f"{prefix}warm(player, {eff['amount']}, perfect);{suffix}"
    if kind == "teleport":
        return f"{prefix}teleport(player, {eff['radius']}, perfect);{suffix}"
    if kind == "remove":
        return f'{prefix}removeEffect(player, "{eff["potion"]}");{suffix}'
    raise ValueError(kind)


def main() -> None:
    stacks = food_stacks()
    edibles = gastro_food_consts()
    missing = [c for c in edibles if not stacks[c]["ref"]]
    if missing:
        raise SystemExit(f"missing port refs: {missing}")

    # FoodComponent potions
    potion_cases = []
    extra_cases = []
    for const in edibles:
        info = stacks[const]
        potions = [e for e in info["effects"] if e["kind"] == "potion"]
        specials = [e for e in info["effects"] if e["kind"] != "potion"]
        path = info["path"]
        if potions:
            lines = "\n".join("                " + java_potion_effect(e) for e in potions)
            potion_cases.append(f'            case "{path}" -> {{\n{lines}\n            }}')
        if specials:
            lines = "\n".join("                " + java_special(e) for e in specials)
            extra_cases.append(f'            case "{path}" -> {{\n{lines}\n            }}')

    edible_refs = [stacks[c]["ref"] for c in edibles]
    edible_refs.append("Foods.FRIED_CALAMARI")  # port extra FoodItemStack
    edible_java = ",\n            ".join(edible_refs)

    effects_java = f'''package io.github.imazere.gastronomicon.food;

import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import io.github.imazere.slimefun.api.food.FoodComponent;
import io.github.imazere.slimefun.api.food.FoodEffect;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Upstream GastroStacks food effects (SchnTgaiSpock/Gastronomicon FoodEffect).
 * Potions go on {{@link FoodComponent}}; heal/warm/teleport/remove run at eat time.
 */
public final class GastroUpstreamFoodEffects {{
    private static final double PERFECT_HEALTH = 1.25;
    private static final double PERFECT_WARM = 1.5;
    private static final double PERFECT_TELEPORT = 1.25;

    private GastroUpstreamFoodEffects() {{}}

    public static void registerEffects(FoodComponent.Builder builder, SlimefunItemId id) {{
        Objects.requireNonNull(builder);
        switch (id.path()) {{
{chr(10).join(potion_cases)}
            default -> {{}}
        }}
    }}

    public static void applyExtras(Player player, SlimefunItemId id, boolean perfect) {{
        switch (id.path()) {{
{chr(10).join(extra_cases)}
            default -> {{}}
        }}
    }}

    /** @deprecated use {{@link #applyExtras(Player, SlimefunItemId, boolean)}} */
    public static void applyExtras(Player player, SlimefunItemId id) {{
        applyExtras(player, id, false);
    }}

    private static void heal(Player player, int health, boolean perfect) {{
        int amount = Math.max(health, 1);
        if (perfect) {{
            amount = (int) Math.ceil(amount * PERFECT_HEALTH);
        }}
        player.heal((float) amount);
    }}

    private static void warm(Player player, int ticks, boolean perfect) {{
        int amount = Math.max(ticks, 1);
        if (perfect) {{
            amount = (int) Math.ceil(amount * PERFECT_WARM);
        }}
        player.setTicksFrozen(Math.max(player.getTicksFrozen() - amount, 0));
    }}

    private static void teleport(Player player, int radius, boolean perfect) {{
        int r = Mth.clamp(radius, 1, 10);
        if (perfect) {{
            r = (int) Math.ceil(r * PERFECT_TELEPORT);
        }}
        Level level = player.level();
        RandomSource random = player.getRandom();
        BlockPos origin = player.blockPosition();
        int tries = 10 + r * r * r;
        for (int i = 0; i < tries; i++) {{
            int x = origin.getX() + random.nextInt(r);
            int y = origin.getY() + random.nextInt(r);
            int z = origin.getZ() + random.nextInt(r);
            BlockPos feet = new BlockPos(x, y, z);
            BlockState below = level.getBlockState(feet.below());
            if (below.isSolid()
                    && level.getBlockState(feet).isAir()
                    && level.getBlockState(feet.above()).isAir()) {{
                Vec3 facing = player.getLookAngle();
                player.teleportTo(x + 0.5, y, z + 0.5);
                player.setYRot(player.getYRot());
                player.setXRot(player.getXRot());
                player.setDeltaMovement(facing.x * 0, player.getDeltaMovement().y, facing.z * 0);
                level.playSound(null, player.blockPosition(), SoundEvents.ENDERMAN_TELEPORT,
                        SoundSource.PLAYERS, 1.0f, 1.0f);
                return;
            }}
        }}
        level.playSound(null, player.blockPosition(), SoundEvents.ENDERMITE_AMBIENT,
                SoundSource.PLAYERS, 1.0f, 1.0f);
    }}

    private static void removeEffect(Player player, String potionId) {{
        BuiltInRegistries.MOB_EFFECT.get(Identifier.parse(potionId)).ifPresent(player::removeEffect);
    }}
}}
'''
    # keep unused Holder import? remove it
    effects_java = effects_java.replace("import net.minecraft.core.Holder;\n", "")
    effects_java = effects_java.replace("import net.minecraft.world.effect.MobEffect;\n", "")

    (PORT / "food" / "GastroUpstreamFoodEffects.java").write_text(effects_java)

    edibles_java = f'''package io.github.imazere.gastronomicon.food;

import java.util.Set;

import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream GastroFoodBuilder roster (135) plus port extra fried calamari. */
public final class GastroFoodEdibles {{
    public static final Set<SlimefunItemId> IDS = Set.of(
            {edible_java});

    private GastroFoodEdibles() {{}}

    public static boolean isEdible(SlimefunItemId id) {{
        return IDS.contains(id);
    }}
}}
'''
    (PORT / "food" / "GastroFoodEdibles.java").write_text(edibles_java)
    print("edibles", len(edibles) + 1)
    print("potion cases", len(potion_cases), "extra cases", len(extra_cases))


if __name__ == "__main__":
    main()
