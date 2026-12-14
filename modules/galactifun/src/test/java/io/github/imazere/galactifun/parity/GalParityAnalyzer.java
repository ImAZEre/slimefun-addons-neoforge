package io.github.imazere.galactifun.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Fillable parity snapshot for upstream Galactifun roster (survival + RecipeMatcher). */
public final class GalParityAnalyzer {
    private static final Set<String> PORT_ONLY = Set.of("oxygen_canister", "oxygen_collector");

    private GalParityAnalyzer() {}

    public static ParitySnapshot analyze(SlimefunApi api, Set<SlimefunItemId> roster) {
        GalRecipeReachability.ReachabilityResult reach =
                GalRecipeReachability.analyze(api, GalSurvivalSources.forReachability(api));

        Set<SlimefunItemId> obtainable = new HashSet<>(reach.reachableIds());
        obtainable.addAll(GalSurvivalSources.forReachability(api));

        List<SlimefunItemId> missing = new ArrayList<>();
        List<SlimefunItemId> partial = new ArrayList<>();
        int full = 0;

        RecipeRegistry recipes = api.recipes();
        for (SlimefunItemId id : roster) {
            Optional<SlimefunRecipe> recipe =
                    recipes.recipes().stream().filter(r -> r.result().equals(id)).findFirst();
            boolean survivalOk = obtainable.contains(id);
            boolean matcherOk = recipe.map(r -> recipeMatchesMatcher(recipes, r, obtainable)).orElse(true);

            if (recipe.isPresent()
                    && (recipe.get().type() == RecipeType.NULL
                            || recipe.get().type().equals(Machines.WORLD_GEN_TYPE)
                            || recipe.get().type().equals(Machines.ALIEN_DROP_TYPE))) {
                survivalOk = obtainable.contains(id);
                matcherOk = true;
            } else if (recipe.isPresent() && !recipe.get().ingredients().isEmpty()) {
                survivalOk = survivalOk && ingredientsReachable(recipe.get(), obtainable);
            }

            if (!survivalOk) {
                missing.add(id);
            } else if (!matcherOk) {
                partial.add(id);
            } else {
                full++;
            }
        }

        return new ParitySnapshot(full, partial.size(), missing.size(), partial, missing);
    }

    public static Set<SlimefunItemId> registeredUpstreamRoster(SlimefunApi api) {
        Set<SlimefunItemId> roster = new HashSet<>();
        api.items()
                .all()
                .forEach(item -> {
                    SlimefunItemId id = item.getId();
                    if (!Galactifun.MOD_ID.equals(id.namespace())) {
                        return;
                    }
                    if (PORT_ONLY.contains(id.path())) {
                        return;
                    }
                    roster.add(id);
                });
        return roster;
    }

    private static boolean recipeMatchesMatcher(
            RecipeRegistry recipes, SlimefunRecipe recipe, Set<SlimefunItemId> materialPool) {
        if (recipe.type() == RecipeType.NULL || recipe.ingredients().isEmpty()) {
            return true;
        }
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient == null) {
                offered.add(LogicalItemStack.EMPTY);
                continue;
            }
            LogicalItemStack stack = stackFor(ingredient, materialPool);
            if (stack == null) {
                return false;
            }
            offered.add(stack);
        }
        if (recipe.ingredients().size() == 9) {
            return RecipeMatcher.findCrafting(recipes.recipes(), recipe.type(), offered)
                    .filter(r -> r == recipe)
                    .isPresent();
        }
        return recipes.findShapeless(recipe.type(), offered).filter(r -> r == recipe).isPresent();
    }

    private static boolean ingredientsReachable(SlimefunRecipe recipe, Set<SlimefunItemId> pool) {
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient.slimefunId().filter(pool::contains).isEmpty()
                    && ingredient.vanillaItemId().isEmpty()) {
                return false;
            }
            if (ingredient.slimefunId().isPresent() && !pool.contains(ingredient.slimefunId().get())) {
                return false;
            }
        }
        return true;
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

    public record ParitySnapshot(
            int full, int partial, int missing, List<SlimefunItemId> partialIds, List<SlimefunItemId> missingIds) {

        public int fillableGaps() {
            return partial + missing;
        }

        public String summary() {
            return "FULL="
                    + full
                    + " PARTIAL="
                    + partial
                    + " MISSING="
                    + missing
                    + " (roster="
                    + (full + partial + missing)
                    + ")";
        }

        public String sampleFailures(int limit) {
            StringBuilder sb = new StringBuilder();
            int n = 0;
            for (SlimefunItemId id : missingIds) {
                if (n++ >= limit) {
                    break;
                }
                sb.append("  MISSING ").append(id).append('\n');
            }
            for (SlimefunItemId id : partialIds) {
                if (n++ >= limit) {
                    break;
                }
                sb.append("  PARTIAL ").append(id).append('\n');
            }
            if (n >= limit) {
                sb.append("  ...\n");
            }
            return sb.toString();
        }
    }
}