#!/usr/bin/env python3
"""Generate EgUpstreamRecipes.java from upstream ExoticGarden sources."""
import re
import sys
from pathlib import Path

UP = Path("/tmp/eg-upstream/src/main/java")
PORT_ITEMS = Path("modules/exoticgarden/src/main/java/io/github/imazere/exoticgarden/items")
OUT = PORT_ITEMS / "EgUpstreamRecipes.java"

port_map: dict[str, tuple[str, str]] = {}
for jf in PORT_ITEMS.glob("*.java"):
    if jf.name in ("EgUpstreamRecipes.java", "EgIds.java", "UpstreamExoticGarden.java"):
        continue
    text = jf.read_text()
    cls = jf.stem
    for m in re.finditer(r"public static final SlimefunItemId (\w+) = EgIds\.id\(\"([^\"]+)\"\)", text):
        port_map[m.group(1)] = (cls, m.group(2))

SLIMEFUN_ALIASES = {
    "WHEAT_FLOUR": "wheat_flour",
    "HEAVY_CREAM": "heavy_cream",
    "GOLD_16K": "gold_16k",
    "GOLD_4K": "gold_4k",
    "COPPER_DUST": "copper_dust",
    "ALUMINUM_DUST": "aluminum_dust",
    "TIN_DUST": "tin_dust",
    "SILVER_DUST": "silver_dust",
    "LEAD_DUST": "lead_dust",
    "SALT": "salt",
    "CHEESE": "cheese",
}


def upstream_id_to_port_const(up_id: str):
    up_id = up_id.upper().replace(" ", "_")
    if up_id in port_map:
        cls, _ = port_map[up_id]
        return f"{cls}.{up_id}"
    snake = up_id.lower()
    for const, (cls, path) in port_map.items():
        if path == snake:
            return f"{cls}.{const}"
    return None


def ing_expr(ns: str, item: str, count: int = 1):
    if ns == "slimefun":
        path = SLIMEFUN_ALIASES.get(item, item.lower())
        if count == 1:
            return f'RecipeIngredient.ofSlimefun(catalogId(catalog, "{path}"))'
        return f'RecipeIngredient.ofSlimefun(catalogId(catalog, "{path}"), {count})'
    if count == 1:
        return f'RecipeIngredient.ofVanilla("minecraft:{item}")'
    return f'RecipeIngredient.ofVanilla("minecraft:{item}", {count})'


def parse_ingredient(tok: str):
    tok = tok.strip()
    if not tok or tok == "null":
        return None
    patterns = [
        (r"new ItemStack\(Material\.(\w+)(?:,\s*(\d+))?\)", lambda m: ing_expr("minecraft", m.group(1).lower(), int(m.group(2) or 1))),
        (
            r'getItem\("([^"]+)"\)',
            lambda m: (
                f"RecipeIngredient.ofSlimefun({upstream_id_to_port_const(m.group(1))})"
                if upstream_id_to_port_const(m.group(1))
                else None
            ),
        ),
        (r"^SlimefunItems\.(\w+)$", lambda m: ing_expr("slimefun", m.group(1))),
        (r"new SlimefunItemStack\(SlimefunItems\.(\w+),\s*(\d+)\)", lambda m: ing_expr("slimefun", m.group(1), int(m.group(2)))),
        (r"new CustomItemStack\(SlimefunItems\.(\w+),\s*(\d+)\)", lambda m: ing_expr("slimefun", m.group(1), int(m.group(2)))),
        (r"SlimefunItems\.(\w+)", lambda m: ing_expr("slimefun", m.group(1))),
    ]
    for pat, fn in patterns:
        m = re.match(pat, tok)
        if m:
            return fn(m)
    return None


RTYPE_MAP = {
    "RecipeType.ENHANCED_CRAFTING_TABLE": "RecipeType.ENHANCED_CRAFTING_TABLE",
    "RecipeType.GRIND_STONE": "RecipeType.GRIND_STONE",
    "RecipeType.JUICER": "Foods.JUICER",
    "ExoticGardenRecipeTypes.BREAKING_GRASS": "Foods.BREAKING_GRASS",
    "ExoticGardenRecipeTypes.HARVEST_BUSH": "Foods.HARVEST_BUSH",
    "ExoticGardenRecipeTypes.HARVEST_TREE": "Foods.HARVEST_TREE",
    "ExoticGardenRecipeTypes.KITCHEN": "Foods.KITCHEN",
}

