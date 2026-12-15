#!/usr/bin/env python3
"""Generate SupremeUpstreamRecipes.java from Slimefun-Addon-Community/Supreme."""
from __future__ import annotations

import re
import sys
from pathlib import Path

UP = Path(sys.argv[1] if len(sys.argv) > 1 else "/tmp/Supreme/src/main/java")
PORT_ROOT = Path("modules/supreme/src/main/java/io/github/imazere/supreme")
OUT = PORT_ROOT / "items" / "SupremeUpstreamRecipes.java"

SLIMEFUN_ALIASES = {
    "STAFF_WATER": "water_staff",
    "STAFF_FIRE": "fire_staff",
    "STAFF_WIND": "wind_staff",
    "STAFF_STORM": "storm_staff",
    "GOLD_24K": "gold_24k",
    "GOLD_16K": "gold_16k",
    "GOLD_4K": "gold_4k",
    "PROGRAMMABLE_ANDROID_MINER": "programmable_android_miner",
    "IRON_GOLEM_ASSEMBLER": "iron_golem_assembler",
    "WITHER_ASSEMBLER": "wither_assembler",
    "HEATED_PRESSURE_CHAMBER": "heated_pressure_chamber",
    "LARGE_CAPACITOR": "large_capacitor",
    "COAL_GENERATOR": "coal_generator",
    "GEO_MINER": "geo_miner",
    "ELECTRIC_SMELTERY": "electric_smeltery",
    "MAGIC_LUMP_2": "magic_lump_2",
    "ENDER_LUMP_2": "ender_lump_2",
    "STONE_CHUNK": "stone_chunk",
    "BLISTERING_INGOT_3": "blistering_ingot_3",
}


def strip_supreme_prefix(stack_id: str) -> str:
    s = stack_id
    if s.startswith("SUPREME_"):
        s = s[len("SUPREME_") :]
    return s.lower()


def resource_core_path(name: str) -> str | None:
    if name.startswith("RESOURCE_CORE_"):
        return "core_" + name[len("RESOURCE_CORE_") :].lower()
    return None


def split_commas(text: str) -> list[str]:
    parts: list[str] = []
    depth = 0
    start = 0
    for i, ch in enumerate(text):
        if ch in "({<[":
            depth += 1
        elif ch in ")}>]":
            depth -= 1
        elif ch == "," and depth == 0:
            parts.append(text[start:i].strip())
            start = i + 1
    parts.append(text[start:].strip())
    return parts


def load_port_map() -> dict[str, str]:
    by_path: dict[str, str] = {}
    for jf in PORT_ROOT.rglob("*.java"):
        if jf.name == "SupremeUpstreamRecipes.java":
            continue
        rel = jf.relative_to(PORT_ROOT)
        pkg = ".".join(rel.parts[:-1])
        cls = jf.stem
        qual = f"{pkg}.{cls}" if pkg else cls
        short = cls
        text = jf.read_text(encoding="utf-8")
        for m in re.finditer(r"public static final SlimefunItemId (\w+) = id\(\"([^\"]+)\"\)", text):
            by_path[m.group(2)] = f"{short}.{m.group(1)}"
    return by_path


def load_upstream_field_ids() -> dict[tuple[str, str], str]:
    """(simple_class_name, FIELD) -> upstream stack id string."""
    out: dict[tuple[str, str], str] = {}
    for jf in UP.rglob("*.java"):
        text = jf.read_text(encoding="utf-8", errors="replace")
        cls = jf.stem
        for m in re.finditer(
            r"public static final SlimefunItemStack (\w+) = new SupremeItemStack\(\"([^\"]+)\"",
            text,
        ):
            out[(cls, m.group(1))] = m.group(2)
        for m in re.finditer(
            r"public static final SlimefunItemStack (\w+) = new SupremeItemStack\(\"MOB_TECH",
            text,
        ):
            pass
        for m in re.finditer(
            r"public static final SlimefunItemStack (\w+) = new SupremeItemStack\(\"(MOB_[^\"]+)\"",
            text,
        ):
            out[(cls, m.group(1))] = m.group(2)
    return out


