#!/usr/bin/env python3
"""Generate Gastronomicon recipes from upstream SchnTgaiSpock/Gastronomicon ItemSetup."""

from __future__ import annotations

import re
from collections import defaultdict
from pathlib import Path

UP = Path("/tmp/gastronomicon-upstream/src/main/java")
PORT = Path("modules/gastronomicon/src/main/java/io/github/imazere/gastronomicon")
ITEMS = PORT / "items"
OUT_RECIPES = ITEMS / "GastroUpstreamRecipes.java"
OUT_META = PORT / "machines" / "GastroRecipeMeta.java"
OUT_VANILLA = Path(
    "modules/gastronomicon/src/test/java/io/github/imazere/gastronomicon/parity/GastroVanillaStarters.java"
)
OUT_FOOD = PORT / "food" / "GastroUpstreamFoodStats.java"

SETUP = (UP / "io/github/schntgaispock/gastronomicon/core/setup/ItemSetup.java").read_text()
STACKS = (UP / "io/github/schntgaispock/gastronomicon/core/slimefun/GastroStacks.java").read_text()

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

EG_LOCALS = {
    "ORANGE": "orange",
    "LETTUCE": "lettuce",
    "GARLIC": "garlic",
    "TOMATO": "tomato",
    "ONION": "onion",
    "BACON": "bacon",
    "MAYO": "mayo",
    "CORN": "corn",
    "BBQ_SAUCE": "bbq_sauce",
    "CURRY_LEAF": "curry_leaf",
    "CILANTRO": "cilantro",
    "BLUEBERRY": "blueberry",
    "CRANBERRY": "cranberry",
    "GRAPE": "grape",
    "TEA_LEAF": "tea_leaf",
    "STRAWBERRY": "strawberry",
    "COWBERRY": "cowberry",
    "COCONUT": "coconut",
    "CHERRY": "cherry",
    "RASPBERRY": "raspberry",
    "PEACH": "peach",
    "PINEAPPLE": "pineapple",
    "LEMON": "lemon",
    "YEAST": "yeast",
    "BROWN_SUGAR": "brown_sugar",
}

VANILLA_LOCALS = {
    "OAK_PLANKS": "minecraft:oak_planks",
    "OAK_SLAB": "minecraft:oak_slab",
    "OAK_FENCE": "minecraft:oak_fence",
    "STICK": "minecraft:stick",
    "IRON_BARS": "minecraft:iron_bars",
    "IRON_NUGGET": "minecraft:iron_nugget",
    "IRON_TRAPDOOR": "minecraft:iron_trapdoor",
    "BUCKET": "minecraft:bucket",
    "BOWL": "minecraft:bowl",
    "IRON_PP": "minecraft:heavy_weighted_pressure_plate",
    "IRON_BLOCK": "minecraft:iron_block",
    "HOPPER": "minecraft:hopper",
    "BARREL": "minecraft:barrel",
    "CRAFTING_TABLE": "minecraft:crafting_table",
    "DISPENSER": "minecraft:dispenser",
    "BLAST_FURNACE": "minecraft:blast_furnace",
    "KELP": "minecraft:kelp",
    "DRIED_KELP": "minecraft:dried_kelp",
    "POLISHED_GRANITE": "minecraft:polished_granite",
    "ANDESITE_SLAB": "minecraft:andesite_slab",
    "BREAD": "minecraft:bread",
    "EGG": "minecraft:egg",
    "WATER_BUCKET": "minecraft:water_bucket",
    # Upstream copy-pastes WATER_BUCKET into the MILK_BUCKET local; emit milk as intended.
    "MILK_BUCKET": "minecraft:milk_bucket",
    "SUGAR": "minecraft:sugar",
    "COOKED_PORKCHOP": "minecraft:cooked_porkchop",
    "COOKED_BEEF": "minecraft:cooked_beef",
    "PORKCHOP": "minecraft:porkchop",
    "CHICKEN": "minecraft:chicken",
    "BEEF": "minecraft:beef",
    "MUTTON": "minecraft:mutton",
    "APPLE": "minecraft:apple",
    "SALMON": "minecraft:salmon",
    "INK_SAC": "minecraft:ink_sac",
    "GLOW_INK_SAC": "minecraft:glow_ink_sac",
    "CARROT": "minecraft:carrot",
    "POTATO": "minecraft:potato",
    "COCOA_BEANS": "minecraft:cocoa_beans",
    "CHORUS_FRUIT": "minecraft:chorus_fruit",
    "ICE": "minecraft:ice",
    "HONEY_BOTTLE": "minecraft:honey_bottle",
    "MELON_SLICE": "minecraft:melon_slice",
    "GLASS_BOTTLE": "minecraft:glass_bottle",
    "BEETROOT": "minecraft:beetroot",
    "RAW_COD": "minecraft:cod",
    "BRICKS": "minecraft:bricks",
    "PINK_DYE": "minecraft:pink_dye",
}