ALLOWED_RTYPES = set(RTYPE_MAP.values())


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


def grid_to_ings(grid: str):
    ings = []
    for tok in split_top_level_commas(grid):
        if tok == "null":
            ings.append("RecipeIngredient.EMPTY_SLOT")
        else:
            ing = parse_ingredient(tok)
            ings.append(ing if ing else "RecipeIngredient.EMPTY_SLOT")
    while len(ings) < 9:
        ings.append("RecipeIngredient.EMPTY_SLOT")
    return tuple(ings[:9])


def extract_magical_plants(text: str):
    out = []
    patterns = [
        r'registerMagicalPlant\("([^"]+)",\s*new ItemStack\([^)]+\),\s*"[^"]+",\s*new ItemStack\[\]\s*\{([^}]*)\}',
        r'registerMagicalPlant\("([^"]+)",\s*SlimefunItems\.\w+,\s*"[^"]+",\s*new ItemStack\[\]\s*\{([^}]*)\}',
        r'registerMagicalPlant\("([^"]+)",\s*new CustomItemStack\(SlimefunItems\.\w+,\s*\d+\),\s*"[^"]+",\s*new ItemStack\[\]\s*\{([^}]*)\}',
    ]
    for pat in patterns:
        for m in re.finditer(pat, text, re.S):
            name = m.group(1).upper().replace(" ", "_")
            res_ref = upstream_id_to_port_const(name + "_PLANT")
            if not res_ref:
                continue
            ings = grid_to_ings(m.group(2))
            out.append((res_ref, "RecipeType.ENHANCED_CRAFTING_TABLE", ings))
    return out


def extract_recipe_blocks(text: str):
    """Find upstream result id, recipe type, and 9-slot grid within each .register(plugin) statement."""
    out = []
    for m in re.finditer(r"\.register\((?:plugin|this)\)", text):
        chunk = text[max(0, m.start() - 6000) : m.start()]
        def _rfind_ctor(hay: str, needle: str) -> int:
            pos = -1
            start = 0
            while True:
                i = hay.find(needle, start)
                if i < 0:
                    return pos
                if needle == "new SlimefunItem" and hay.startswith("new SlimefunItemStack", i):
                    start = i + 1
                    continue
                pos = i
                start = i + 1

        stmt_at = max(
            _rfind_ctor(chunk, "new CustomFood"),
            _rfind_ctor(chunk, "new SlimefunItem"),
            _rfind_ctor(chunk, "new Juice"),
            _rfind_ctor(chunk, "new BonemealableItem"),
            _rfind_ctor(chunk, "new Crook"),
            _rfind_ctor(chunk, "new GrassSeeds"),
            _rfind_ctor(chunk, "new ExoticGardenFruit"),
        )
        stmt = chunk[stmt_at if stmt_at >= 0 else 0 :]
        id_m = re.findall(r'SlimefunItemStack\("(\w+)"', stmt)
        res_id = id_m[-1] if id_m else None
        if "iceCube" in stmt:
            res_id = "ICE_CUBE"
        if "new CustomFood" in stmt:
            rtype = "ExoticGardenRecipeTypes.KITCHEN"
        else:
            rtype_m = re.findall(r"(RecipeType\.\w+|ExoticGardenRecipeTypes\.\w+)", stmt)
            if not rtype_m:
                continue
            rtype = rtype_m[-1]
        arr_m = re.findall(r"new ItemStack\[\]\s*\{([^}]*)\}\s*$", stmt, re.S)
        if not arr_m:
            arr_m = re.findall(r"new ItemStack\[\]\s*\{([^}]*)\}", stmt, re.S)
        if not arr_m:
            continue
        grid = arr_m[-1]
        if res_id and res_id.endswith("_SAPLING") is False:
            pass
        if "id + \"_SAPLING\"" in chunk and not res_id:
            tree_m = re.search(r'registerTree\("([^"]+)"', text[max(0, m.start() - 4000) : m.start()])
            if tree_m:
                res_id = tree_m.group(1).upper().replace(" ", "_") + "_SAPLING"
        if not res_id:
            continue
        res_ref = upstream_id_to_port_const(res_id)
        rtype_java = RTYPE_MAP.get(rtype)
        if not res_ref or not rtype_java or rtype_java not in ALLOWED_RTYPES:
            continue
        ings = grid_to_ings(grid)
        if any(i != "RecipeIngredient.EMPTY_SLOT" for i in ings):
            out.append((res_ref, rtype_java, ings))
    return out


