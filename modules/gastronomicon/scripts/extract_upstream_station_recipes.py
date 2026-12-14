#!/usr/bin/env python3
"""Extract SimpleGastroFoodBuilder station recipes from upstream ItemSetup.java."""
from __future__ import annotations

import json
import re
import sys
from pathlib import Path

UPSTREAM = Path("/agent/repos/Gastronomicon")
STACKS = UPSTREAM / "src/main/java/io/github/schntgaispock/gastronomicon/core/slimefun/GastroStacks.java"
SETUP = UPSTREAM / "src/main/java/io/github/schntgaispock/gastronomicon/core/setup/ItemSetup.java"

SLIMEFUN = {
    "WHEAT_FLOUR": "slimefun:wheat_flour",
    "BUTTER": "slimefun:butter",
    "CHEESE": "slimefun:cheese",
    "HEAVY_CREAM": "slimefun:heavy_cream",
    "SALT": "slimefun:salt",
    "GOLD_24K_BLOCK": "slimefun:gold_24k_block",
}

GASTRO_TYPE = {
    "MULTI_STOVE": "gastronomicon:multi_stove",
    "CULINARY_WORKBENCH": "gastronomicon:culinary_workbench",
    "MILL": "gastronomicon:grain_mill",
    "FERMENTER": "gastronomicon:fermenter",
    "REFRIGERATOR": "gastronomicon:refrigerator",
    "ELECTRIC_STOVE": "gastronomicon:electric_stove",
}


def gn_path(gn: str) -> str:
    if gn.startswith("GN_"):
        return gn[3:].lower()
    return gn.lower()


def load_stack_ids() -> dict[str, str]:
    text = STACKS.read_text(encoding="utf-8")
    out: dict[str, str] = {}
    patterns = [
        r"public static final \w+ (\w+) = [^;]*?\"(GN_[A-Z0-9_]+)\"",
        r'FoodItemStackBuilder\(\)\s*\.id\("(GN_[A-Z0-9_]+)"\)',
    ]
    for pat in patterns:
        for m in re.finditer(pat, text, re.DOTALL):
            if m.lastindex == 2:
                out[m.group(1)] = gn_path(m.group(2))
    return out


def load_item_vars(setup: str) -> dict[str, str]:
    items: dict[str, str] = {}
    for m in re.finditer(r'final ItemStack (\w+) = getItem\("([A-Z_]+)"\)', setup):
        key = m.group(2)
        items[m.group(1)] = f"exoticgarden:{key.lower()}"
    for m in re.finditer(r"final ItemStack (\w+) = new ItemStack\(Material\.([A-Z0-9_]+)\)", setup):
        items[m.group(1)] = f"minecraft:{m.group(2).lower()}"
    return items


def split_top_level_commas(s: str) -> list[str]:
    parts: list[str] = []
    depth = 0
    start = 0
    for i, ch in enumerate(s):
        if ch == "(":
            depth += 1
        elif ch == ")":
            depth -= 1
        elif ch == "," and depth == 0:
            parts.append(s[start:i].strip())
            start = i + 1
    tail = s[start:].strip()
    if tail:
        parts.append(tail)
    return parts


def extract_balanced_after(text: str, marker: str) -> str | None:
    idx = text.find(marker)
    if idx < 0:
        return None
    start = idx + len(marker)
    if start >= len(text) or text[start] != "(":
        return None
    start += 1
    depth = 1
    j = start
    while j < len(text) and depth > 0:
        if text[j] == "(":
            depth += 1
        elif text[j] == ")":
            depth -= 1
        j += 1
    if depth != 0:
        return None
    return text[start : j - 1]


def resolve_token(tok: str, stacks: dict[str, str], items: dict[str, str]) -> str | None:
    tok = tok.strip()
    if not tok or tok == "null":
        return None
    if tok.startswith("GastroStacks."):
        field = tok.split(".", 1)[1]
        if field == "WATER_BOTTLE":
            return "minecraft:potion"
        path = stacks.get(field)
        return f"gastronomicon:{path}" if path else f"unresolved:gastro:{field}"
    if tok.startswith("SlimefunItems."):
        key = tok.split(".", 1)[1]
        return SLIMEFUN.get(key, f"slimefun:{key.lower()}")
    if tok in items:
        return items[tok]
    return f"unresolved:{tok}"


def expand_cyclic(args: str, stacks: dict[str, str], items: dict[str, str]) -> list[str]:
    parts = split_top_level_commas(args)
    if not parts:
        return []
    outer = resolve_token(parts[0], stacks, items)
    if outer is None or outer.startswith("unresolved:"):
        return [outer] if outer else []
    inner = resolve_token(parts[1], stacks, items) if len(parts) > 1 else None
    if inner is not None and not inner.startswith("unresolved:"):
        return [outer] * 8 + [inner]
    return [outer] * 9


