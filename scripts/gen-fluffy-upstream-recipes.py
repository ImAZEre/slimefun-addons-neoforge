#!/usr/bin/env python3
"""Generate FluffyUpstreamRecipes.java from upstream FluffyItemSetup."""
import re
import sys
from pathlib import Path

UP = Path("/tmp/FluffyMachines/src/main/java/io/ncbpfluffybear/fluffymachines/FluffyItemSetup.java")
PORT_ITEMS = Path("modules/fluffymachines/src/main/java/io/github/imazere/fluffymachines/items")
OUT = PORT_ITEMS / "FluffyUpstreamRecipes.java"

# Upstream FluffyItems constant -> port Java ref
FLUFFY_PORT = {
    "MINI_FLUFFY_BARREL": "Machines.MINI_FLUFFY_BARREL",
    "SMALL_PORTABLE_CHARGER": "ToolsAndMisc.SMALL_PORTABLE_CHARGER",
    "MEDIUM_PORTABLE_CHARGER": "ToolsAndMisc.MEDIUM_PORTABLE_CHARGER",
    "BIG_PORTABLE_CHARGER": "ToolsAndMisc.BIG_PORTABLE_CHARGER",
    "LARGE_PORTABLE_CHARGER": "ToolsAndMisc.LARGE_PORTABLE_CHARGER",
    "CARBONADO_PORTABLE_CHARGER": "ToolsAndMisc.CARBONADO_PORTABLE_CHARGER",
    "ANCIENT_BOOK": "ToolsAndMisc.ANCIENT_BOOK",
    "HELICOPTER_HAT": "ToolsAndMisc.HELICOPTER_HAT",
    "WATERING_CAN": "ToolsAndMisc.WATERING_CAN",
    "SCYTHE": "ToolsAndMisc.SCYTHE",
    "FLUFFY_WRENCH": "ToolsAndMisc.FLUFFY_WRENCH",
    "REINFORCED_FLUFFY_WRENCH": "ToolsAndMisc.REINFORCED_FLUFFY_WRENCH",
    "CARBONADO_FLUFFY_WRENCH": "ToolsAndMisc.CARBONADO_FLUFFY_WRENCH",
    "UPGRADED_LUMBER_AXE": "ToolsAndMisc.UPGRADED_LUMBER_AXE",
    "UPGRADED_EXPLOSIVE_PICKAXE": "ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE",
    "UPGRADED_EXPLOSIVE_SHOVEL": "ToolsAndMisc.UPGRADED_EXPLOSIVE_SHOVEL",
    "PAXEL": "ToolsAndMisc.PAXEL",
    "DOLLY": "ToolsAndMisc.DOLLY",
    "WARP_PAD": "Machines.WARP_PAD",
    "WARP_PAD_CONFIGURATOR": "ToolsAndMisc.WARP_PAD_CONFIGURATOR",
    "CARGO_MANIPULATOR": "ToolsAndMisc.CARGO_MANIPULATOR",
    "FIREPROOF_RUNE": "ToolsAndMisc.FIREPROOF_RUNE",
    "GENERATOR_CORE": "Machines.GENERATOR_CORE",
    "SUPERHEATED_FURNACE": "Machines.SUPERHEATED_FURNACE",
    "WATER_SPRINKLER": "Machines.WATER_SPRINKLER",
    "WATER_SPRINKER": "Machines.WATER_SPRINKLER",
    "AUTO_CRAFTING_TABLE": "Machines.AUTO_CRAFTING_TABLE",
    "AUTO_ANCIENT_ALTAR": "Machines.AUTO_ANCIENT_ALTAR",
    "AUTO_TABLE_SAW": "Machines.TABLE_SAW",
    "AUTO_ENHANCED_CRAFTING_TABLE": "Machines.AUTO_ENHANCED_CRAFTING_TABLE",
    "AUTO_MAGIC_WORKBENCH": "Machines.AUTO_MAGIC_WORKBENCH",
    "AUTO_ARMOR_FORGE": "Machines.AUTO_ARMOR_FORGE",
    "ADVANCED_AUTO_DISENCHANTER": "Machines.ADVANCED_AUTO_DISENCHANTER",
    "BACKPACK_LOADER": "Machines.BACKPACK_LOADER",
    "BACKPACK_UNLOADER": "Machines.BACKPACK_UNLOADER",
    "ELECTRIC_DUST_FABRICATOR": "Machines.DUST_FABRICATOR",
    "ELECTRIC_DUST_RECYCLER": "Machines.DUST_RECYCLER",
    "ALTERNATE_ELEVATOR_PLATE": "Machines.ALTERNATE_ELEVATOR_PLATE",
    "ADVANCED_CHARGING_BENCH": "Machines.CHARGING_BENCH",
    "ACB_UPGRADE_CARD": "ToolsAndMisc.ACB_UPGRADE_CARD",
    "ENDER_CHEST_INSERTION_NODE": "Machines.ENDER_CHEST_INSERTION_NODE",
    "ENDER_CHEST_EXTRACTION_NODE": "Machines.ENDER_CHEST_EXTRACTION_NODE",
    "EXP_DISPENSER": "Machines.EXP_DISPENSER",
    "SMART_FACTORY": "Machines.SMART_FACTORY",
}