TYPE_MAP = {
    "CULINARY_WORKBENCH": "Machines.CULINARY_WORKBENCH_TYPE",
    "MULTI_STOVE": "Machines.MULTI_STOVE_TYPE",
    "MILL": "Machines.GRAIN_MILL_TYPE",
    "FERMENTER": "Machines.FERMENTER_TYPE",
    "REFRIGERATOR": "Machines.REFRIGERATOR_TYPE",
    "ENHANCED_CRAFTING_TABLE": "RecipeType.ENHANCED_CRAFTING_TABLE",
    "ARMOR_FORGE": "RecipeType.ARMOR_FORGE",
    "GRIND_STONE": "RecipeType.GRIND_STONE",
}

STATION_SKIP_TYPES = {"HARVEST", "BREAK", "KILL", "TRAP"}


def split_top(s: str) -> list[str]:
    out, buf, depth = [], [], 0
    for ch in s:
        if ch in "([{":
            depth += 1
            buf.append(ch)
        elif ch in ")]}":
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


def gn_path(const: str) -> str:
    special = {
        "CHICKEN_NOODLE_SOUP_WITH_BOK_HOY": "chicken_noodle_soup_with_bok_choy",
        "REFRIGERATOR": "refrigerator",
        "REFRIDGERATOR": "refrigerator",
        "MILL": "mill",
        "FISHING_NET_I": "fishing_net_i",
        "ELECTRIC_KITCHEN_I": "electric_kitchen_i",
    }
    if const in special:
        return special[const]
    return const.lower()


def port_ref(path: str) -> str | None:
    hit = PORT_IDS.get(path)
    if hit:
        return f"{hit[0]}.{hit[1]}"
    return None


class Ing:
    def __init__(self, kind: str, value: str):
        self.kind = kind  # vanilla | slimefun | exotic | gastro
        self.value = value

    def java(self) -> str:
        if self.kind == "vanilla":
            return f'v("{self.value}")'
        if self.kind == "slimefun":
            return f's("{self.value}")'
        if self.kind == "exotic":
            return f'x("{self.value}")'
        return f"g({self.value})"

    def key(self) -> str:
        return f"{self.kind}:{self.value}"


def parse_token(tok: str) -> Ing | None:
    tok = tok.strip().rstrip(",")
    if not tok or tok == "null":
        return None
    if tok in ("RecipeComponent.EMPTY",):
        return None
    m = re.fullmatch(r"GastroStacks\.(\w+)", tok)
    if m:
        const = m.group(1)
        if const == "WATER_BOTTLE":
            return Ing("vanilla", "minecraft:potion")
        path = gn_path(const)
        ref = port_ref(path)
        if ref:
            return Ing("gastro", ref)
        return Ing("gastro", f'GastroIds.id("{path}")')
    m = re.fullmatch(r"SlimefunItems\.(\w+)", tok)
    if m:
        return Ing("slimefun", m.group(1).lower())
    if tok in VANILLA_LOCALS:
        return Ing("vanilla", VANILLA_LOCALS[tok])
    if tok in EG_LOCALS:
        return Ing("exotic", EG_LOCALS[tok])
    m = re.fullmatch(r"Material\.(\w+)", tok)
    if m:
        mat = m.group(1).lower()
        if mat in ("grass", "air", "potatoes", "wheat"):
            return None
        return Ing("vanilla", f"minecraft:{mat}")
    m = re.fullmatch(r"new ItemStack\(Material\.(\w+)\)", tok)
    if m:
        return Ing("vanilla", f"minecraft:{m.group(1).lower()}")
    if tok.startswith("RecipeUtil."):
        return None
    return None


