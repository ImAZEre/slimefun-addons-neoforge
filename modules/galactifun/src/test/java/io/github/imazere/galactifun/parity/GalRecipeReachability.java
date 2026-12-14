package io.github.imazere.galactifun.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** BFS survival reachability for galactifun recipes. */
public final class GalRecipeReachability {
    private GalRecipeReachability() {}

    public static ReachabilityResult analyze(SlimefunApi api, Set<SlimefunItemId> seeds) {
        Set<SlimefunItemId> reachable = new HashSet<>(seeds);
        boolean changed = true;
        while (changed) {
            changed = false;
            for (SlimefunRecipe recipe : api.recipes().recipes()) {
                if (recipe.type() == RecipeType.NULL
                        || recipe.type().equals(io.github.imazere.galactifun.items.Machines.WORLD_GEN_TYPE)
                        || recipe.type().equals(io.github.imazere.galactifun.items.Machines.ALIEN_DROP_TYPE)) {
                    continue;
                }
                if (!ingredientsReachable(recipe, reachable)) {
                    continue;
                }
                SlimefunItemId result = recipe.result();
                if (api.items().contains(result) && reachable.add(result)) {
                    changed = true;
                }
            }
        }
        return new ReachabilityResult(Set.copyOf(reachable));
    }

    private static boolean ingredientsReachable(SlimefunRecipe recipe, Set<SlimefunItemId> reachable) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            LogicalItemStack stack = stackForIngredient(ingredient, reachable);
            if (stack == null) {
                return false;
            }
            offered.add(stack);
        }
        return recipeMatches(recipe, offered);
    }

    static boolean recipeMatches(SlimefunRecipe recipe, List<LogicalItemStack> offered) {
        if (recipe.ingredients().size() == 9) {
            return RecipeMatcher.matchesShaped(recipe, offered);
        }
        return RecipeMatcher.matchesShapeless(recipe, offered);
    }

    static LogicalItemStack stackForIngredient(RecipeIngredient ingredient, Set<SlimefunItemId> reachable) {
        if (ingredient.isEmptySlot()) {
            return LogicalItemStack.EMPTY;
        }
        var slimefun = ingredient.slimefunId();
        if (slimefun.isPresent()) {
            SlimefunItemId id = slimefun.get();
            if ("minecraft".equals(id.namespace()) || "slimefun".equals(id.namespace()) || reachable.contains(id)) {
                return LogicalItemStack.ofSlimefun(id, ingredient.count());
            }
            return null;
        }
        var vanilla = ingredient.vanillaItemId();
        if (vanilla.isPresent()) {
            return LogicalItemStack.ofVanilla(vanilla.get(), ingredient.count());
        }
        return null;
    }

    public record ReachabilityResult(Set<SlimefunItemId> reachableIds) {}
}