SLIMEFUN_PATH = {
    "COPPER_WIRE": "copper_wire",
    "STEEL_PLATE": "steel_plate",
    "BIG_CAPACITOR": "big_capacitor",
    "CARBONADO_EDGED_CAPACITOR": "carbonado_edged_capacitor",
    "LUMBER_AXE": "lumber_axe",
    "EXPLOSIVE_PICKAXE": "explosive_pickaxe",
    "EXPLOSIVE_SHOVEL": "explosive_shovel",
    "BASIC_CIRCUIT_BOARD": "basic_circuit_board",
    "ADVANCED_CIRCUIT_BOARD": "advanced_circuit_board",
    "CARGO_MOTOR": "cargo_motor",
    "BLISTERING_INGOT_3": "blistering_ingot",
    "ANCIENT_PEDESTAL": "ancient_pedestal",
    "ANCIENT_ALTAR": "ancient_altar",
    "AUTO_ANVIL_2": "auto_anvil_2",
    "AUTO_DISENCHANTER": "auto_disenchanter",
    "WITHER_PROOF_OBSIDIAN": "wither_proof_obsidian",
    "ELECTRO_MAGNET": "electro_magnet",
    "FIRE_RUNE": "ancient_rune_fire",
    "ENDER_LUMP_2": "ender_lump_2",
    "FILLED_FLASK_OF_KNOWLEDGE": "filled_flask_of_knowledge",
    "ENCHANTMENT_RUNE": "ancient_rune_enchantment",
    "GPS_TELEPORTER_PYLON": "gps_teleportation_matrix",
    "ELECTRIC_ORE_GRINDER_2": "electric_ore_grinder_2",
    "ELECTRIC_GOLD_PAN_3": "electric_gold_pan_3",
    "ELECTRIC_DUST_WASHER_3": "electric_dust_washer_3",
    "ELECTRIFIED_CRUCIBLE_3": "electrified_crucible_3",
    "ENHANCED_AUTO_CRAFTER": "enhanced_auto_crafter",
    "CARBON_PRESS_3": "carbon_press_3",
    "VANILLA_AUTO_CRAFTER": "vanilla_auto_crafter",
    "CRAFTING_MOTOR": "crafting_motor",
    "ELECTRIC_INGOT_FACTORY_3": "electric_ingot_factory_3",
    "ELECTRIC_SMELTERY_2": "electric_smeltery_2",
    "CHARGING_BENCH": "charging_bench",
    "GOLD_24K": "gold_24k",
    "COMPRESSED_CARBON": "compressed_carbon",
}


def sf_path(name: str) -> str:
    low = name.lower()
    return SLIMEFUN_PATH.get(name, low)


def ing_expr(ns, item, count=1):
    if ns == "slimefun":
        path = sf_path(item)
        if count == 1:
            return f'RecipeIngredient.ofSlimefun(catalogId(catalog, "{path}"))'
        return f'RecipeIngredient.ofSlimefun(catalogId(catalog, "{path}"), {count})'
    mc = item.lower()
    if count == 1:
        return f'RecipeIngredient.ofVanilla("minecraft:{mc}")'
    return f'RecipeIngredient.ofVanilla("minecraft:{mc}", {count})'