def parse_ingredient_list(body: str) -> list[Ing]:
    ings: list[Ing] = []
    for tok in split_top(body):
        cyclic = re.fullmatch(r"RecipeUtil\.cyclic\((.*)\)", tok.strip(), re.S)
        if cyclic:
            args = split_top(cyclic.group(1))
            if len(args) == 2:
                outer = parse_token(args[0])
                inner = parse_token(args[1])
                if outer:
                    ings.extend([outer] * 8)
                if inner:
                    ings.append(inner)
                continue
            if len(args) == 1:
                outer = parse_token(args[0])
                if outer:
                    ings.extend([outer] * 8)
                continue
        ing = parse_token(tok)
        if ing:
            ings.append(ing)
    return ings


def extract_method_args(block: str, method: str) -> str | None:
    m = re.search(rf"\.{method}\s*\(", block)
    if not m:
        return None
    i = m.end()
    depth = 1
    buf = []
    while i < len(block) and depth:
        ch = block[i]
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
    return "".join(buf)


def parse_builder_block(block: str) -> dict | None:
    item = extract_method_args(block, "item")
    if not item:
        return None
    im = re.search(r"GastroStacks\.(\w+)", item)
    if not im:
        return None
    const = im.group(1)
    path = gn_path(const)
    ref = port_ref(path)
    if not ref:
        print(f"WARN missing port id for {const} ({path})")
        return None
    typ_raw = extract_method_args(block, "type") or ""
    tm = re.search(r"GastroRecipeType\.(\w+)", typ_raw)
    type_name = tm.group(1) if tm else None
    if type_name in STATION_SKIP_TYPES:
        return None
    ings_raw = extract_method_args(block, "ingredients") or ""
    ings = parse_ingredient_list(ings_raw)
    tools_raw = extract_method_args(block, "tools")
    tools = parse_ingredient_list(tools_raw) if tools_raw else []
    cont_raw = extract_method_args(block, "container")
    container = None
    if cont_raw:
        parsed = parse_ingredient_list(cont_raw)
        container = parsed[0] if parsed else None
    temp = "MEDIUM"
    tm2 = re.search(r"Temperature\.(LOW|MEDIUM|HIGH)", block)
    if tm2:
        temp = tm2.group(1)
    amount = 1
    am = re.search(r"\.amount\((\d+)\)", block)
    if am:
        amount = int(am.group(1))
    rtype = TYPE_MAP.get(type_name or "", None)
    if not rtype:
        return None
    return {
        "result": ref,
        "path": path,
        "type": rtype,
        "ings": ings,
        "tools": tools,
        "container": container,
        "temp": temp,
        "amount": amount,
    }


def iter_builder_blocks(src: str):
    for m in re.finditer(
        r"new (?:Simple)?GastroFoodBuilder\(\)([\s\S]*?)\.register\(gn\);", src
    ):
        yield m.group(1)


