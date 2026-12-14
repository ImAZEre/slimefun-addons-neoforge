#!/usr/bin/env python3
"""Extract upstream FN Electric* registerRecipe tables into FnUpstreamProcessingRecipes.java."""
import re
from pathlib import Path

UP = Path("/tmp/fn-upstream/src/main/java/ne/fnfal113/fnamplifications/machines")
OUT = Path(
    "modules/fnamplifications/src/main/java/io/github/imazere/fnamplifications/machines/FnUpstreamProcessingRecipes.java"
)

SLIME = {
    m.group(1).lower(): m.group(1).lower()
    for m in re.finditer(r"SlimefunItems\.(\w+)", Path("/tmp/fn-upstream").read_text() if False else "")
}

# slimefun item id paths (lowercase with underscores) from common upstream constants
def slime_expr(const: str, count=1):
    path = const.lower()
    fixes = {"programmable_android_2": "programmable_android_2", "gold_10k": "gold_10k"}
    path = fixes.get(path, path)
    if count == 1:
        return f'catalogId(catalog, "{path}")'
    return f'catalogId(catalog, "{path}")'  # count handled separately


def parse_register_recipes(java: str):
    recipes = []
    pat = re.compile(
        r"registerRecipe\(\d+,\s*(?:new SlimefunItemStack\[\])? \{([^}]+)\}|"
        r"registerRecipe\(\d+,\s*new SlimefunItemStack\[\]\{([^}]+)\}\s*,\s*new SlimefunItemStack\[\]\{([^}]+)\}\s*\)",
        re.S,
    )
    # Simpler: single input stack to single output stack
    for m in re.finditer(
        r"registerRecipe\(\d+,\s*new (?:SlimefunItemStack|ItemStack)\[\]\{([^}]+)\}\s*,\s*new (?:SlimefunItemStack|ItemStack)\[\]\{([^}]+)\}\s*\)",
        java,
        re.S,
    ):
        inp, out = m.group(1).strip(), m.group(2).strip()
        recipes.append((inp, out))
    return recipes


def ing_line(tok: str):
    tok = tok.strip()
    m = re.match(r"new SlimefunItemStack\(SlimefunItems\.(\w+),\s*(\d+)\)", tok)
    if m:
        c = int(m.group(2))
        id_expr = f'RecipeIngredient.ofSlimefun(catalogId(catalog, "{m.group(1).lower()}"), {c})'
        return id_expr
    m = re.match(r"new ItemStack\(Material\.(\w+),\s*(\d+)\)", tok)
    if m:
        return f'RecipeIngredient.ofVanilla("minecraft:{m.group(1).lower()}", {int(m.group(2))})'
    m = re.match(r"new ItemStack\(Material\.(\w+)\)", tok)
    if m:
        return f'RecipeIngredient.ofVanilla("minecraft:{m.group(1).lower()}")'
    m = re.match(r"VERSIONED_ITEMSTACK_(\w+)", tok)
    if m and m.group(1) == "COPPER":
        return 'RecipeIngredient.ofSlimefun(catalogId(catalog, "copper_ingot"))'
    return None


def out_line(tok: str):
    tok = tok.strip()
    m = re.match(r"new SlimefunItemStack\(SlimefunItems\.(\w+),\s*(\d+)\)", tok)
    if m:
        return f'LogicalItemStack.ofSlimefun(catalogId(catalog, "{m.group(1).lower()}"), {int(m.group(2))})'
    m = re.match(r"new ItemStack\(Material\.(\w+),\s*(\d+)\)", tok)
    if m:
        return f'LogicalItemStack.ofVanilla("minecraft:{m.group(1).lower()}", {int(m.group(2))})'
    return None


def split_commas(s):
    parts, depth, start = [], 0, 0
    for i, ch in enumerate(s):
        if ch in "({<":
            depth += 1
        elif ch in ")}>":
            depth -= 1
        elif ch == "," and depth == 0:
            parts.append(s[start:i].strip())
            start = i + 1
    parts.append(s[start:].strip())
    return parts


def machine_recipes(class_name: str):
    path = UP / f"{class_name}.java"
    if not path.exists():
        return []
    text = path.read_text()
    out = []
    for inp, oout in parse_register_recipes(text):
        in_toks = split_commas(inp)
        inputs = []
        for t in in_toks:
            line = ing_line(t)
            if line:
                inputs.append(line)
        if not inputs:
            continue
        o_toks = split_commas(oout)
        outs = [out_line(t) for t in o_toks if out_line(t)]
        if not outs:
            continue
        out.append((inputs, outs[0]))
    return out


def emit_method(name: str, recipes):
    lines = [f"    public static List<FnMachineRecipe> {name}(IngredientCatalog catalog) {{"]
    lines.append("        List<FnMachineRecipe> list = new ArrayList<>();")
    for inputs, output in recipes:
        if len(inputs) == 1:
            lines.append(f"        list.add(recipe({inputs[0]}, {output}));")
        else:
            inner = ", ".join(inputs)
            lines.append(f"        list.add(recipe(List.of({inner}), {output}));")
    lines.append("        return list;")
    lines.append("    }")
    return lines


header = """package io.github.imazere.fnamplifications.machines;

import java.util.ArrayList;
import java.util.List;

import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Generated from upstream FN Electric* machines; do not edit by hand. */
public final class FnUpstreamProcessingRecipes {
    private FnUpstreamProcessingRecipes() {}

    private static FnMachineRecipe recipe(RecipeIngredient input, LogicalItemStack output) {
        return new FnMachineRecipe(List.of(input), output);
    }

    private static FnMachineRecipe recipe(List<RecipeIngredient> inputs, LogicalItemStack output) {
        return new FnMachineRecipe(inputs, output);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id).map(entry -> entry.id()).orElse(id);
    }
"""

body = []
for cls, method in [
    ("ElectricCompressor", "compressorRecipes"),
    ("ElectricIngotCondenser", "condenserRecipes"),
    ("ElectricRecycler", "recyclerRecipes"),
    ("ElectricTransformer", "transformerRecipes"),
]:
    body.extend(emit_method(method, machine_recipes(cls)))

down = machine_recipes("ElectricMachineDowngrader")
# Keep FN part downgrades in FnMachineRecipes; append only slimefun-tier rows
body.extend(emit_method("slimefunDowngraderRecipes", down))

OUT.write_text(header + "\n".join(body) + "\n}\n")
print(f"wrote {OUT}", sum(len(machine_recipes(c)) for c, _ in [
    ("ElectricCompressor", ""),
    ("ElectricIngotCondenser", ""),
    ("ElectricRecycler", ""),
    ("ElectricTransformer", ""),
    ("ElectricMachineDowngrader", ""),
]))