def load_recipe_grids() -> dict[tuple[str, str], list[str]]:
    """(class, RECIPE_FIELD) -> list of raw ingredient tokens (len 9)."""
    out: dict[tuple[str, str], list[str]] = {}
    pat = re.compile(
        r"public static final ItemStack\[\] (RECIPE_\w+) = (?:new ItemStack\[\])?\{([^}]*)\};",
        re.S,
    )
    for jf in UP.rglob("*.java"):
        text = jf.read_text(encoding="utf-8", errors="replace")
        cls = jf.stem
        for m in pat.finditer(text):
            grid = split_commas(m.group(2).strip())
            while len(grid) < 9:
                grid.append("null")
            out[(cls, m.group(1))] = grid[:9]
    return out


def load_registrations() -> dict[str, str]:
    """upstream stack id -> recipe type java expr."""
    rtype = {
        "registerSmeltery": "RecipeType.SMELTERY",
        "registerEnhancedCraft": "RecipeType.ENHANCED_CRAFTING_TABLE",
        "registerMagicalFabricator": "Machines.MAGICAL_FABRICATOR_TYPE",
        "registerCoreFabricator": "Machines.CORE_FORGE_TYPE",
        "registerGrindStone": "RecipeType.GRIND_STONE",
        "registerNullRecipe": "RecipeType.NULL",
    }
    out: dict[str, str] = {}
    for jf in UP.rglob("Setup*.java"):
        text = jf.read_text(encoding="utf-8", errors="replace")
        for reg, rt in rtype.items():
            for m in re.finditer(
                reg + r"\([^,]+?\.(\w+),\s*[^.]+?\.(RECIPE_\w+)",
                text,
            ):
                item_field = m.group(1)
                out[item_field] = rt
        # Machine .register( with RECIPE_ in constructor
        for m in re.finditer(
            r"RecipeType\.ENHANCED_CRAFTING_TABLE,\s*(\w+)\.(RECIPE_\w+)",
            text,
        ):
            recipe_ref = m.group(2)
            out[recipe_ref] = "RecipeType.ENHANCED_CRAFTING_TABLE"
        for m in re.finditer(
            r"RecipeType\.ENHANCED_CRAFTING_TABLE,\s*(\w+)\.(RECIPE_\w+)\)",
            text,
        ):
            out[m.group(2)] = "RecipeType.ENHANCED_CRAFTING_TABLE"
        # ForgeIngot without explicit RecipeType prefix
        for m in re.finditer(r",\s*(\w+)\.(RECIPE_\w+)\)\.setMachineIdentifier", text):
            out[m.group(2)] = "RecipeType.ENHANCED_CRAFTING_TABLE"
    return out


def field_to_path(field: str, stack_id: str) -> str:
    rc = resource_core_path(field)
    if rc:
        return rc
    return strip_supreme_prefix(stack_id)


def port_expr(path: str, port_by_path: dict[str, str]) -> str | None:
    if path in port_by_path:
        return port_by_path[path]
  # mobtech ids like simple_bee_0
    alt = path.replace("-", "_")
    if alt in port_by_path:
        return port_by_path[alt]
    return None


def parse_token(
    tok: str,
    field_ids: dict[tuple[str, str], str],
    port_by_path: dict[str, str],
) -> str | None:
    tok = tok.strip()
    if not tok or tok == "null":
        return None
    m = re.match(r"new ItemStack\(Material\.(\w+)(?:,\s*(\d+))?\)", tok)
    if m:
        mat = m.group(1).lower()
        cnt = int(m.group(2) or 1)
        if cnt == 1:
            return f'RecipeIngredient.ofVanilla("minecraft:{mat}")'
        return f'RecipeIngredient.ofVanilla("minecraft:{mat}", {cnt})'
    m = re.match(r"SlimefunItems\.(\w+)", tok)
    if m:
        item = m.group(1)
        path = SLIMEFUN_ALIASES.get(item, item.lower())
        return f'RecipeIngredient.ofSlimefun(SlimefunItemId.parse("slimefun:{path}"))'
    m = re.match(r"(\w+)\.(\w+)", tok)
    if m:
        cls, fld = m.group(1), m.group(2)
        sid = field_ids.get((cls, fld))
        if sid:
            path = field_to_path(fld, sid)
            pe = port_expr(path, port_by_path)
            if pe:
                return f"RecipeIngredient.ofSlimefun({pe})"
        if fld.startswith("RESOURCE_CORE_"):
            path = resource_core_path(fld)
            if path:
                pe = port_expr(path, port_by_path)
                if pe:
                    return f"RecipeIngredient.ofSlimefun({pe})"
    return None