def parse_ingredient_expr(expr: str, stacks: dict[str, str], items: dict[str, str]) -> list[str]:
    expr = expr.strip()
    if not expr or expr == "null":
        return []
    if expr.startswith("RecipeUtil.cyclic(") and expr.endswith(")"):
        inner = expr[len("RecipeUtil.cyclic(") : -1]
        return expand_cyclic(inner, stacks, items)
    resolved = resolve_token(expr, stacks, items)
    return [resolved] if resolved else []


def parse_ingredients_block(
    ing_m: str, shaped: bool, stacks: dict[str, str], items: dict[str, str]
) -> list[str]:
    if ing_m.strip().startswith("RecipeUtil.cyclic("):
        raw = parse_ingredient_expr(ing_m.strip(), stacks, items)
    else:
        raw = []
        for part in split_top_level_commas(ing_m):
            raw.extend(parse_ingredient_expr(part, stacks, items))
    cleaned = [x for x in raw if x and not x.startswith("unresolved:")]
    if shaped:
        cleaned = [x for x in cleaned if x]
    return sorted(cleaned)


def parse_tools(body: str, stacks: dict[str, str]) -> list[str]:
    tools_inner = extract_balanced_after(body, ".tools")
    if not tools_inner:
        return []
    tools: list[str] = []
    for part in split_top_level_commas(tools_inner):
        part = part.strip()
        if not part:
            continue
        if part.startswith("GastroStacks."):
            field = part.split(".", 1)[1]
            path = stacks.get(field, field.lower())
            tools.append(f"gastronomicon:{path}")
        elif part.startswith("SlimefunItems."):
            key = part.split(".", 1)[1]
            tools.append(SLIMEFUN.get(key, f"slimefun:{key.lower()}"))
    return sorted(tools)


def parse_container(body: str, stacks: dict[str, str], items: dict[str, str]) -> str | None:
    inner = extract_balanced_after(body, ".container")
    if not inner:
        return None
    inner = inner.strip()
    resolved = resolve_token(inner, stacks, items)
    return resolved


def main() -> int:
    if not SETUP.is_file():
        print("missing ItemSetup", file=sys.stderr)
        return 1
    setup = SETUP.read_text(encoding="utf-8")
    stacks = load_stack_ids()
    items = load_item_vars(setup)

    recipes: list[dict] = []
    builders = []
    for m in re.finditer(r"new (?:SimpleGastroFoodBuilder|GastroFoodBuilder)\(\)", setup):
        builders.append(m.end())
    builders.append(len(setup))
    for i in range(len(builders) - 1):
        block = setup[builders[i] : builders[i + 1]]
        end = block.find(".register(gn)")
        if end < 0:
            continue
        body = block[:end]
        item_m = re.search(r"\.item\(GastroStacks\.(\w+)\)", body)
        if not item_m:
            item_m = re.search(r"\.item\(\s*GastroStacks\.(\w+)", body)
        type_m = re.search(r"\.type\(GastroRecipeType\.(\w+)\)", body)
        ing_m = extract_balanced_after(body, ".ingredients")
        if not item_m or not type_m:
            continue
        result_field = item_m.group(1)
        result = stacks.get(result_field, result_field.lower())
        rtype = GASTRO_TYPE.get(type_m.group(1), f"gastronomicon:{type_m.group(1).lower()}")
        shaped = ".shape(RecipeShape.SHAPED)" in body
        ings: list[str] = []
        if ing_m is not None:
            ings = parse_ingredients_block(ing_m, shaped, stacks, items)
        tools = parse_tools(body, stacks)
        temp_m = re.search(r"\.temperature\(Temperature\.(\w+)\)", body)
        temperature = temp_m.group(1) if temp_m else "MEDIUM"
        container = parse_container(body, stacks, items)
        recipes.append(
            {
                "result": result,
                "type": rtype,
                "ingredients": ings,
                "tools": tools,
                "temperature": temperature,
                "container": container,
            }
        )

    out = Path(__file__).resolve().parent.parent / "src/test/resources/gastro-upstream-station-recipes.json"
    by_result: dict[str, dict] = {}
    for r in recipes:
        by_result[r["result"]] = r
    final = sorted(by_result.values(), key=lambda x: x["result"])
    out.write_text(json.dumps(final, indent=2) + "\n", encoding="utf-8")
    print(f"wrote {len(final)} station recipes to {out}")
    unresolved = sum(1 for r in final for i in r["ingredients"] if i.startswith("unresolved:"))
    bad = [r["result"] for r in final if any(i.startswith("unresolved:") for i in r["ingredients"])]
    print(f"unresolved ingredient tokens: {unresolved}")
    if bad:
        print("recipes still unresolved:", ", ".join(bad), file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":
    raise SystemExit(main())