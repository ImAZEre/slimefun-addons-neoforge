#!/usr/bin/env python3
"""Generate GastroUpstreamStationRecipes.java from gastro-upstream-station-recipes.json."""
from __future__ import annotations

import json
from pathlib import Path

JSON = Path(__file__).resolve().parent.parent / "src/test/resources/gastro-upstream-station-recipes.json"
OUT = (
    Path(__file__).resolve().parent.parent
    / "src/main/java/io/github/imazere/gastronomicon/items/GastroUpstreamStationRecipes.java"
)

TYPE_MAP = {
    "gastronomicon:multi_stove": "Machines.MULTI_STOVE_TYPE",
    "gastronomicon:culinary_workbench": "Machines.CULINARY_WORKBENCH_TYPE",
    "gastronomicon:grain_mill": "Machines.GRAIN_MILL_TYPE",
    "gastronomicon:fermenter": "Machines.FERMENTER_TYPE",
    "gastronomicon:refrigerator": "Machines.REFRIGERATOR_TYPE",
}


def ing_java(key: str) -> str:
    if key.startswith("minecraft:"):
        return f'RecipeIngredient.ofVanilla("{key}")'
    if key.startswith("slimefun:"):
        path = key.split(":", 1)[1]
        return f'RecipeIngredient.ofSlimefun(GastroCrossAddonIds.slimefun("{path}"))'
    if key.startswith("exoticgarden:"):
        path = key.split(":", 1)[1]
        return f'RecipeIngredient.ofSlimefun(GastroCrossAddonIds.exotic("{path}"))'
    if key.startswith("gastronomicon:"):
        path = key.split(":", 1)[1]
        return f'RecipeIngredient.ofSlimefun(GastroIds.id("{path}"))'
    raise ValueError(key)


def main() -> None:
    rows = json.loads(JSON.read_text(encoding="utf-8"))
    lines = [
        "package io.github.imazere.gastronomicon.items;",
        "",
        "import java.util.List;",
        "",
        "import io.github.imazere.slimefun.api.recipe.RecipeIngredient;",
        "import io.github.imazere.slimefun.api.recipe.RecipeRegistry;",
        "import io.github.imazere.slimefun.api.recipe.RecipeType;",
        "import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;",
        "",
        "/**",
        " * Upstream ItemSetup station recipes (generated — do not edit by hand).",
        " * Regenerate: modules/gastronomicon/scripts/gen_gastro_upstream_station_recipes.py",
        " */",
        "public final class GastroUpstreamStationRecipes {",
        "    private GastroUpstreamStationRecipes() {}",
        "",
        "    public static void register(RecipeRegistry recipes) {",
    ]
    count = 0
    for row in rows:
        if any(i.startswith("unresolved:") for i in row["ingredients"]):
            continue
        rtype = TYPE_MAP.get(row["type"])
        if not rtype:
            continue
        result = row["result"]
        ings = ", ".join(ing_java(i) for i in row["ingredients"])
        if ings:
            lines.append(
                f"        recipes.register(SlimefunRecipe.ofIngredients("
                f'GastroIds.id("{result}"), {rtype}, {ings}));'
            )
        else:
            lines.append(
                f"        recipes.register(new SlimefunRecipe("
                f'GastroIds.id("{result}"), {rtype}, List.of()));'
            )
        count += 1
    paths = []
    for row in rows:
        if any(i.startswith("unresolved:") for i in row["ingredients"]):
            continue
        if row["type"] not in TYPE_MAP:
            continue
        paths.append(row["result"])
    lines.append("    }")
    lines.append("")
    lines.append("    public static boolean definesStationRecipe(String resultPath) {")
    lines.append("        return UPSTREAM_STATION_RESULTS.contains(resultPath);")
    lines.append("    }")
    lines.append("")
    lines.append("    private static final java.util.Set<String> UPSTREAM_STATION_RESULTS = java.util.Set.of(")
    for i, p in enumerate(paths):
        sep = "," if i + 1 < len(paths) else ""
        lines.append(f'            "{p}"{sep}')
    lines.append("    );")
    lines.append("")
    lines.append(f"    public static final int UPSTREAM_STATION_RECIPE_COUNT = {count};")
    lines.append("}")
    lines.append("")
    OUT.write_text("\n".join(lines), encoding="utf-8")
    print(f"wrote {count} recipes to {OUT}")


if __name__ == "__main__":
    main()