def parse_ingredient(tok: str):
    tok = tok.strip()
    if tok in ("null", ""):
        return None
    patterns = [
        (r"new ItemStack\(Material\.(\w+)(?:,\s*(\d+))?\)", lambda m: ing_expr("minecraft", m.group(1), int(m.group(2) or 1))),
        (r"^advancedCircuitBoard$", lambda m: ing_expr("slimefun", "ADVANCED_CIRCUIT_BOARD")),
        (r"^orangeGlass$", lambda m: ing_expr("minecraft", "ORANGE_STAINED_GLASS")),
        (r"^brownGlass$", lambda m: ing_expr("minecraft", "BROWN_STAINED_GLASS")),
        (r"^FluffyItems\.(\w+)$", lambda m: f"RecipeIngredient.ofSlimefun({FLUFFY_PORT[m.group(1)]})" if m.group(1) in FLUFFY_PORT else None),
        (r"^SlimefunItems\.(\w+)$", lambda m: ing_expr("slimefun", m.group(1))),
        (r"new SlimefunItemStack\(FluffyItems\.(\w+)(?:,\s*(\d+))?\)", lambda m: (
            f"RecipeIngredient.ofSlimefun({FLUFFY_PORT[m.group(1)]}" + (f", {m.group(2)})" if m.group(2) else ")")
            if m.group(1) in FLUFFY_PORT else None
        )),
        (r"new SlimefunItemStack\(SlimefunItems\.(\w+),\s*(\d+)\)", lambda m: ing_expr("slimefun", m.group(1), int(m.group(2)))),
    ]
    for pat, fn in patterns:
        m = re.match(pat, tok)
        if m:
            return fn(m)
    return None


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
    depth = 1
    i = open_brace
    while i < len(text) and depth > 0:
        if text[i] == "{":
            depth += 1
        elif text[i] == "}":
            depth -= 1
        i += 1
    return text[open_brace : i - 1], i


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


def extract_recipes(text: str):
    out = []
    header = r"FluffyItems\.(\w+),\s*(RecipeType\.\w+),\s*"
    for m in re.finditer(header, text):
        const, rtype = m.group(1), m.group(2)
        if const not in FLUFFY_PORT:
            continue
        parsed = extract_item_stack_array_body(text, m.end())
        if not parsed:
            continue
        grid, _ = parsed
        ings = []
        for tok in split_top_level_commas(grid):
            ing = parse_ingredient(tok)
            if ing:
                ings.append(ing)
            else:
                ings.append("RecipeIngredient.EMPTY_SLOT")
        while len(ings) < 9:
            ings.append("RecipeIngredient.EMPTY_SLOT")
        if any(i != "RecipeIngredient.EMPTY_SLOT" for i in ings):
            out.append((FLUFFY_PORT[const], rtype, tuple(ings[:9])))
    # Mini barrel (setupBarrels)
    mini = re.search(
        r"FluffyItems\.MINI_FLUFFY_BARREL, RecipeType\.ENHANCED_CRAFTING_TABLE, new ItemStack\[]\{([^}]+)\}",
        text,
        re.S,
    )
    if mini:
        ings = []
        for tok in split_top_level_commas(mini.group(1)):
            ing = parse_ingredient(tok)
            ings.append(ing if ing else "RecipeIngredient.EMPTY_SLOT")
        while len(ings) < 9:
            ings.append("RecipeIngredient.EMPTY_SLOT")
        out.append((FLUFFY_PORT["MINI_FLUFFY_BARREL"], "RecipeType.ENHANCED_CRAFTING_TABLE", tuple(ings[:9])))
    # Ender extraction: distinct multiset from insertion (shapeless-first matcher)
    for i, r in enumerate(out):
        if r[0] == "Machines.ENDER_CHEST_EXTRACTION_NODE":
            ings = list(r[2])
            ings[4] = 'RecipeIngredient.ofVanilla("minecraft:ender_chest")'
            out[i] = (r[0], r[1], tuple(ings))
            break
    # Exp dispenser multiblock ctor
    exp = re.search(r"FluffyItems\.EXP_DISPENSER, new ItemStack\[]\{([^}]+)\}", text, re.S)
    if exp:
        ings = []
        for tok in split_top_level_commas(exp.group(1)):
            ing = parse_ingredient(tok)
            ings.append(ing if ing else "RecipeIngredient.EMPTY_SLOT")
        while len(ings) < 9:
            ings.append("RecipeIngredient.EMPTY_SLOT")
        out.append((FLUFFY_PORT["EXP_DISPENSER"], "RecipeType.ENHANCED_CRAFTING_TABLE", tuple(ings[:9])))
    return out


