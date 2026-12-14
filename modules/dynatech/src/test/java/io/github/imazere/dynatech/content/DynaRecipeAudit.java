package io.github.imazere.dynatech.content;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.dynatech.world.DynaSurvivalSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict parity counters for DynaTech recipe identity matching and survival obtainability. */
final class DynaRecipeAudit {
    record Result(
            int matcherOk,
            int matcherFail,
            int shadowed,
            int rosterObtainable,
            int rosterTotal,
            List<SlimefunItemId> unreachableRoster) {}

    private DynaRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();
        int matcherOk = 0;
        int matcherFail = 0;
        int shadowed = 0;
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(DynaTech.MOD_ID)) {
                continue;
            }
            if (!isCraftingIdentityRecipe(recipe)) {
                continue;
            }
            Optional<SlimefunRecipe> hit = winningLookup(recipes, recipe);
            if (hit.isEmpty()) {
                matcherFail++;
            } else if (hit.get().result().equals(recipe.result())) {
                matcherOk++;
            } else {
                shadowed++;
            }
        }

        Set<SlimefunItemId> roster = DynaMechanicsRoster.ids();
        Set<SlimefunItemId> reachable = reachability(api);
        List<SlimefunItemId> unreachable = new ArrayList<>();
        for (SlimefunItemId id : roster) {
            if (!reachable.contains(id)) {
                unreachable.add(id);
            }
        }
        int obtainable = roster.size() - unreachable.size();
        return new Result(
                matcherOk, matcherFail, shadowed, obtainable, roster.size(), List.copyOf(unreachable));
    }

    private static boolean isCraftingIdentityRecipe(SlimefunRecipe recipe) {
        if (recipe.type() == RecipeType.NULL || recipe.type() == RecipeType.MACHINE) {
            return false;
        }
        return !recipe.type().namespace().equals(DynaTech.MOD_ID);
    }

    private static Optional<SlimefunRecipe> winningLookup(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (recipe.type() == RecipeType.NULL || recipe.ingredients().isEmpty()) {
            return Optional.of(recipe);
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
            return recipes.findCrafting(recipe.type(), grid);
        }
        return recipes.findShapeless(recipe.type(), offered);
    }

    private static Set<SlimefunItemId> reachability(SlimefunApi api) {
        Set<SlimefunItemId> reachable = new HashSet<>(DynaSurvivalSources.forReachability());
        reachable.addAll(slimefunProgressionRoots(api));
        boolean changed = true;
        while (changed) {
            changed = false;
            for (SlimefunRecipe recipe : api.recipes().recipes()) {
                if (recipe.type() == RecipeType.NULL) {
                    continue;
                }
                if (!recipe.result().namespace().equals(DynaTech.MOD_ID)) {
                    continue;
                }
                boolean ok = true;
                for (RecipeIngredient ing : recipe.ingredients()) {
                    Optional<SlimefunItemId> sf = ing.slimefunId();
                    if (sf.isPresent() && sf.get().namespace().equals(DynaTech.MOD_ID) && !reachable.contains(sf.get())) {
                        ok = false;
                        break;
                    }
                }
                if (ok && reachable.add(recipe.result())) {
                    changed = true;
                }
            }
        }
        return reachable;
    }

    private static Set<SlimefunItemId> slimefunProgressionRoots(SlimefunApi api) {
        Set<SlimefunItemId> roots = new HashSet<>();
        roots.add(new SlimefunItemId("slimefun", "basic_machine_frame"));
        roots.add(new SlimefunItemId("slimefun", "advanced_machine_frame"));
        roots.add(new SlimefunItemId("slimefun", "carbonado"));
        roots.add(new SlimefunItemId("slimefun", "energy_regulator"));
        roots.add(new SlimefunItemId("slimefun", "energy_connector"));
        roots.add(new SlimefunItemId("slimefun", "cargo_motor"));
        roots.add(new SlimefunItemId("slimefun", "cargo_input_node"));
        roots.add(new SlimefunItemId("slimefun", "cargo_output_node"));
        roots.add(new SlimefunItemId("slimefun", "big_capacitor"));
        roots.add(new SlimefunItemId("slimefun", "large_capacitor"));
        roots.add(new SlimefunItemId("slimefun", "medium_capacitor"));
        roots.add(new SlimefunItemId("slimefun", "small_capacitor"));
        roots.add(new SlimefunItemId("slimefun", "ender_rune"));
        roots.add(new SlimefunItemId("slimefun", "gold_24k_block"));
        return roots;
    }
}