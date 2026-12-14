package io.github.imazere.galactifun.content;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.parity.GalRecipeReachability;
import io.github.imazere.galactifun.parity.GalSurvivalSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** RecipeMatcher + survival obtainability counters for all bound galactifun ids. */
public final class GalParityProbe {
    public record Result(
            int bound,
            int partial,
            int missing,
            int matcherFail,
            int shadowed,
            int obtainable,
            List<SlimefunItemId> matcherFails,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainable) {

        public String line() {
            return "PARTIAL="
                    + partial
                    + " MISSING="
                    + missing
                    + " matcherFail="
                    + matcherFail
                    + " shadowed="
                    + shadowed
                    + " obtainable="
                    + obtainable
                    + "/"
                    + bound;
        }
    }

    private GalParityProbe() {}

    public static Result analyze(SlimefunApi api) {
        Set<SlimefunItemId> bound = boundGalactifunIds(api);
        RecipeRegistry recipes = api.recipes();

        List<SlimefunItemId> matcherFails = new ArrayList<>();
        List<SlimefunItemId> shadowedResults = new ArrayList<>();

        GalRecipeReachability.ReachabilityResult reach =
                GalRecipeReachability.analyze(api, GalSurvivalSources.forReachability(api));
        Set<SlimefunItemId> obtainable = new HashSet<>(reach.reachableIds());
        obtainable.addAll(GalSurvivalSources.forReachability(api));

        for (SlimefunItemId id : bound) {
            Optional<SlimefunRecipe> recipe =
                    recipes.recipes().stream().filter(r -> r.result().equals(id)).findFirst();
            if (recipe.isEmpty()) {
                continue;
            }
            SlimefunRecipe r = recipe.get();
            if (isSkippedObtainability(r)) {
                continue;
            }
            if (!winningRecipe(recipes, r)) {
                shadowedResults.add(id);
                continue;
            }
            if (!recipeMatchesMatcher(r, obtainable)) {
                matcherFails.add(id);
            }
        }

        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (SlimefunItemId id : bound) {
            Optional<SlimefunRecipe> recipe =
                    recipes.recipes().stream().filter(r -> r.result().equals(id)).findFirst();
            if (recipe.isPresent() && isSkippedObtainability(recipe.get())) {
                continue;
            }
            if (!obtainable.contains(id)) {
                unobtainable.add(id);
            }
        }

        int missing = unobtainable.size();
        int partial = matcherFails.size() + shadowedResults.size();
        int got = bound.size() - missing;
        return new Result(
                bound.size(),
                partial,
                missing,
                matcherFails.size(),
                shadowedResults.size(),
                got,
                matcherFails,
                shadowedResults,
                unobtainable);
    }

    private static Set<SlimefunItemId> boundGalactifunIds(SlimefunApi api) {
        Set<SlimefunItemId> bound = new HashSet<>();
        api.items()
                .all()
                .forEach(
                        item -> {
                            SlimefunItemId id = item.getId();
                            if (Galactifun.MOD_ID.equals(id.namespace())) {
                                bound.add(id);
                            }
                        });
        return bound;
    }

    private static boolean isSkippedObtainability(SlimefunRecipe recipe) {
        if (recipe.type() == RecipeType.NULL) {
            return true;
        }
        if (recipe.type().equals(Machines.WORLD_GEN_TYPE) || recipe.type().equals(Machines.ALIEN_DROP_TYPE)) {
            return true;
        }
        return recipe.ingredients().isEmpty();
    }

    private static List<LogicalItemStack> stacksForRecipe(SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            if (ing == null) {
                offered.add(LogicalItemStack.EMPTY);
            } else {
                offered.add(ing.required());
            }
        }
        return offered;
    }

    private static boolean winningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (recipe.type() == RecipeType.NULL || recipe.ingredients().isEmpty()) {
            return true;
        }
        List<LogicalItemStack> offered = stacksForRecipe(recipe);
        if (recipe.ingredients().size() == 9) {
            Optional<SlimefunRecipe> hit = firstShapedMatch(recipes, recipe.type(), offered);
            return hit.isPresent() && hit.get() == recipe;
        }
        return RecipeMatcher.matchesShapeless(recipe, offered);
    }

    private static Optional<SlimefunRecipe> firstShapedMatch(
            RecipeRegistry recipes, RecipeType type, List<LogicalItemStack> grid) {
        for (SlimefunRecipe candidate : recipes.recipes()) {
            if (!candidate.type().equals(type)) {
                continue;
            }
            if (RecipeMatcher.matchesShaped(candidate, grid)) {
                return Optional.of(candidate);
            }
        }
        return Optional.empty();
    }

    private static boolean recipeMatchesMatcher(SlimefunRecipe recipe, Set<SlimefunItemId> pool) {
        if (recipe.ingredients().isEmpty()) {
            return true;
        }
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient == null) {
                offered.add(LogicalItemStack.EMPTY);
                continue;
            }
            LogicalItemStack stack = stackFor(ingredient, pool);
            if (stack == null) {
                return false;
            }
            offered.add(stack);
        }
        if (recipe.ingredients().size() == 9) {
            return RecipeMatcher.matchesShaped(recipe, offered);
        }
        return RecipeMatcher.matchesShapeless(recipe, offered);
    }

    private static LogicalItemStack stackFor(RecipeIngredient ingredient, Set<SlimefunItemId> pool) {
        return ingredient
                .slimefunId()
                .filter(pool::contains)
                .map(id -> LogicalItemStack.ofSlimefun(id, ingredient.count()))
                .orElseGet(
                        () ->
                                ingredient
                                        .vanillaItemId()
                                        .map(v -> LogicalItemStack.ofVanilla(v, ingredient.count()))
                                        .orElse(null));
    }
}