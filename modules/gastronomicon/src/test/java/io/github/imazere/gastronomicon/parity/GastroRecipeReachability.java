package io.github.imazere.gastronomicon.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.gastronomicon.world.GastroObtainability;

/**
 * Survival reachability over shapeless recipes using core {@link RecipeMatcher} ingredient rules.
 */
public final class GastroRecipeReachability {
    private static final Set<String> VANILLA_STARTERS = GastroVanillaStarters.IDS;

    private GastroRecipeReachability() {}

    public static ReachabilityResult analyze(
            SlimefunApi api, Set<SlimefunItemId> gastroRegistered, Set<SlimefunItemId> worldSources) {
        Set<SlimefunItemId> reachable = new HashSet<>(worldSources);
        reachable.addAll(GastroObtainability.workstationSlimefunLoot());
        reachable.addAll(GastroObtainability.expandPlantHarvest(reachable));
        boolean changed = true;
        while (changed) {
            changed = false;
            for (SlimefunRecipe recipe : api.recipes().recipes()) {
                if (recipe.type() == RecipeType.NULL) {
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
            Set<SlimefunItemId> harvested = GastroObtainability.expandPlantHarvest(reachable);
            if (reachable.addAll(harvested)) {
                changed = true;
            }
        }

        int full = 0;
        int missing = 0;
        for (SlimefunItemId id : gastroRegistered) {
            if (reachable.contains(id)) {
                full++;
            } else {
                missing++;
            }
        }
        return new ReachabilityResult(full, 0, missing, Set.copyOf(reachable));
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
        return RecipeMatcher.matchesShapeless(recipe, offered);
    }

    private static LogicalItemStack stackForIngredient(RecipeIngredient ingredient, Set<SlimefunItemId> reachable) {
        var slimefun = ingredient.slimefunId();
        if (slimefun.isPresent() && reachable.contains(slimefun.get())) {
            return LogicalItemStack.ofSlimefun(slimefun.get(), ingredient.count());
        }
        var vanilla = ingredient.vanillaItemId();
        if (vanilla.isPresent()) {
            return LogicalItemStack.ofVanilla(vanilla.get(), ingredient.count());
        }
        return null;
    }

    public record ReachabilityResult(int full, int partial, int missing, Set<SlimefunItemId> reachableIds) {}

    public static boolean menuRecipeMatches(RecipeRegistry recipes, RecipeType type, List<LogicalItemStack> offered) {
        return recipes.findShapeless(type, offered).isPresent();
    }
}