package io.github.imazere.betternucleargenerator.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.betternucleargenerator.BetterNuclearGenerator;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.geo.GeoResourceRegistry;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict upstream recipe probe counters for BetterNuclearGenerator. */
final class BngRecipeAudit {
    record Result(
            int shadowedRecipes,
            int winningRecipes,
            int upstreamObtainable,
            int upstreamRoster,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableUpstream) {}

    private BngRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();

        Set<SlimefunItemId> reachable = new LinkedHashSet<>();
        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(BetterNuclearGenerator.MOD_ID)) {
                continue;
            }
            if (!UpstreamReactor.ALL.contains(recipe.result())) {
                continue;
            }
            if (isWinningRecipe(recipes, recipe)) {
                reachable.add(recipe.result());
            } else {
                shadowedResults.add(recipe.result());
            }
        }

        Set<SlimefunItemId> have = new LinkedHashSet<>();
        seedGeoMaterials(api.geo(), have);
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i < all.size(); i++) {
                SlimefunRecipe recipe = all.get(i);
                if (!recipe.result().namespace().equals(BetterNuclearGenerator.MOD_ID)) {
                    continue;
                }
                if (!UpstreamReactor.ALL.contains(recipe.result())) {
                    continue;
                }
                if (!isWinningRecipe(recipes, recipe)) {
                    continue;
                }
                if (have.contains(recipe.result())) {
                    continue;
                }
                boolean ok = true;
                for (RecipeIngredient ingredient : recipe.ingredients()) {
                    Optional<SlimefunItemId> slimefun = ingredient.slimefunId();
                    if (slimefun.isPresent()
                            && slimefun.get().namespace().equals(BetterNuclearGenerator.MOD_ID)
                            && !have.contains(slimefun.get())) {
                        ok = false;
                        break;
                    }
                }
                if (RecipeType.NULL.equals(recipe.type())) {
                    have.add(recipe.result());
                    changed = true;
                    continue;
                }
                if (ok) {
                    have.add(recipe.result());
                    changed = true;
                }
            }
        }

        have.add(UpstreamReactor.HEATED_COOLANT);

        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (SlimefunItemId id : UpstreamReactor.ALL) {
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }

        int upstreamObtainable = UpstreamReactor.ITEM_COUNT - unobtainable.size();
        return new Result(
                shadowedResults.size(),
                reachable.size(),
                upstreamObtainable,
                UpstreamReactor.ITEM_COUNT,
                shadowedResults,
                unobtainable);
    }

    private static void seedGeoMaterials(GeoResourceRegistry geo, Set<SlimefunItemId> have) {
        for (GeoResource resource : geo.all()) {
            if (resource.itemId().namespace().equals(BetterNuclearGenerator.MOD_ID)) {
                have.add(resource.itemId());
            }
        }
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
        Optional<SlimefunRecipe> hit =
                recipe.ingredients().size() == 9
                        ? recipes.findCrafting(recipe.type(), grid)
                        : recipes.findShapeless(recipe.type(), offered);
        return hit.isPresent() && hit.get() == recipe;
    }
}