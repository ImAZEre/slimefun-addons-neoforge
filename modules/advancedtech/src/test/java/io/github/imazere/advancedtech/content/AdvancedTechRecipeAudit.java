package io.github.imazere.advancedtech.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict parity counters for AdvancedTech upstream recipe matching and obtainability. */
final class AdvancedTechRecipeAudit {
    record Result(
            int shadowedRecipes,
            int winningRecipes,
            int upstreamObtainable,
            int upstreamRoster,
            int shapedMismatch,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableUpstream) {}

    private AdvancedTechRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();

        Set<SlimefunItemId> reachable = new LinkedHashSet<>();
        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(AdvancedTech.MOD_ID)) {
                continue;
            }
            if (isWinningRecipe(recipes, recipe)) {
                reachable.add(recipe.result());
            } else if (upstreamCraftableIds().contains(recipe.result())) {
                shadowedResults.add(recipe.result());
            }
        }

        List<Edge> edges = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!reachable.contains(recipe.result()) || !isWinningRecipe(recipes, recipe)) {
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
                    if (input.namespace().equals(AdvancedTech.MOD_ID) && !have.contains(input)) {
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
        for (SlimefunItemId id : upstreamCraftableIds()) {
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }

        int shapedMismatch = countShapedRegistrationGaps(all, coreRecipeCount);
        int upstreamObtainable = UpstreamBaseItems.ITEM_COUNT - unobtainable.size();
        return new Result(
                shadowedResults.size(),
                reachable.size(),
                upstreamObtainable,
                UpstreamBaseItems.ITEM_COUNT,
                shapedMismatch,
                shadowedResults,
                unobtainable);
    }

    private static List<SlimefunItemId> upstreamCraftableIds() {
        return List.of(
                UpstreamBaseItems.BOOSTED_CARBONADO,
                UpstreamBaseItems.FRAMED_URANIUM,
                UpstreamBaseItems.FIRE_CAKE,
                UpstreamBaseItems.COMMAND_HUB_ENGINE,
                UpstreamBaseItems.COMMAND_HUB,
                UpstreamBaseItems.HANDHELD_DIGGER_1,
                UpstreamBaseItems.HANDHELD_DIGGER_2,
                UpstreamBaseItems.HANDHELD_DIGGER_3,
                UpstreamBaseItems.ADVANCED_SOLAR_GEN);
    }

  private static int countShapedRegistrationGaps(List<SlimefunRecipe> all, int coreRecipeCount) {
        int gaps = 0;
        for (SlimefunItemId result : List.of(
                UpstreamBaseItems.BOOSTED_CARBONADO,
                UpstreamBaseItems.FIRE_CAKE,
                UpstreamBaseItems.ADVANCED_SOLAR_GEN)) {
            SlimefunRecipe recipe = all.stream()
                    .filter(r -> r.result().equals(result))
                    .findFirst()
                    .orElse(null);
            if (recipe == null || recipe.ingredients().size() != 9) {
                gaps++;
            }
        }
        return gaps;
    }

    static boolean isWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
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