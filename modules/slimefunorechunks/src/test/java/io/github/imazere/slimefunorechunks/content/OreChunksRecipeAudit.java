package io.github.imazere.slimefunorechunks.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.slimefunorechunks.SlimefunOreChunks;
import io.github.imazere.slimefunorechunks.items.UpstreamOreChunks;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.geo.GeoResource;
import io.github.imazere.slimefun.api.geo.GeoResourceRegistry;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict upstream 11-id probe: geo + GEO_MINER grids + crusher/smeltery matcher wins. */
public final class OreChunksRecipeAudit {
    public record Result(
            int shadowedRecipes,
            int winningRecipes,
            int upstreamObtainable,
            int upstreamRoster,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableUpstream) {}

    private OreChunksRecipeAudit() {}

    public static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();

        Set<SlimefunItemId> matcherWinners = new LinkedHashSet<>();
        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(SlimefunOreChunks.MOD_ID)) {
                continue;
            }
            if (!UpstreamOreChunks.ALL.contains(recipe.result())) {
                continue;
            }
            if (isUpstreamWinningRecipe(recipes, recipe)) {
                matcherWinners.add(recipe.result());
            } else if (!UpstreamOreChunks.GEO_MINER.equals(recipe.type())) {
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
                if (!recipe.result().namespace().equals(SlimefunOreChunks.MOD_ID)) {
                    continue;
                }
                if (!UpstreamOreChunks.ALL.contains(recipe.result())) {
                    continue;
                }
                if (!isUpstreamWinningRecipe(recipes, recipe)
                        && !geoMinerRecipeRegistered(recipes, recipe.result())) {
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
                if (UpstreamOreChunks.GEO_MINER.equals(recipe.type())) {
                    have.add(recipe.result());
                    changed = true;
                    continue;
                }
                boolean ok = true;
                for (RecipeIngredient ingredient : recipe.ingredients()) {
                    Optional<SlimefunItemId> slimefun = ingredient.slimefunId();
                    if (slimefun.isPresent()
                            && slimefun.get().namespace().equals(SlimefunOreChunks.MOD_ID)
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
        for (SlimefunItemId id : UpstreamOreChunks.ALL) {
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }

        int upstreamObtainable = UpstreamOreChunks.ITEM_COUNT - unobtainable.size();
        return new Result(
                shadowedResults.size(),
                matcherWinners.size(),
                upstreamObtainable,
                UpstreamOreChunks.ITEM_COUNT,
                shadowedResults,
                unobtainable);
    }

    private static boolean geoMinerRecipeRegistered(RecipeRegistry recipes, SlimefunItemId result) {
        for (SlimefunRecipe recipe : recipes.recipes()) {
            if (result.equals(recipe.result()) && UpstreamOreChunks.GEO_MINER.equals(recipe.type())) {
                return recipe.ingredients().size() == 9
                        && recipe.ingredients().stream().allMatch(RecipeIngredient::isEmptySlot);
            }
        }
        return false;
    }

    private static void seedGeoMaterials(GeoResourceRegistry geo, Set<SlimefunItemId> have) {
        for (GeoResource resource : geo.all()) {
            if (resource.itemId().namespace().equals(SlimefunOreChunks.MOD_ID)) {
                have.add(resource.itemId());
            }
        }
    }

    private static boolean isUpstreamWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (UpstreamOreChunks.GEO_MINER.equals(recipe.type())) {
            return geoMinerRecipeRegistered(recipes, recipe.result());
        }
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