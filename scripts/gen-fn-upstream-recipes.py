#!/usr/bin/env python3
import re
import sys
from pathlib import Path

UP = Path("/tmp/fn-upstream/src/main/java")
PORT_ITEMS = Path("modules/fnamplifications/src/main/java/io/github/imazere/fnamplifications/items")
OUT = PORT_ITEMS / "FnUpstreamRecipes.java"

port_map = {}
for jf in PORT_ITEMS.glob("*.java"):
    if jf.name == "FnUpstreamRecipes.java":
        continue
    text = jf.read_text()
    cls = jf.stem
    for m in re.finditer(r'public static final SlimefunItemId (\w+) = id\("([^"]+)"\)', text):
        port_map[m.group(1)] = (cls, m.group(2))

fnamp = (UP / "ne/fnfal113/fnamplifications/items/FNAmpItems.java").read_text()
up_items = {}
for m in re.finditer(
    r'public static final SlimefunItemStack (\w+) = new SlimefunItemStack\(\s*\n\s*"([^"]+)"', fnamp
):
    up_items[m.group(1)] = m.group(2).lower()
for m in re.finditer(r'public static final SlimefunItemStack (\w+) = new SlimefunItemStack\("([^"]+)"', fnamp):
    up_items[m.group(1)] = m.group(2).lower()


def fn_const_to_port_ref(const: str):
    if const in port_map:
        cls, _p = port_map[const]
        return f"{cls}.{const}"
    sid = up_items.get(const)
    if sid:
        for c, (cls, p) in port_map.items():
            if p == sid:
                return f"{cls}.{c}"
    return None


def ing_expr(ns, item, count=1):
    if ns == "slimefun":
        if count == 1:
            return f'RecipeIngredient.ofSlimefun(catalogId(catalog, "{item}"))'
        return f'RecipeIngredient.ofSlimefun(catalogId(catalog, "{item}"), {count})'
    if count == 1:
        return f'RecipeIngredient.ofVanilla("minecraft:{item}")'
    return f'RecipeIngredient.ofVanilla("minecraft:{item}", {count})'


VERSIONED = {
    "COPPER": ("slimefun", "copper_ingot", 1),
    "COPPER_BATTERY": ("slimefun", "battery", 1),
    "COPPER_BLOCK_INGOT": ("slimefun", "copper_ingot", 1),
    "AMETHYSTSHARD_IRON": ("minecraft", "iron_nugget", 1),
    "CALCITE_IRONINGOT": ("minecraft", "iron_ingot", 1),
    "ROD_BATTERY": ("slimefun", "battery", 1),
    "AMETHYSTCLUSTER_IRON": ("minecraft", "iron_ingot", 1),
    "AMETHYSTSHARD_IRONBLOCK": ("minecraft", "iron_block", 1),
}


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
            r"new SlimefunItemStack\(FNAmpItems\.(\w+)(?:,\s*(\d+))?\)",
            lambda m: (
                f"RecipeIngredient.ofSlimefun({fn_const_to_port_ref(m.group(1))}"
                + (f", {m.group(2)})" if m.group(2) else ")")
                if fn_const_to_port_ref(m.group(1))
                else None
            ),
        ),
        (
            r"^FNAmpItems\.(\w+)$",
            lambda m: (
                f"RecipeIngredient.ofSlimefun({fn_const_to_port_ref(m.group(1))})"
                if fn_const_to_port_ref(m.group(1))
                else None
            ),
        ),
        (
            r"^SlimefunItems\.(\w+)$",
            lambda m: ing_expr("slimefun", m.group(1).lower()),
        ),
        (
            r"new SlimefunItemStack\(SlimefunItems\.(\w+),\s*(\d+)\)",
            lambda m: ing_expr("slimefun", m.group(1).lower(), int(m.group(2))),
        ),
        (
            r"new CustomItemStack\(SlimefunItems\.(\w+),\s*(\d+)\)",
            lambda m: ing_expr("slimefun", m.group(1).lower(), int(m.group(2))),
        ),
        (r"SlimefunItems\.(\w+)", lambda m: ing_expr("slimefun", m.group(1).lower())),
        (
            r"FNAmpItems\.(\w+)",
            lambda m: (
                f"RecipeIngredient.ofSlimefun({fn_const_to_port_ref(m.group(1))})"
                if fn_const_to_port_ref(m.group(1))
                else None
            ),
        ),
        (
            r"FnItemRecipes\.VERSIONED_ITEMSTACK_(\w+)",
            lambda m: ing_expr(*VERSIONED[m.group(1)]) if m.group(1) in VERSIONED else None,
        ),
    ]
    for pat, fn in patterns:
        m = re.match(pat, tok)
        if m:
            return fn(m)
    return None


