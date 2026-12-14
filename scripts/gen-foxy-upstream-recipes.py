#!/usr/bin/env python3
"""Generate FoxyUpstreamRecipes.java from GallowsDove/FoxyMachines sources."""
import re
import sys
from pathlib import Path

UP = Path("/tmp/FoxyMachines/src/main/java")
PORT_ITEMS = Path("modules/foxymachines/src/main/java/io/github/imazere/foxymachines/items")
OUT = PORT_ITEMS.parent / "items" / "FoxyUpstreamRecipes.java"

port_map = {}
for jf in PORT_ITEMS.glob("*.java"):
    if jf.name in ("FoxyUpstreamRecipes.java", "UpstreamFoxyMachines.java"):
        continue
    text = jf.read_text()
    cls = jf.stem
    for m in re.finditer(r"public static final SlimefunItemId (\w+) = id\(\"([^\"]+)\"\)", text):
        port_map[m.group(1)] = (cls, m.group(2))

items_java = (UP / "me/gallowsdove/foxymachines/Items.java").read_text()
up_items = {}
for m in re.finditer(
    r'new SlimefunItemStack\(\s*\n\s*"([^"]+)"',
    items_java,
):
    pass
for m in re.finditer(r'public static final SlimefunItemStack (\w+) = new SlimefunItemStack\(\s*\n\s*"([^"]+)"', items_java):
    up_items[m.group(1)] = m.group(2).lower()
for m in re.finditer(r'public static final SlimefunItemStack (\w+) = new SlimefunItemStack\("([^"]+)"', items_java):
    up_items[m.group(1)] = m.group(2).lower()


def fn_const_to_port_ref(const: str):
    if const in port_map:
        cls, _p = port_map[const]
        return f"{cls}.{const}"
    sid = up_items.get(const)
    if sid:
        for c, (cls, p) in port_map.items():
            if p == sid.replace("-", "_"):
                return f"{cls}.{c}"
            if p == sid:
                return f"{cls}.{c}"
    return None


SF_SLUG = {
    "MAGIC_LUMP_3": "magic_lump_3",
    "LIGHTNING_RUNE": "lightning_rune",
}


def sf_path(name: str) -> str:
    if name in SF_SLUG:
        return SF_SLUG[name]
    return name.lower()


def ing_expr(ns, item, count=1):
    if ns == "slimefun":
        path = sf_path(item) if item.isupper() else item
        if count == 1:
            return f'RecipeIngredient.ofSlimefun(catalogId(catalog, "{path}"))'
        return f'RecipeIngredient.ofSlimefun(catalogId(catalog, "{path}"), {count})'
    if count == 1:
        return f'RecipeIngredient.ofVanilla("minecraft:{item}")'
    return f'RecipeIngredient.ofVanilla("minecraft:{item}", {count})'


def catalog_ing_helper():
    return """
    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id).orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id)).id();
    }
"""


def parse_ingredient(tok: str):
    tok = tok.strip()
    if tok == "null":
        return None
    patterns = [
        (
            r"new ItemStack\(Material\.(\w+)(?:,\s*(\d+))?\)",
            lambda m: ing_expr("minecraft", m.group(1).lower(), int(m.group(2) or 1)),
        ),
        (
            r"new SlimefunItemStack\(Items\.(\w+)(?:,\s*(\d+))?\)",
            lambda m: (
                f"RecipeIngredient.ofSlimefun({fn_const_to_port_ref(m.group(1))}"
                + (f", {m.group(2)})" if m.group(2) else ")")
                if fn_const_to_port_ref(m.group(1))
                else None
            ),
        ),
        (
            r"^Items\.(\w+)$",
            lambda m: (
                f"RecipeIngredient.ofSlimefun({fn_const_to_port_ref(m.group(1))})"
                if fn_const_to_port_ref(m.group(1))
                else None
            ),
        ),
        (
            r"^SlimefunItems\.(\w+)$",
            lambda m: ing_expr("slimefun", m.group(1)),
        ),
        (
            r"new SlimefunItemStack\(SlimefunItems\.(\w+),\s*(\d+)\)",
            lambda m: ing_expr("slimefun", m.group(1), int(m.group(2))),
        ),
        (r"SlimefunItems\.(\w+)", lambda m: ing_expr("slimefun", m.group(1))),
        (
            r"Items\.(\w+)",
            lambda m: (
                f"RecipeIngredient.ofSlimefun({fn_const_to_port_ref(m.group(1))})"
                if fn_const_to_port_ref(m.group(1))
                else None
            ),
        ),
    ]
    for pat, fn in patterns:
        m = re.match(pat, tok)
        if m:
            return fn(m)
    if "CustomItemStack" in tok or "Mob Drop" in tok or "Player Drop" in tok:
        return None
    return None


