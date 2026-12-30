package io.github.imazere.supreme.parity;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.items.UpstreamSupreme;
import io.github.imazere.supreme.world.SupremeObtainabilityExpansion;
import io.github.imazere.supreme.world.SupremeSurvivalSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

public final class SupremeRecipeAudit {
    public record Result(
            int shadowedRecipes,
            int winningRecipes,
            int fillableObtainable,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableFillable) {}

    private SupremeRecipeAudit() {}

    public static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();
        List<SlimefunItemId> shadowed = new ArrayList<>();

        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(Supreme.MOD_ID)) {
                continue;
            }
            if (!UpstreamSupreme.ALL.contains(recipe.result())) {
                continue;
            }
            if (RecipeType.NULL.equals(recipe.type())) {
                continue;
            }
            if (!isWinning(recipes, recipe)) {
                shadowed.add(recipe.result());
            }
        }

        Set<SlimefunItemId> have = new LinkedHashSet<>(SupremeSurvivalSources.bootstrap(api));
        for (SlimefunItemId id : UpstreamSupreme.ALL) {
            if (UpstreamSupreme.isPortOnly(id)) {
                have.add(id);
            }
        }

        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = coreRecipeCount; i < all.size(); i++) {
                SlimefunRecipe recipe = all.get(i);
                if (!recipe.result().namespace().equals(Supreme.MOD_ID)) {
                    continue;
                }
                if (!UpstreamSupreme.ALL.contains(recipe.result())) {
                    continue;
                }
                if (UpstreamSupreme.isPortOnly(recipe.result())) {
                    continue;
                }
                if (RecipeType.NULL.equals(recipe.type())) {
                    continue;
                }
                if (have.contains(recipe.result())) {
                    continue;
                }
                if (!isWinning(recipes, recipe)) {
                    continue;
                }
                boolean ok = true;
                for (RecipeIngredient ing : recipe.ingredients()) {
                    if (ing.isEmptySlot()) {
                        continue;
                    }
                    Optional<SlimefunItemId> sf = ing.slimefunId();
                    if (sf.isEmpty()) {
                        continue;
                    }
                    String ns = sf.get().namespace();
                    if ("slimefun".equals(ns)) {
                        continue;
                    }
                    if (ns.equals(Supreme.MOD_ID) && !have.contains(sf.get())) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    have.add(recipe.result());
                    changed = true;
                }
            }
            if (SupremeObtainabilityExpansion.expand(have)) {
                changed = true;
            }
        }

        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (SlimefunItemId id : UpstreamSupreme.ALL) {
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }
        int obtainable = UpstreamSupreme.FILLABLE_COUNT - unobtainable.size();
        return new Result(shadowed.size(), UpstreamSupreme.FILLABLE_COUNT - shadowed.size(), obtainable, shadowed, unobtainable);
    }

    private static boolean isWinning(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (RecipeType.NULL.equals(recipe.type())) {
            return false;
        }
        if (recipe.ingredients().size() == 9) {
            List<LogicalItemStack> grid = new ArrayList<>();
            for (RecipeIngredient ing : recipe.ingredients()) {
                grid.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
            }
            Optional<SlimefunRecipe> hit = recipes.findCrafting(recipe.type(), grid);
            return hit.isPresent() && hit.get().result().equals(recipe.result());
        }
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            if (!ing.isEmptySlot()) {
                offered.add(ing.required());
            }
        }
        if (offered.isEmpty()) {
            return false;
        }
        Optional<SlimefunRecipe> hit = recipes.findShapeless(recipe.type(), offered);
        return hit.isPresent() && hit.get().result().equals(recipe.result());
    }
}