def parse_extra_recipes(src: str) -> list[dict]:
    extras = []
    for m in re.finditer(
        r"RecipeRegistry\.registerRecipe\(\s*new (ShapedGastroRecipe|MultiStoveRecipe)\(([\s\S]*?)\)\s*\);",
        src,
    ):
        kind, body = m.group(1), m.group(2)
        args = split_top(body)
        ings: list[Ing] = []
        container = None
        tools: list[Ing] = []
        temp = "MEDIUM"
        result_ref = None
        for arg in args:
            if "RecipeUtil.collection" in arg:
                inner = extract_method_args("x(" + arg.split("(", 1)[-1], "x")
                # collection(...) — grab inside
                cm = re.search(r"RecipeUtil\.collection\((.*)\)\s*$", arg, re.S)
                if cm:
                    ings = parse_ingredient_list(cm.group(1))
            elif arg.strip() in ("BOWL",) or arg.strip() in VANILLA_LOCALS:
                parsed = parse_token(arg.strip())
                if parsed:
                    container = parsed
            elif arg.startswith("Set.of") or arg.startswith("new HashSet"):
                inner = arg[arg.find("(") + 1 : arg.rfind(")")]
                tools = parse_ingredient_list(inner)
            elif "Temperature." in arg:
                tm = re.search(r"Temperature\.(LOW|MEDIUM|HIGH)", arg)
                if tm:
                    temp = tm.group(1)
            elif "GastroStacks." in arg:
                gm = re.search(r"GastroStacks\.(\w+)", arg)
                if gm:
                    result_ref = port_ref(gn_path(gm.group(1)))
        if not result_ref or not ings:
            continue
        rtype = (
            "Machines.MULTI_STOVE_TYPE"
            if kind == "MultiStoveRecipe"
            else "Machines.CULINARY_WORKBENCH_TYPE"
        )
        extras.append(
            {
                "result": result_ref,
                "path": result_ref.split(".", 1)[-1].lower(),
                "type": rtype,
                "ings": ings,
                "tools": tools,
                "container": container,
                "temp": temp,
                "amount": 1,
            }
        )
    return extras


def java_ings(ings: list[Ing], container: Ing | None) -> str:
    parts = [i.java() for i in ings]
    if container:
        parts.append(container.java())
    return ", ".join(parts)


def emit_recipes(recipes: list[dict]) -> str:
    lines = []
    seen = set()
    for rec in recipes:
        ings = rec["ings"]
        if rec["container"]:
            ings_key = tuple(i.key() for i in ings) + ("C:" + rec["container"].key(),)
        else:
            ings_key = tuple(i.key() for i in ings)
        key = (rec["result"], rec["type"], ings_key)
        if key in seen:
            continue
        seen.add(key)
        if not ings and not rec["container"]:
            continue
        call = java_ings(ings, rec["container"])
        lines.append(f"        add(recipes, {rec['result']}, {rec['type']}, {call});")
    return "\n".join(lines)


def emit_meta(recipes: list[dict]) -> tuple[str, str, str, str]:
    tools_lines, temp_lines, cont_lines, amt_lines = [], [], [], []
    first: dict[str, dict] = {}
    for rec in recipes:
        first.setdefault(rec["result"], rec)
    for result, rec in first.items():
        if rec["tools"]:
            tool_java = ", ".join(t.java().replace("g(", "").replace(")", "") if t.kind == "gastro" else t.java() for t in rec["tools"])
            # tools are gastro item refs
            refs = []
            for t in rec["tools"]:
                if t.kind == "gastro":
                    refs.append(t.value)
            if refs:
                tools_lines.append(f"        TOOLS.put({result}, List.of({', '.join(refs)}));")
        if rec["type"] == "Machines.MULTI_STOVE_TYPE" and rec["temp"] != "MEDIUM":
            temp_lines.append(
                f"        TEMP.put({result}, MultiStoveTemperature.{rec['temp']});"
            )
        if rec["container"]:
            c = rec["container"]
            if c.kind == "vanilla":
                cont_lines.append(
                    f'        CONTAINERS.put({result}, LogicalItemStack.ofVanilla("{c.value}", 1));'
                )
            elif c.kind == "gastro":
                cont_lines.append(
                    f"        CONTAINERS.put({result}, LogicalItemStack.ofSlimefun({c.value}, 1));"
                )
            elif c.kind == "slimefun":
                cont_lines.append(
                    f'        CONTAINERS.put({result}, LogicalItemStack.ofSlimefun(GastroCrossAddonIds.slimefun("{c.value}"), 1));'
                )
            elif c.kind == "exotic":
                cont_lines.append(
                    f'        CONTAINERS.put({result}, LogicalItemStack.ofSlimefun(GastroCrossAddonIds.exotic("{c.value}"), 1));'
                )
        if rec["amount"] != 1:
            amt_lines.append(f"        AMOUNTS.put({result}, {rec['amount']});")
    return (
        "\n".join(tools_lines),
        "\n".join(temp_lines),
        "\n".join(cont_lines),
        "\n".join(amt_lines),
    )