RTYPE_MAP = {
    "RecipeType.ENHANCED_CRAFTING_TABLE": "RecipeType.ENHANCED_CRAFTING_TABLE",
    "RecipeType.ANCIENT_ALTAR": "RecipeType.ANCIENT_ALTAR",
    "RecipeType.SMELTERY": "RecipeType.SMELTERY",
    "RecipeType.COMPRESSOR": "RecipeType.MACHINE",
    "RecipeType.ARMOR_FORGE": "RecipeType.ARMOR_FORGE",
    "RecipeType.MAGIC_WORKBENCH": "RecipeType.MAGIC_WORKBENCH",
    "RecipeType.GRIND_STONE": "RecipeType.GRIND_STONE",
}

SKIP_RTYPES = {
    "FoxyRecipeType.SACRIFICIAL_ALTAR",
    "FoxyRecipeType.FISHING",
    "FoxyRecipeType.QUEST",
    "FoxyRecipeType.CUSTOM_MOB_DROP",
}

ARRAY_PREFIX = "new ItemStack[]"


def extract_item_stack_array_body(text: str, start: int):
    if not text.startswith(ARRAY_PREFIX, start):
        return None
    i = start + len(ARRAY_PREFIX)
    while i < len(text) and text[i].isspace():
        i += 1
    if i >= len(text) or text[i] != "{":
        return None
    open_brace = i + 1
    i = open_brace
    depth = 1
    while i < len(text) and depth > 0:
        ch = text[i]
        if ch == "{":
            depth += 1
        elif ch == "}":
            depth -= 1
        i += 1
    if depth != 0:
        return None
    return text[open_brace : i - 1], i


def split_top_level_commas(text: str):
    parts = []
    depth = 0
    start = 0
    for i, ch in enumerate(text):
        if ch in "({[<":
            depth += 1
        elif ch in ")}]>":
            depth -= 1
        elif ch == "," and depth == 0:
            parts.append(text[start:i].strip())
            start = i + 1
    parts.append(text[start:].strip())
    return parts


def grid_to_ings(grid: str):
    ings = []
    for tok in split_top_level_commas(grid):
        if tok == "null":
            ings.append("RecipeIngredient.EMPTY_SLOT")
        else:
            ing = parse_ingredient(tok)
            ings.append(ing if ing else "RecipeIngredient.EMPTY_SLOT")
    if not any(i != "RecipeIngredient.EMPTY_SLOT" for i in ings):
        return None
    while len(ings) < 9:
        ings.append("RecipeIngredient.EMPTY_SLOT")
    return tuple(ings[:9])


def extract_from_text(text: str):
    out = []
    headers = [
        r"new \w+\([^,]*,\s*Items\.(\w+),\s*([\w.]+),\s*",
        r"new \w+\([^,]*,\s*[^,]+,\s*Items\.(\w+),\s*([\w.]+),\s*",
        r"super\([^,]*,\s*Items\.(\w+),\s*([\w.]+),\s*",
        r"new BoostedRail\(Items\.(\w+),\s*",
        r"new SacrificialAltarPiece\(Items\.(\w+),\s*",
        r"new CustomMobSpawnEgg\([^,]+,\s*\"[^\"]+\",\s*Items\.(\w+),\s*([\w.]+),\s*",
    ]
    for header in headers:
        for m in re.finditer(header, text):
            if header.startswith("new BoostedRail") or header.startswith("new SacrificialAltar"):
                res_const = m.group(1)
                rtype_java = "RecipeType.ENHANCED_CRAFTING_TABLE"
            else:
                res_const, rtype = m.group(1), m.group(2)
                if rtype in SKIP_RTYPES:
                    continue
                rtype_java = RTYPE_MAP.get(rtype)
                if not rtype_java:
                    continue
            parsed = extract_item_stack_array_body(text, m.end())
            if not parsed:
                continue
            grid, _end = parsed
            res_ref = fn_const_to_port_ref(res_const)
            if not res_ref:
                continue
            ings = grid_to_ings(grid)
            if ings:
                out.append((res_ref, rtype_java, ings))
    return out


