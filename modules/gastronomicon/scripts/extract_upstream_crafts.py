#!/usr/bin/env python3
"""Extract upstream Gastronomicon ItemSetup craft grids into JSON for parity tests.

Reads SchnTgaiSpock/Gastronomicon @ pinned revision alongside this repo.
"""
from __future__ import annotations

import json
import re
import sys
from pathlib import Path

UPSTREAM_ROOT = Path("/agent/repos/Gastronomicon")
STACKS = UPSTREAM_ROOT / "src/main/java/io/github/schntgaispock/gastronomicon/core/slimefun/GastroStacks.java"
SETUP = UPSTREAM_ROOT / "src/main/java/io/github/schntgaispock/gastronomicon/core/setup/ItemSetup.java"

SLIMEFUN_MAP = {
    "STEEL_INGOT": "slimefun:steel_ingot",
    "STEEL_PLATE": "slimefun:steel_plate",
    "REINFORCED_PLATE": "slimefun:reinforced_plate",
    "ELECTRIC_MOTOR": "slimefun:electric_motor",
    "HEATING_COIL": "slimefun:heating_coil",
    "SMALL_CAPACITOR": "slimefun:small_capacitor",
    "MEDIUM_CAPACITOR": "slimefun:medium_capacitor",
    "COOLING_UNIT": "slimefun:cooling_unit",
    "DAMASCUS_STEEL_INGOT": "slimefun:damascus_steel_ingot",
    "REINFORCED_ALLOY_INGOT": "slimefun:reinforced_alloy_ingot",
    "CARBONADO_EDGED_CAPACITOR": "slimefun:carbonado_edged_capacitor",
    "BLISTERING_INGOT_3": "slimefun:blistering_ingot_3",
    "CARGO_MOTOR": "slimefun:cargo_motor",
    "POWER_CRYSTAL": "slimefun:power_crystal",
    "PROGRAMMABLE_ANDROID_2": "slimefun:programmable_android_2",
    "CLOTH": "slimefun:cloth",
    "WHEAT_FLOUR": "slimefun:wheat_flour",
}


def gn_to_path(gn_id: str) -> str:
    if gn_id.startswith("GN_"):
        return gn_id[3:].lower()
    return gn_id.lower()


def load_gn_ids() -> dict[str, str]:
    text = STACKS.read_text(encoding="utf-8")
    out: dict[str, str] = {}
    for m in re.finditer(r'SlimefunItemStack\s+(\w+)\s*=.*?"(GN_[A-Z0-9_]+)"', text, re.DOTALL):
        field, gn = m.group(1), m.group(2)
        out[f"GastroStacks.{field}"] = gn_to_path(gn)
    return out


def load_locals(setup_text: str) -> dict[str, str]:
    locals_map: dict[str, str] = {}
    for m in re.finditer(
        r"final ItemStack (\w+) = new ItemStack\(Material\.([A-Z0-9_]+)\)",
        setup_text,
    ):
        var, mat = m.group(1), m.group(2)
        locals_map[var] = f"minecraft:{mat.lower()}"
    return locals_map


def resolve_token(token: str, gn_ids: dict[str, str], locals_map: dict[str, str]) -> str | None:
    token = token.strip()
    if token in ("null", ""):
        return None
    if token.startswith("SlimefunItems."):
        key = token.split(".", 1)[1]
        return SLIMEFUN_MAP.get(key, f"slimefun:{key.lower()}")
    if token.startswith("GastroStacks."):
        return f"gastronomicon:{gn_ids.get(token, token.split('.')[-1].lower())}"
    if token in locals_map:
        return locals_map[token]
    return f"unresolved:{token}"


def parse_grid_lines(lines: list[str], gn_ids: dict[str, str], locals_map: dict[str, str]) -> list[str | None]:
    grid: list[str | None] = []
    for line in lines:
        line = line.strip().rstrip(",")
        if not line or line.startswith("//"):
            continue
        for part in line.split(","):
            part = part.strip()
            if not part:
                continue
            grid.append(resolve_token(part, gn_ids, locals_map))
    while len(grid) < 9:
        grid.append(None)
    return grid[:9]


def main() -> int:
    if not SETUP.is_file():
        print("missing upstream ItemSetup", file=sys.stderr)
        return 1
    gn_ids = load_gn_ids()
    setup_text = SETUP.read_text(encoding="utf-8")
    locals_map = load_locals(setup_text)

    recipes: list[dict] = []

    # RecipeType.ENHANCED_CRAFTING_TABLE / ARMOR_FORGE with explicit 9-cell arrays
    pattern = re.compile(
        r"GastroStacks\.(\w+),\s*\n\s*(RecipeType\.(ENHANCED_CRAFTING_TABLE|ARMOR_FORGE)),\s*\n"
        r"(?:RecipeUtil\.row\((\w+),\s*(\d+)\)|new ItemStack\[\]\s*\{([^}]+)\})",
        re.MULTILINE,
    )
    for m in pattern.finditer(setup_text):
        stack_field = m.group(1)
        rtype = m.group(3)
        if m.group(4):  # RecipeUtil.row
            item_var, row = m.group(4), int(m.group(5))
            mat = resolve_token(item_var, gn_ids, locals_map)
            grid = [None] * 9
            start = row * 3
            for i in range(3):
                grid[start + i] = mat
        else:
            body = m.group(6)
            lines = [ln for ln in body.split("\n") if ln.strip()]
            grid = parse_grid_lines(lines, gn_ids, locals_map)
        path = gn_to_path(gn_ids.get(f"GastroStacks.{stack_field}", f"GN_{stack_field}"))
        type_id = (
            "slimefun:enhanced_crafting_table"
            if rtype == "ENHANCED_CRAFTING_TABLE"
            else "slimefun:armor_forge"
        )
        recipes.append({"result": path, "type": type_id, "grid": grid})

    # Machine constructors with 9-cell craft (no RecipeType in ctor — always ECT)
    machine_pat = re.compile(
        r"new (?:CulinaryWorkbench|MultiStove|Refrigerator|GrainMill|Fermenter|ChefAndroidTrainer|ElectricKitchen|FishingNet)\(\s*"
        r"GastroStacks\.(\w+)[^)]*new ItemStack\[\]\s*\{([^}]+)\}",
        re.DOTALL,
    )
    for m in machine_pat.finditer(setup_text):
        stack_field = m.group(1)
        body = m.group(2)
        lines = [ln for ln in body.split("\n") if ln.strip()]
        grid = parse_grid_lines(lines, gn_ids, locals_map)
        path = gn_to_path(gn_ids.get(f"GastroStacks.{stack_field}", f"GN_{stack_field}"))
        recipes.append({"result": path, "type": "slimefun:enhanced_crafting_table", "grid": grid})

    # RecipeUtil.block / cyclic for fishing nets handled in machine_pat if expanded — add manual overrides below
    out_path = Path(__file__).resolve().parent.parent / "src/test/resources/gastro-upstream-crafts.json"
    out_path.parent.mkdir(parents=True, exist_ok=True)
    unique: dict[str, dict] = {}
    for r in recipes:
        unique[r["result"]] = r
    # Fishing net I: full block of steel wire
    unique["fishing_net_i"] = {
        "result": "fishing_net_i",
        "type": "slimefun:enhanced_crafting_table",
        "grid": ["gastronomicon:steel_wire"] * 9,
    }
    out_path.write_text(json.dumps(sorted(unique.values(), key=lambda x: x["result"]), indent=2) + "\n", encoding="utf-8")
    print(f"wrote {len(unique)} recipes to {out_path}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())