RTYPE_MAP = {
    "RecipeType.ENHANCED_CRAFTING_TABLE": "RecipeType.ENHANCED_CRAFTING_TABLE",
    "RecipeType.ANCIENT_ALTAR": "RecipeType.ANCIENT_ALTAR",
    "FnAssemblyStation.RECIPE_TYPE": "FnMachineRecipes.FN_ASSEMBLY",
    "FnScrapRecycler.RECIPE_TYPE": "FnMachineRecipes.FN_SCRAP_RECYCLE",
    "FnGemAltar.RECIPE_TYPE": "FnMachineRecipes.FN_GEM_BIND",
    "FnMagicAltar.RECIPE_TYPE": "FnMachineRecipes.FN_MAGIC_ALTAR",
    "FnMysteryStickAltar.RECIPE_TYPE": "FnMachineRecipes.FN_STICK_ALTAR",
    "ElectricMachineDowngrader.RECIPE_TYPE": "FnMachineRecipes.FN_DOWNGRADER",
}

ARRAY_PREFIX = "new ItemStack[]"


def array_body_start(text: str, start: int):
    if not text.startswith(ARRAY_PREFIX, start):
        return None
    i = start + len(ARRAY_PREFIX)
    while i < len(text) and text[i].isspace():
        i += 1
    if i >= len(text) or text[i] != "{":
        return None
    return i + 1


def split_top_level_commas(text: str):
  parts = []
  depth = 0
  start = 0
  for i, ch in enumerate(text):
      if ch in "({<":
          depth += 1
      elif ch in ")}>":
          depth -= 1
      elif ch == "," and depth == 0:
          parts.append(text[start:i].strip())
          start = i + 1
  parts.append(text[start:].strip())
  return parts


def extract_item_stack_array_body(text: str, start: int):
    """Return (body, end_index) for `new ItemStack[]{...}` starting at start, or None."""
    open_brace = array_body_start(text, start)
    if open_brace is None:
        return None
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
    body = text[open_brace:i - 1]
    return body, i


def iter_grid_recipes(text: str, header_re: str):
    for m in re.finditer(header_re, text, re.S):
        res_const, rtype = m.group(1), m.group(2)
        pos = m.end()
        parsed = extract_item_stack_array_body(text, pos)
        if not parsed:
            continue
        grid, _end = parsed
        yield res_const, rtype, grid


