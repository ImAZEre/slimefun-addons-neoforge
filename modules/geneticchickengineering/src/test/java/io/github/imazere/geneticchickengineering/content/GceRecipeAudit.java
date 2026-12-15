package io.github.imazere.geneticchickengineering.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.geneticchickengineering.GeneticChickengineering;
import io.github.imazere.geneticchickengineering.items.UpstreamGce;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

final class GceRecipeAudit {
    record Result(
            int shadowedRecipes,
            int winningRecipes,
            int upstreamObtainable,
            int upstreamRoster,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableUpstream) {}

    private GceRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();

        Set<SlimefunItemId> reachable = new LinkedHashSet<>();
        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(GeneticChickengineering.MOD_ID)) {
                continue;
            }
            if (!UpstreamGce.ALL.contains(recipe.result())) {
                continue;
            }
            if (isWinningRecipe(recipes, recipe)) {
                reachable.add(recipe.result());
            } else if (!RecipeType.NULL.equals(recipe.type())) {
                shadowedResults.add(recipe.result());
            }
        }

        Set<SlimefunItemId> have = new LinkedHashSet<>();
        have.add(UpstreamGce.CHICKEN_NET);
        have.add(UpstreamGce.POCKET_CHICKEN);
        have.add(UpstreamGce.WATER_EGG);
        have.add(UpstreamGce.LAVA_EGG);

        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = 0; i < all.size(); i++) {
                SlimefunRecipe recipe = all.get(i);
                if (!recipe.result().namespace().equals(GeneticChickengineering.MOD_ID)) {
                    continue;
                }
                if (!UpstreamGce.ALL.contains(recipe.result())) {
                    continue;
                }
                if (!RecipeType.NULL.equals(recipe.type()) && !isWinningRecipe(recipes, recipe)) {
                    continue;
                }
                if (have.contains(recipe.result())) {
                    continue;
                }
                if (RecipeType.NULL.equals(recipe.type())) {
                    have.add(recipe.result());
                    changed = true;
                    continue;
                }
                boolean ok = true;
                for (RecipeIngredient ingredient : recipe.ingredients()) {
                    Optional<SlimefunItemId> slimefun = ingredient.slimefunId();
                    if (slimefun.isPresent()
                            && slimefun.get().namespace().equals(GeneticChickengineering.MOD_ID)
                            && !have.contains(slimefun.get())) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    have.add(recipe.result());
                    changed = true;
                }
            }
        }

        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (SlimefunItemId id : UpstreamGce.ALL) {
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }

        int upstreamObtainable = UpstreamGce.ITEM_COUNT - unobtainable.size();
        return new Result(
                shadowedResults.size(),
                reachable.size(),
                upstreamObtainable,
                UpstreamGce.ITEM_COUNT,
                shadowedResults,
                unobtainable);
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