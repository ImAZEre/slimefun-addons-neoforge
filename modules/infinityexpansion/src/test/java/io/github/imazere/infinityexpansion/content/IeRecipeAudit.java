package io.github.imazere.infinityexpansion.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.items.UpstreamIe;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

final class IeRecipeAudit {
    record Result(
            int shadowedRecipes,
            int winningRecipes,
            int upstreamObtainable,
            int upstreamRoster,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableUpstream) {}

    private IeRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();

        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!UpstreamIe.isUpstream(recipe.result())) {
                continue;
            }
            if (!IeRecipeAuditWinning.isWinning(recipes, recipe) && !RecipeType.NULL.equals(recipe.type())) {
                shadowedResults.add(recipe.result());
            }
        }

        Set<SlimefunItemId> reachable = IeStrictObtainability.expand(api, coreRecipeCount);

        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (SlimefunItemId id : UpstreamIe.ALL) {
            if (!reachable.contains(id)) {
                unobtainable.add(id);
            }
        }

        int winning = 0;
        for (SlimefunItemId id : UpstreamIe.ALL) {
            for (SlimefunRecipe recipe : recipes.byResult(id)) {
                if (UpstreamIe.isUpstream(recipe.result()) && IeRecipeAuditWinning.isWinning(recipes, recipe)) {
                    winning++;
                    break;
                }
            }
        }

        return new Result(
                shadowedResults.size(),
                winning,
                UpstreamIe.ITEM_COUNT - unobtainable.size(),
                UpstreamIe.ITEM_COUNT,
                shadowedResults,
                unobtainable);
    }

}