def extract_from_text(text: str):
    out = []
    header = r"new \w+\([^,]+,\s*(?:FNAmpItems\.\w+,\s*)?FNAmpItems\.(\w+),\s*([\w.]+),\s*"
    for res_const, rtype, grid in iter_grid_recipes(text, header):
        res_ref = fn_const_to_port_ref(res_const)
        rtype_java = RTYPE_MAP.get(rtype)
        if not res_ref or not rtype_java:
            continue
        ings = []
        for tok in split_top_level_commas(grid):
            if tok == "null":
                ings.append("RecipeIngredient.EMPTY_SLOT")
            else:
                ing = parse_ingredient(tok)
                if ing:
                    ings.append(ing)
                else:
                    ings.append("RecipeIngredient.EMPTY_SLOT")
        if any(i != "RecipeIngredient.EMPTY_SLOT" for i in ings):
            while len(ings) < 9:
                ings.append("RecipeIngredient.EMPTY_SLOT")
            out.append((res_ref, rtype_java, tuple(ings[:9])))
        if res_ref and len([x for x in ings if x != "RecipeIngredient.EMPTY_SLOT"]) and len(ings) != 9:
            print(f"warn {res_ref} ingredient slots={len(ings)}", file=sys.stderr)
    super_header = r"super\(FNAmpItems\.MULTIBLOCK,\s*FNAmpItems\.(\w+),\s*"
    for m in re.finditer(super_header, text):
        res_const = m.group(1)
        parsed = extract_item_stack_array_body(text, m.end())
        if not parsed:
            continue
        grid, _end = parsed
        res_ref = fn_const_to_port_ref(res_const)
        if not res_ref:
            continue
        ings = []
        for tok in split_top_level_commas(grid):
            if tok == "null":
                ings.append("RecipeIngredient.EMPTY_SLOT")
            else:
                ing = parse_ingredient(tok)
                if ing:
                    ings.append(ing)
                else:
                    ings.append("RecipeIngredient.EMPTY_SLOT")
        if any(i != "RecipeIngredient.EMPTY_SLOT" for i in ings):
            while len(ings) < 9:
                ings.append("RecipeIngredient.EMPTY_SLOT")
            out.append((res_ref, "RecipeType.ENHANCED_CRAFTING_TABLE", tuple(ings[:9])))

    unplace_header = r"new UnplaceableBlock\([^,]+,\s*FNAmpItems\.(\w+),\s*([\w.]+),\s*"
    for res_const, rtype, grid in iter_grid_recipes(text, unplace_header):
        res_ref = fn_const_to_port_ref(res_const)
        rtype_java = RTYPE_MAP.get(rtype)
        if not res_ref or not rtype_java:
            continue
        ings = []
        for tok in split_top_level_commas(grid):
            if tok == "null":
                ings.append("RecipeIngredient.EMPTY_SLOT")
            else:
                ing = parse_ingredient(tok)
                if ing:
                    ings.append(ing)
                else:
                    ings.append("RecipeIngredient.EMPTY_SLOT")
        if any(i != "RecipeIngredient.EMPTY_SLOT" for i in ings):
            while len(ings) < 9:
                ings.append("RecipeIngredient.EMPTY_SLOT")
            out.append((res_ref, rtype_java, tuple(ings[:9])))
        if res_ref and len([x for x in ings if x != "RecipeIngredient.EMPTY_SLOT"]) and len(ings) != 9:
            print(f"warn {res_ref} ingredient slots={len(ings)}", file=sys.stderr)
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
    "package io.github.imazere.fnamplifications.items;",
    "",
    "import io.github.imazere.fnamplifications.machines.FnMachineRecipes;",
    "import io.github.imazere.slimefun.api.catalog.IngredientCatalog;",
    "import io.github.imazere.slimefun.api.item.SlimefunItemId;",
    "import io.github.imazere.slimefun.api.recipe.RecipeIngredient;",
    "import io.github.imazere.slimefun.api.recipe.RecipeRegistry;",
    "import io.github.imazere.slimefun.api.recipe.RecipeType;",
    "import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;",
    "",
    "public final class FnUpstreamRecipes {",
    "    private FnUpstreamRecipes() {}",
    "",
    "    public static void registerAll(RecipeRegistry recipes, IngredientCatalog catalog) {",
]
for res_ref, rtype_java, ings in unique:
    lines.append(f"        recipes.register(SlimefunRecipe.ofIngredients({res_ref}, {rtype_java},")
    lines.append("                " + ",\n                ".join(ings) + "));")
lines.extend(
    [
        "    }",
        "",
        "    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {",
        '        String resolved = switch (path) {',
        '            case "air_rune" -> "ancient_rune_air";',
        '            case "earth_rune" -> "ancient_rune_earth";',
        '            case "ender_rune" -> "ancient_rune_ender";',
        '            case "fire_rune" -> "ancient_rune_fire";',
        '            case "lightning_rune" -> "ancient_rune_lightning";',
        '            case "enchantment_rune" -> "ancient_rune_enchantment";',
        '            case "rainbow_rune" -> "ancient_rune_rainbow";',
        '            case "water_rune" -> "ancient_rune_water";',
        '            case "soulbound_rune" -> "ancient_rune_soulbound";',
        '            case "villager_rune" -> "ancient_rune_villagers";',
        "            default -> path;",
        "        };",
        '        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + resolved);',
        '        return catalog.get(id).orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id)).id();',
        "    }",
        "}",
    ]
)
OUT.write_text("\n".join(lines) + "\n")
print(f"wrote {len(unique)} recipes to {OUT}", file=sys.stderr)