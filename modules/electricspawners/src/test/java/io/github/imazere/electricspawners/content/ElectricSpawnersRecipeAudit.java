package io.github.imazere.electricspawners.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.electricspawners.ElectricSpawners;
import io.github.imazere.electricspawners.items.UpstreamSpawners;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict recipe matcher + obtainability counters for upstream powered spawners. */
final class ElectricSpawnersRecipeAudit {
    record Result(
            int shadowedSpawnerRecipes,
            int winningSpawnerRecipes,
            int obtainableSpawners,
            int spawnerRoster,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableSpawners) {}

    private ElectricSpawnersRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();
        Set<SlimefunItemId> roster = new LinkedHashSet<>(UpstreamSpawners.all());

        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        Set<SlimefunItemId> winning = new LinkedHashSet<>();
        List<Edge> edges = new ArrayList<>();

        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(ElectricSpawners.MOD_ID)) {
                continue;
            }
            if (!roster.contains(recipe.result())) {
                continue;
            }
            if (isWinningRecipe(recipes, recipe)) {
                winning.add(recipe.result());
                edges.add(new Edge(addonInputs(recipe), recipe.result()));
            } else {
                shadowedResults.add(recipe.result());
            }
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
                    if (!have.contains(input)) {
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

        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (SlimefunItemId spawnerId : roster) {
            if (!have.contains(spawnerId)) {
                unobtainable.add(spawnerId);
            }
        }

        return new Result(
                shadowedResults.size(),
                winning.size(),
                roster.size() - unobtainable.size(),
                roster.size(),
                shadowedResults,
                unobtainable);
    }

    private static List<SlimefunItemId> addonInputs(SlimefunRecipe recipe) {
        List<SlimefunItemId> inputs = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            ingredient.slimefunId().ifPresent(id -> {
                if (id.namespace().equals(ElectricSpawners.MOD_ID)) {
                    inputs.add(id);
                }
            });
        }
        return inputs;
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