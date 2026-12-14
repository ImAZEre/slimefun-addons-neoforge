package io.github.imazere.fastmachines.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.fastmachines.FastMachines;
import io.github.imazere.fastmachines.items.UpstreamFastMachines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict parity counters for FastMachines recipe matching and upstream survival obtainability. */
final class FastMachinesRecipeAudit {
    record Result(
            int shadowedRecipes,
            int winningRecipes,
            int upstreamObtainable,
            int upstreamRoster,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableUpstream) {}

    private FastMachinesRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();

        Set<SlimefunItemId> reachable = new LinkedHashSet<>();
        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(FastMachines.MOD_ID)) {
                continue;
            }
            if (isWinningRecipe(recipes, recipe)) {
                reachable.add(recipe.result());
            } else {
                shadowedResults.add(recipe.result());
            }
        }

        List<Edge> edges = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!reachable.contains(recipe.result())) {
                continue;
            }
            if (!isWinningRecipe(recipes, recipe)) {
                continue;
            }
            List<SlimefunItemId> inputs = new ArrayList<>();
            recipe.ingredients().forEach(ing -> ing.slimefunId().ifPresent(inputs::add));
            edges.add(new Edge(inputs, recipe.result()));
        }

        Set<SlimefunItemId> have = new LinkedHashSet<>();
        boolean changed = true;
        while (changed) {
            changed = false;
            for (Edge edge : edges) {
                if (have.contains(edge.output)) {
                    continue;
                }
                boolean ok = true;
                for (SlimefunItemId input : edge.inputs) {
                    if (input.namespace().equals(FastMachines.MOD_ID) && !have.contains(input)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    have.add(edge.output);
                    changed = true;
                }
            }
        }

        int upstreamCount = UpstreamFastMachines.ITEM_COUNT;
        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (var item : api.items().all()) {
            SlimefunItemId id = item.getId();
            if (!id.namespace().equals(FastMachines.MOD_ID)) {
                continue;
            }
            if (isPortOnly(id)) {
                continue;
            }
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }

        int upstreamObtainable = upstreamCount - unobtainable.size();
        return new Result(
                shadowedResults.size(),
                reachable.size(),
                upstreamObtainable,
                upstreamCount,
                shadowedResults,
                unobtainable);
    }

    static Optional<SlimefunRecipe> recipeFor(SlimefunApi api, SlimefunItemId result) {
        return api.recipes().recipes().stream().filter(r -> r.result().equals(result)).findFirst();
    }

    static boolean winsCraftingIdentity(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (recipe.ingredients().size() != 9) {
            return false;
        }
        return isWinningRecipe(recipes, recipe);
    }

    private static boolean isPortOnly(SlimefunItemId id) {
        return switch (id.path()) {
            case "speed_circuit",
                    "overclock_chip",
                    "machine_frame_fast",
                    "flux_capacitor_shard",
                    "fast_crusher",
                    "fast_press" -> true;
            default -> false;
        };
    }

    private static boolean isWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            offered.add(ing.required());
        }
        List<LogicalItemStack> grid = offered;
        if (recipe.ingredients().size() == 9) {
            grid = new ArrayList<>();
            for (RecipeIngredient ing : recipe.ingredients()) {
                grid.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
            }
        }
        Optional<SlimefunRecipe> hit = recipe.ingredients().size() == 9
                ? recipes.findCrafting(recipe.type(), grid)
                : recipes.findShapeless(recipe.type(), offered);
        return hit.isPresent() && hit.get() == recipe;
    }

    private record Edge(List<SlimefunItemId> inputs, SlimefunItemId output) {}
}