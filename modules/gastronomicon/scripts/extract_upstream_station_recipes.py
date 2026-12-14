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
            else:
                gn = m.group(1)
                # field unknown for builder-only match — skip
                _ = gn
    return out


def load_item_vars(setup: str) -> dict[str, str]:
    items: dict[str, str] = {}
    for m in re.finditer(r'final ItemStack (\w+) = getItem\("([A-Z_]+)"\)', setup):
        # ExoticGarden ids: ORANGE, TOMATO, etc. — map to exoticgarden when in EG roster; else gastro crop paths.
        key = m.group(2)
        items[m.group(1)] = f"exoticgarden:{key.lower()}"
    for m in re.finditer(r"final ItemStack (\w+) = new ItemStack\(Material\.([A-Z0-9_]+)\)", setup):
        items[m.group(1)] = f"minecraft:{m.group(2).lower()}"
    return items


def resolve_token(tok: str, stacks: dict[str, str], items: dict[str, str]) -> str | None:
    tok = tok.strip()
    if not tok:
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


def parse_ingredients(args: str, stacks: dict[str, str], items: dict[str, str]) -> list[str]:
    parts = [p.strip() for p in args.split(",") if p.strip()]
    return [resolve_token(p, stacks, items) for p in parts]


def main() -> int:
    if not SETUP.is_file():
        print("missing ItemSetup", file=sys.stderr)
        return 1
    setup = SETUP.read_text(encoding="utf-8")
    stacks = load_stack_ids()
    items = load_item_vars(setup)

    recipes: list[dict] = []
    # Split on builder starts; merge chained lines until .register(gn)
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
        ing_m = None
        idx = body.find(".ingredients(")
        if idx >= 0:
            start = idx + len(".ingredients(")
            depth = 1
            j = start
            while j < len(body) and depth > 0:
                if body[j] == "(":
                    depth += 1
                elif body[j] == ")":
                    depth -= 1
                j += 1
            if depth == 0:
                ing_m = body[start : j - 1]
        if not item_m or not type_m:
            continue
        result_field = item_m.group(1)
        result = stacks.get(result_field, result_field.lower())
        rtype = GASTRO_TYPE.get(type_m.group(1), f"gastronomicon:{type_m.group(1).lower()}")
        ings: list[str] = []
        if ing_m is not None:
            ings = [x for x in parse_ingredients(ing_m, stacks, items) if x]
        tools_m = re.search(r"\.tools\(([^)]+)\)", body)
        tools: list[str] = []
        if tools_m:
            for part in tools_m.group(1).split(","):
                part = part.strip()
                if part.startswith("GastroStacks."):
                    field = part.split(".", 1)[1]
                    path = stacks.get(field, field.lower())
                    tools.append(f"gastronomicon:{path}")
        temp_m = re.search(r"\.temperature\(Temperature\.(\w+)\)", body)
        temperature = temp_m.group(1) if temp_m else "MEDIUM"
        recipes.append(
            {
                "result": result,
                "type": rtype,
                "ingredients": sorted(ings),
                "tools": sorted(tools),
                "temperature": temperature,
            }
        )

    out = Path(__file__).resolve().parent.parent / "src/test/resources/gastro-upstream-station-recipes.json"
    # Deduplicate by result — last wins (upstream order)
    by_result: dict[str, dict] = {}
    for r in recipes:
        by_result[r["result"]] = r
    final = sorted(by_result.values(), key=lambda x: x["result"])
    out.write_text(json.dumps(final, indent=2) + "\n", encoding="utf-8")
    print(f"wrote {len(final)} station recipes to {out}")
    unresolved = sum(1 for r in final for i in r["ingredients"] if i.startswith("unresolved:"))
    print(f"unresolved ingredient tokens: {unresolved}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())