def collect_vanilla(recipes: list[dict]) -> set[str]:
    ids = set()
    for rec in recipes:
        for ing in rec["ings"]:
            if ing.kind == "vanilla":
                ids.add(ing.value)
        if rec["container"] and rec["container"].kind == "vanilla":
            ids.add(rec["container"].value)
    return ids


def collect_cross(recipes: list[dict]) -> tuple[set[str], set[str]]:
    sf, eg = set(), set()
    for rec in recipes:
        for ing in rec["ings"] + rec["tools"]:
            if ing.kind == "slimefun":
                sf.add(ing.value)
            if ing.kind == "exotic":
                eg.add(ing.value)
        if rec["container"]:
            if rec["container"].kind == "slimefun":
                sf.add(rec["container"].value)
            if rec["container"].kind == "exotic":
                eg.add(rec["container"].value)
    return sf, eg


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
    "HUNGER": "minecraft:hunger",
    "WEAKNESS": "minecraft:weakness",
    "POISON": "minecraft:poison",
    "WITHER": "minecraft:wither",
    "LEVITATION": "minecraft:levitation",
    "SLOW_FALLING": "minecraft:slow_falling",
    "CONDUIT_POWER": "minecraft:conduit_power",
    "DOLPHINS_GRACE": "minecraft:dolphins_grace",
    "BAD_OMEN": "minecraft:bad_omen",
    "HERO_OF_THE_VILLAGE": "minecraft:hero_of_the_village",
    "LUCK": "minecraft:luck",
    "UNLUCK": "minecraft:unluck",
    "HEALTH_BOOST": "minecraft:health_boost",
    "FIRE_RESISTANCE": "minecraft:fire_resistance",
    "WATER_BREATHING": "minecraft:water_breathing",
    "INVISIBILITY": "minecraft:invisibility",
    "HARM": "minecraft:instant_damage",
    "HEAL": "minecraft:instant_health",
}


def parse_food_stats() -> list[dict]:
    foods = []
    for m in re.finditer(
        r"public static final FoodItemStack (\w+) = new FoodItemStackBuilder\(\)([\s\S]*?)\.build\(\);",
        STACKS,
    ):
        const, body = m.group(1), m.group(2)
        path = gn_path(const)
        ref = port_ref(path)
        if not ref:
            continue
        hunger = 0
        sat_ratio = 1.0
        hm = re.search(r"\.hunger\((\d+)(?:,\s*([0-9.]+))?\)", body)
        if hm:
            hunger = int(hm.group(1))
            if hm.group(2):
                sat_ratio = float(hm.group(2))
        effects_raw = extract_method_args(body, "effects") or ""
        foods.append(
            {
                "ref": ref,
                "path": path,
                "hunger": hunger,
                "saturation": round(hunger * sat_ratio, 1),
                "effects_raw": effects_raw.strip(),
            }
        )
    return foods


