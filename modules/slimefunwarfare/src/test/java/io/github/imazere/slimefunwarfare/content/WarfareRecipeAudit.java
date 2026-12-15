package io.github.imazere.slimefunwarfare.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.recipe.WarfareUpstreamRecipes;
import io.github.imazere.slimefunwarfare.world.WarfareSurvivalSources;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

public final class WarfareRecipeAudit {
    public record Result(
            int shadowedRecipes,
            int winningRecipes,
            int fillableObtainable,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableFillable) {}

    private WarfareRecipeAudit() {}

    public static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();
        List<SlimefunItemId> shadowed = new ArrayList<>();

        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(SlimefunWarfare.MOD_ID)) {
                continue;
            }
            if (!WarfareFillableBar.ALL.contains(recipe.result())) {
                continue;
            }
            if (!isWinning(recipes, recipe)
                    && !WarfareUpstreamRecipes.GEO_MINER.equals(recipe.type())
                    && !isWarfareMachineType(recipe.type())) {
                shadowed.add(recipe.result());
            }
        }

        Set<SlimefunItemId> have = new LinkedHashSet<>(WarfareSurvivalSources.bootstrap(api));
        boolean changed = true;
        while (changed) {
            changed = false;
            for (int i = coreRecipeCount; i < all.size(); i++) {
                SlimefunRecipe recipe = all.get(i);
                if (!recipe.result().namespace().equals(SlimefunWarfare.MOD_ID)) {
                    continue;
                }
                if (!WarfareFillableBar.ALL.contains(recipe.result())) {
                    continue;
                }
                if (WarfareFillableBar.isPortOnly(recipe.result())) {
                    continue;
                }
                if (have.contains(recipe.result())) {
                    continue;
                }
                if (RecipeType.NULL.equals(recipe.type())) {
                    continue;
                }
                if (WarfareUpstreamRecipes.GEO_MINER.equals(recipe.type())) {
                    have.add(recipe.result());
                    changed = true;
                    continue;
                }
                if (!isWinning(recipes, recipe)
                        && !geoMinerRegistered(recipes, recipe.result())
                        && !isWarfareMachineType(recipe.type())) {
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
                    if (ns.equals(SlimefunWarfare.MOD_ID) && !have.contains(sf.get())) {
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
        for (SlimefunItemId id : WarfareFillableBar.ALL) {
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }
        int obtainable = WarfareFillableBar.FILLABLE_COUNT - unobtainable.size();
        return new Result(shadowed.size(), WarfareFillableBar.FILLABLE_COUNT - shadowed.size(), obtainable, shadowed, unobtainable);
    }

    private static boolean geoMinerRegistered(RecipeRegistry recipes, SlimefunItemId result) {
        for (SlimefunRecipe recipe : recipes.recipes()) {
            if (result.equals(recipe.result())
                    && WarfareUpstreamRecipes.GEO_MINER.equals(recipe.type())
                    && recipe.ingredients().size() == 9
                    && recipe.ingredients().stream().allMatch(RecipeIngredient::isEmptySlot)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isWarfareMachineType(RecipeType type) {
        return Machines.BULLET_PRESS_TYPE.equals(type)
                || Machines.EXPLOSIVE_SYNTH_TYPE.equals(type)
                || Machines.AIR_LIQUEFIER_TYPE.equals(type)
                || Machines.BOOMINATOR_TYPE.equals(type)
                || Machines.ION_SEPARATOR_TYPE.equals(type)
                || Machines.METEOR_ATTRACTOR_TYPE.equals(type)
                || Machines.ELEMENT_FORGE_TYPE.equals(type);
    }

    private static boolean isWinning(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (WarfareUpstreamRecipes.GEO_MINER.equals(recipe.type())) {
            return geoMinerRegistered(recipes, recipe.result());
        }
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            offered.add(ing.required());
        }
        if (recipe.ingredients().size() == 9) {
            List<LogicalItemStack> grid = new ArrayList<>();
            for (RecipeIngredient ing : recipe.ingredients()) {
                grid.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
            }
            Optional<SlimefunRecipe> hit = recipes.findCrafting(recipe.type(), grid);
            return hit.isPresent() && hit.get().result().equals(recipe.result());
        }
        Optional<SlimefunRecipe> hit = recipes.findShapeless(recipe.type(), offered);
        return hit.isPresent() && hit.get().result().equals(recipe.result());
    }
}