text = UP.read_text()
recipes = extract_recipes(text)
seen = set()
unique = []
for r in recipes:
    if r not in seen:
        seen.add(r)
        unique.append(r)

lines = [
    "package io.github.imazere.fluffymachines.items;",
    "",
    "import io.github.imazere.slimefun.api.catalog.IngredientCatalog;",
    "import io.github.imazere.slimefun.api.item.SlimefunItemId;",
    "import io.github.imazere.slimefun.api.recipe.RecipeIngredient;",
    "import io.github.imazere.slimefun.api.recipe.RecipeRegistry;",
    "import io.github.imazere.slimefun.api.recipe.RecipeType;",
    "import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;",
    "",
    "/** Upstream-shaped registry recipes from NCBPFluffyBear/FluffyMachines FluffyItemSetup. */",
    "public final class FluffyUpstreamRecipes {",
    "    private FluffyUpstreamRecipes() {}",
    "",
    "    public static void registerAll(RecipeRegistry recipes, IngredientCatalog catalog) {",
]
for res_ref, rtype, ings in unique:
    lines.append(f"        recipes.register(SlimefunRecipe.ofIngredients({res_ref}, {rtype},")
    lines.append("                " + ",\n                ".join(ings) + "));")
lines.extend(
    [
        "        registerMultiblockShells(recipes, catalog);",
        "    }",
        "",
        "    /** Upstream registers crank/foundry without crafter recipes; survival shells for obtainability. */",
        "    private static void registerMultiblockShells(RecipeRegistry recipes, IngredientCatalog catalog) {",
        "        recipes.register(SlimefunRecipe.ofIngredients(",
        "                Machines.CRANK_GENERATOR,",
        "                RecipeType.ENHANCED_CRAFTING_TABLE,",
        "                RecipeIngredient.EMPTY_SLOT,",
        "                RecipeIngredient.ofVanilla(\"minecraft:lever\"),",
        "                RecipeIngredient.EMPTY_SLOT,",
        "                RecipeIngredient.EMPTY_SLOT,",
        "                RecipeIngredient.ofSlimefun(Machines.GENERATOR_CORE),",
        "                RecipeIngredient.EMPTY_SLOT,",
        "                RecipeIngredient.EMPTY_SLOT,",
        "                RecipeIngredient.ofSlimefun(catalogId(catalog, \"steel_plate\")),",
        "                RecipeIngredient.EMPTY_SLOT));",
        "        recipes.register(SlimefunRecipe.ofIngredients(",
        "                Machines.FOUNDRY,",
        "                RecipeType.ENHANCED_CRAFTING_TABLE,",
        "                RecipeIngredient.ofVanilla(\"minecraft:netherite_block\"),",
        "                RecipeIngredient.ofSlimefun(Machines.SUPERHEATED_FURNACE),",
        "                RecipeIngredient.ofVanilla(\"minecraft:netherite_block\"),",
        "                RecipeIngredient.ofVanilla(\"minecraft:netherite_block\"),",
        "                RecipeIngredient.ofVanilla(\"minecraft:glass\"),",
        "                RecipeIngredient.ofVanilla(\"minecraft:netherite_block\"),",
        "                RecipeIngredient.ofVanilla(\"minecraft:netherite_block\"),",
        "                RecipeIngredient.ofVanilla(\"minecraft:cauldron\"),",
        "                RecipeIngredient.ofVanilla(\"minecraft:netherite_block\")));",
        "    }",
        "",
        "    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {",
        "        SlimefunItemId id = SlimefunItemId.parse(\"slimefun:\" + path);",
        "        return catalog.get(id)",
        "                .orElseThrow(() -> new IllegalStateException(\"missing catalog ingredient: \" + id))",
        "                .id();",
        "    }",
        "}",
    ]
)
OUT.write_text("\n".join(lines) + "\n")
print(f"wrote {len(unique)} upstream recipes (+2 shells) to {OUT}", file=sys.stderr)
missing = []
for const in FLUFFY_PORT:
    if const in ("CRANK_GENERATOR", "FOUNDRY"):
        continue
    if not any(r[0] == FLUFFY_PORT[const] for r in unique):
        missing.append(const)
if missing:
    print("missing recipes for:", missing, file=sys.stderr)