recipes = []
for jf in [
    UP / "io/github/thebusybiscuit/exoticgarden/ExoticGarden.java",
    UP / "io/github/thebusybiscuit/exoticgarden/items/FoodRegistry.java",
    UP / "io/github/thebusybiscuit/exoticgarden/items/Kitchen.java",
]:
    if jf.exists():
        body = jf.read_text()
        block = extract_recipe_blocks(body)
        print(f"  {jf.name}: {len(block)}", file=sys.stderr)
        recipes.extend(block)
        if jf.name == "ExoticGarden.java":
            magical = extract_magical_plants(body)
            print(f"  magical: {len(magical)}", file=sys.stderr)
            recipes.extend(magical)

print(f"port_map={len(port_map)} raw recipes extracted: {len(recipes)}", file=sys.stderr)
seen = set()
unique = []
for r in recipes:
    if r not in seen:
        seen.add(r)
        unique.append(r)
lines = [
    "package io.github.imazere.exoticgarden.items;",
    "",
    "import io.github.imazere.slimefun.api.catalog.IngredientCatalog;",
    "import io.github.imazere.slimefun.api.item.SlimefunItemId;",
    "import io.github.imazere.slimefun.api.recipe.RecipeIngredient;",
    "import io.github.imazere.slimefun.api.recipe.RecipeRegistry;",
    "import io.github.imazere.slimefun.api.recipe.RecipeType;",
    "import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;",
    "",
    "/** Upstream-shaped 3×3 grids (scripts/gen-eg-upstream-recipes.py). */",
    "public final class EgUpstreamRecipes {",
    "    private EgUpstreamRecipes() {}",
    "",
    "    public static void registerAll(RecipeRegistry recipes, IngredientCatalog catalog) {",
]
grass_grid = (
    "RecipeIngredient.EMPTY_SLOT",
    "RecipeIngredient.EMPTY_SLOT",
    "RecipeIngredient.EMPTY_SLOT",
    "RecipeIngredient.EMPTY_SLOT",
    'RecipeIngredient.ofVanilla("minecraft:short_grass")',
    "RecipeIngredient.EMPTY_SLOT",
    "RecipeIngredient.EMPTY_SLOT",
    "RecipeIngredient.EMPTY_SLOT",
    "RecipeIngredient.EMPTY_SLOT",
)
for const, (cls, path) in sorted(port_map.items(), key=lambda x: x[1][1]):
    if path.endswith("_bush") or path.endswith("_sapling"):
        res_ref = f"{cls}.{const}"
        lines.append(f"        recipes.register(SlimefunRecipe.ofIngredients({res_ref}, Foods.BREAKING_GRASS,")
        lines.append("                " + ",\n                ".join(grass_grid) + "));")

for res_ref, rtype_java, ings in sorted(unique, key=lambda x: (x[1], x[0])):
    lines.append(f"        recipes.register(SlimefunRecipe.ofIngredients({res_ref}, {rtype_java},")
    lines.append("                " + ",\n                ".join(ings) + "));")
lines.extend(
    [
        "    }",
        "",
        "    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {",
        '        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);',
        '        return catalog.get(id).orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id)).id();',
        "    }",
        "}",
    ]
)
OUT.write_text("\n".join(lines) + "\n")
print(f"wrote {len(unique)} recipes to {OUT}", file=sys.stderr)