def main():
    recipes: list[dict] = []
    for block in iter_builder_blocks(SETUP):
        rec = parse_builder_block(block)
        if rec:
            recipes.append(rec)
    recipes.extend(parse_extra_recipes(SETUP))
    print(f"parsed {len(recipes)} food/ingredient recipes")

    recipe_src = emit_recipes(recipes)
    tools, temps, conts, amts = emit_meta(recipes)
    vanilla = collect_vanilla(recipes)
    sf, eg = collect_cross(recipes)

    recipes_java = f'''package io.github.imazere.gastronomicon.items;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Workstation recipes generated from upstream ItemSetup (SchnTgaiSpock/Gastronomicon).
 * Tools are omitted from ingredient lists (checked via GastroRecipeMeta); containers
 * are consumed inputs. Shapeless flattening matches core RecipeMatcher.
 */
public final class GastroUpstreamRecipes {{
    private GastroUpstreamRecipes() {{}}

    public static void register(RecipeRegistry recipes) {{
{recipe_src}
    }}

    private static void add(
            RecipeRegistry recipes, SlimefunItemId result, RecipeType type, RecipeIngredient... ingredients) {{
        recipes.register(SlimefunRecipe.ofIngredients(result, type, ingredients));
    }}

    private static RecipeIngredient v(String vanillaId) {{
        return RecipeIngredient.ofVanilla(vanillaId);
    }}

    private static RecipeIngredient s(String path) {{
        return RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun(path));
    }}

    private static RecipeIngredient x(String path) {{
        return RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic(path));
    }}

    private static RecipeIngredient g(SlimefunItemId id) {{
        return RecipeIngredient.ofSlimefun(id);
    }}
}}
'''
    OUT_RECIPES.write_text(recipes_java)

    meta_java = f'''package io.github.imazere.gastronomicon.machines;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.GastroCrossAddonIds;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Tools, temperature, containers, and output amounts from upstream ItemSetup. */
public final class GastroRecipeMeta {{
    public static final int TOOL_SLOT = 46;

    private static final Map<SlimefunItemId, List<SlimefunItemId>> TOOLS = new HashMap<>();
    private static final Map<SlimefunItemId, MultiStoveTemperature> TEMP = new HashMap<>();
    private static final Map<SlimefunItemId, LogicalItemStack> CONTAINERS = new HashMap<>();
    private static final Map<SlimefunItemId, Integer> AMOUNTS = new HashMap<>();

    static {{
{tools}
{temps}
{conts}
{amts}
        AMOUNTS.put(Tools.STEEL_WIRE, 8);
        AMOUNTS.put(Tools.STEEL_BOWL, 4);
    }}

    private GastroRecipeMeta() {{}}

    public static List<SlimefunItemId> tools(SlimefunItemId result) {{
        return TOOLS.getOrDefault(result, List.of());
    }}

    public static boolean hasRequiredTools(BlockMenu menu, SlimefunItemId result) {{
        List<SlimefunItemId> required = tools(result);
        if (required.isEmpty()) {{
            return true;
        }}
        for (SlimefunItemId tool : required) {{
            boolean found = false;
            for (int slot : new int[] {{TOOL_SLOT, 47, 48, 49, 50, 51}}) {{
                LogicalItemStack held = menu.get(slot);
                if (held.slimefunId().filter(id -> id.equals(tool)).isPresent()) {{
                    found = true;
                    break;
                }}
            }}
            if (!found) {{
                return false;
            }}
        }}
        return true;
    }}

    public static MultiStoveTemperature temperature(SlimefunItemId result) {{
        return TEMP.getOrDefault(result, MultiStoveTemperature.MEDIUM);
    }}

    public static Optional<LogicalItemStack> container(SlimefunItemId result) {{
        return Optional.ofNullable(CONTAINERS.get(result));
    }}

    public static int outputAmount(SlimefunItemId result) {{
        return AMOUNTS.getOrDefault(result, 1);
    }}

    public static Map<SlimefunItemId, LogicalItemStack> containers() {{
        return Collections.unmodifiableMap(CONTAINERS);
    }}
}}
'''
    # unused imports cleanup - Crops/Machines may be unused; keep Tools/Foods/RemainingDishes
    OUT_META.write_text(meta_java)

    vanilla_items = sorted(vanilla | {
        "minecraft:wheat",
        "minecraft:stick",
        "minecraft:oak_planks",
        "minecraft:oak_slab",
        "minecraft:oak_fence",
        "minecraft:iron_nugget",
        "minecraft:iron_bars",
        "minecraft:iron_trapdoor",
        "minecraft:iron_block",
        "minecraft:bucket",
        "minecraft:bowl",
        "minecraft:hopper",
        "minecraft:barrel",
        "minecraft:crafting_table",
        "minecraft:dispenser",
        "minecraft:blast_furnace",
        "minecraft:andesite_slab",
        "minecraft:polished_granite",
        "minecraft:heavy_weighted_pressure_plate",
        "minecraft:milk_bucket",
        "minecraft:sugar",
        "minecraft:glass_bottle",
        "minecraft:bricks",
        "minecraft:iron_ingot",
        "minecraft:gold_ingot",
        "minecraft:copper_ingot",
        "minecraft:redstone",
        "minecraft:coal",
        "minecraft:flint",
        "minecraft:clay_ball",
        "minecraft:obsidian",
        "minecraft:ender_pearl",
        "minecraft:blaze_rod",
        "minecraft:nether_star",
        "minecraft:egg",
        "minecraft:bread",
        "minecraft:apple",
        "minecraft:carrot",
        "minecraft:potato",
        "minecraft:beetroot",
        "minecraft:kelp",
        "minecraft:dried_kelp",
        "minecraft:porkchop",
        "minecraft:beef",
        "minecraft:chicken",
        "minecraft:mutton",
        "minecraft:cod",
        "minecraft:salmon",
        "minecraft:cooked_porkchop",
        "minecraft:cooked_beef",
        "minecraft:cooked_chicken",
        "minecraft:cooked_mutton",
        "minecraft:water_bucket",
        "minecraft:ink_sac",
        "minecraft:glow_ink_sac",
        "minecraft:cocoa_beans",
        "minecraft:chorus_fruit",
        "minecraft:ice",
        "minecraft:honey_bottle",
        "minecraft:melon_slice",
        "minecraft:pink_dye",
        "minecraft:potion",
        "minecraft:cookie",
        "minecraft:golden_carrot",
        "minecraft:glistering_melon_slice",
        "minecraft:rabbit",
        "minecraft:cooked_cod",
        "minecraft:pufferfish",
        "minecraft:tropical_fish",
    })
    vlist = ",\n            ".join(f'"{v}"' for v in vanilla_items)
    OUT_VANILLA.write_text(
        f'''package io.github.imazere.gastronomicon.parity;

import java.util.Set;

/** Vanilla item ids treated as survival starters for Gastronomicon recipe BFS. */
public final class GastroVanillaStarters {{
    public static final Set<String> IDS = Set.of(
            {vlist});

    private GastroVanillaStarters() {{}}
}}
'''
    )

    foods = parse_food_stats()
    food_lines = []
    for f in foods:
        food_lines.append(
            f'        STATS.put({f["ref"]}, new Stats({f["hunger"]}, {f["saturation"]}f));'
        )
    OUT_FOOD.write_text(
        f'''package io.github.imazere.gastronomicon.food;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Hunger/saturation from upstream FoodItemStackBuilder (saturation = hunger * ratio). */
public final class GastroUpstreamFoodStats {{
    public record Stats(int hunger, float saturation) {{}}

    private static final Map<SlimefunItemId, Stats> STATS = new HashMap<>();

    static {{
{chr(10).join(food_lines)}
    }}

    private GastroUpstreamFoodStats() {{}}

    public static Optional<Stats> get(SlimefunItemId id) {{
        return Optional.ofNullable(STATS.get(id));
    }}
}}
'''
    )

    print("vanilla", len(vanilla_items), "sf", sorted(sf), "eg", sorted(eg))
    print("food stats", len(foods))
    print("wrote", OUT_RECIPES, OUT_META, OUT_VANILLA, OUT_FOOD)


if __name__ == "__main__":
    main()