def main() -> None:
    port_by_path = load_port_map()
    field_ids = load_upstream_field_ids()
    grids = load_recipe_grids()
    reg_by_item_field: dict[str, str] = load_registrations()

    # Map RECIPE_* -> result path via item field in same class
    recipe_entries: list[tuple[str, str, list[str]]] = []
    seen_paths: set[str] = set()

    for (cls, recipe_name), grid in sorted(grids.items()):
        item_field = recipe_name.replace("RECIPE_", "", 1)
        sid = field_ids.get((cls, item_field))
        if not sid and item_field.endswith("_MACHINE"):
            # ElectricX.RECIPE_ELECTRIC_CORE_MACHINE -> ELECTRIC_CORE_MACHINE field
            sid = field_ids.get((cls, item_field))
        if not sid:
            # try matching any field with same recipe suffix
            for (c, f), s in field_ids.items():
                if c == cls and f == item_field:
                    sid = s
                    break
        if not sid:
            continue
        path = field_to_path(item_field, sid)
        if path in seen_paths:
            continue
        pe = port_expr(path, port_by_path)
        if not pe:
            continue
        rt = reg_by_item_field.get(item_field) or reg_by_item_field.get(recipe_name)
        if not rt:
            rt = "RecipeType.ENHANCED_CRAFTING_TABLE"
        if rt == "RecipeType.NULL":
            continue
        ings: list[str] = []
        ok = True
        for tok in grid:
            ing = parse_token(tok, field_ids, port_by_path)
            if ing:
                ings.append(ing)
            else:
                ings.append("RecipeIngredient.EMPTY_SLOT")
        recipe_entries.append((pe, rt, ings))
        seen_paths.add(path)

    lines = [
        "package io.github.imazere.supreme.items;",
        "",
        "import java.util.Objects;",
        "",
        "import io.github.imazere.slimefun.api.catalog.IngredientCatalog;",
        "import io.github.imazere.slimefun.api.item.SlimefunItemId;",
        "import io.github.imazere.slimefun.api.recipe.RecipeIngredient;",
        "import io.github.imazere.slimefun.api.recipe.RecipeRegistry;",
        "import io.github.imazere.slimefun.api.recipe.RecipeType;",
        "import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;",
        "",
        "/** Upstream 9-slot grids (scripts/gen-supreme-upstream-recipes.py). */",
        "public final class SupremeUpstreamRecipes {",
        "    private SupremeUpstreamRecipes() {}",
        "",
        "    public static void registerAll(RecipeRegistry recipes, IngredientCatalog catalog) {",
        "        Objects.requireNonNull(catalog);",
    ]
    for result, rt, ings in recipe_entries:
        lines.append("        recipes.register(SlimefunRecipe.ofIngredients(")
        lines.append(f"                {result},")
        lines.append(f"                {rt},")
        for ing in ings:
            lines.append(f"                {ing},")
        # remove trailing comma on last ing
        lines[-1] = lines[-1].rstrip(",")
        lines.append("                ));")
    lines.append("    }")
    lines.append("")
    lines.append("}")

    OUT.write_text("\n".join(lines) + "\n", encoding="utf-8")
    print(f"Wrote {len(recipe_entries)} recipes to {OUT}")


if __name__ == "__main__":
    main()