recipes = []
for jf in UP.rglob("*.java"):
    recipes.extend(extract_from_text(jf.read_text()))

seen = set()
unique = []
for r in recipes:
    if r not in seen:
        seen.add(r)
        unique.append(r)

lines = [
    "package io.github.imazere.foxymachines.items;",
    "",
    "import io.github.imazere.foxymachines.items.Gear;",
    "import io.github.imazere.foxymachines.items.Machines;",
    "import io.github.imazere.foxymachines.items.Materials;",
    "import io.github.imazere.foxymachines.items.Tools;",
    "import io.github.imazere.foxymachines.machines.FoxyMachineRecipes;",
    "import io.github.imazere.slimefun.api.catalog.IngredientCatalog;",
    "import io.github.imazere.slimefun.api.item.SlimefunItemId;",
    "import io.github.imazere.slimefun.api.recipe.RecipeIngredient;",
    "import io.github.imazere.slimefun.api.recipe.RecipeRegistry;",
    "import io.github.imazere.slimefun.api.recipe.RecipeType;",
    "import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;",
    "",
    "/** Upstream-shaped recipes from GallowsDove/FoxyMachines (generated + hand tweaks). */",
    "public final class FoxyUpstreamRecipes {",
    "    private FoxyUpstreamRecipes() {}",
    "",
    "    public static void registerAll(RecipeRegistry recipes, IngredientCatalog catalog) {",
]
for res_ref, rtype_java, ings in sorted(unique, key=lambda x: x[0]):
    lines.append(f"        recipes.register(SlimefunRecipe.ofIngredients({res_ref}, {rtype_java},")
    lines.append("                " + ",\n                ".join(ings) + "));")

lines.append("        registerMachineMenuRecipes(recipes, catalog);")
lines.append("    }")
lines.append("")
lines.append("    static void registerMachineMenuRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {")
lines.append("        recipes.register(SlimefunRecipe.ofIngredients(")
lines.append("                Gear.ELUCIDATOR,")
lines.append("                Machines.IMPROVEMENT_FORGE_TYPE,")
lines.append("                RecipeIngredient.ofSlimefun(Materials.IMPROVEMENT_CORE),")
lines.append("                RecipeIngredient.ofSlimefun(Gear.CURSED_SWORD),")
lines.append("                RecipeIngredient.ofSlimefun(Gear.CELESTIAL_SWORD)));")
lines.append("        recipes.register(SlimefunRecipe.ofIngredients(")
lines.append("                Materials.PIXIE_DUST,")
lines.append("                Machines.POTION_MIXER_TYPE,")
lines.append("                RecipeIngredient.ofSlimefun(Materials.PIXIE_QUEEN_HEART),")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT));")
lines.append("        recipes.register(SlimefunRecipe.ofIngredients(")
lines.append("                Materials.VILE_SEEDS,")
lines.append("                Machines.POTION_MIXER_TYPE,")
lines.append("                RecipeIngredient.ofSlimefun(Materials.VILE_PUMPKIN),")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT,")
lines.append("                RecipeIngredient.EMPTY_SLOT));")
lines.append("    }")
lines.append(catalog_ing_helper())
lines.append("}")
OUT.write_text("\n".join(lines) + "\n")
print(f"wrote {len(unique)} grid recipes to {OUT}", file=sys.stderr)