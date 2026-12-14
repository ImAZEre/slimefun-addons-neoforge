package io.github.imazere.gastronomicon.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.gastronomicon.world.GastroObtainability;
import io.github.imazere.gastronomicon.world.GastroWildHarvestCatalog;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.gastronomicon.recipe.GastroRecipeMatching;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Authoritative fillable parity snapshot: survival obtainability plus core {@link RecipeMatcher}
 * probes on every registered gastro recipe.
 */
public final class GastroParityAnalyzer {
    private GastroParityAnalyzer() {}

    public static ParitySnapshot analyze(SlimefunApi api, Set<SlimefunItemId> gastroRegistered) {
        Set<SlimefunItemId> worldDrops = GastroWildHarvestCatalog.allWorldDropIds();
        GastroRecipeReachability.ReachabilityResult reach =
                GastroRecipeReachability.analyze(api, gastroRegistered, GastroSurvivalSources.forReachability());

        Set<SlimefunItemId> obtainable =
                GastroObtainability.expandPlantHarvest(reach.reachableIds());
        obtainable = new HashSet<>(obtainable);
        obtainable.addAll(worldDrops);
        obtainable.addAll(GastroObtainability.workstationSlimefunLoot());
        obtainable = GastroObtainability.expandPlantHarvest(obtainable);

        List<SlimefunItemId> missing = new ArrayList<>();
        List<SlimefunItemId> partial = new ArrayList<>();
        int full = 0;

        RecipeRegistry recipes = api.recipes();
        for (SlimefunItemId id : gastroRegistered) {
            Optional<SlimefunRecipe> recipe =
                    recipes.recipes().stream().filter(r -> r.result().equals(id)).findFirst();
            boolean survivalOk = obtainable.contains(id);
            boolean matcherOk =
                    recipe.map(r -> recipeMatchesMatcher(api.recipes(), r, reachable(reach, worldDrops)))
                            .orElse(true);

            if (GastroPerfectFoods.isPerfect(id)) {
                survivalOk = obtainable.contains(GastroPerfectFoods.baseId(id));
                matcherOk = true;
            } else if (recipe.isPresent() && recipe.get().type() == RecipeType.NULL) {
                // Upstream NULL = wild harvest, traps, fishing nets, or planting — not shapeless crafts.
                survivalOk = obtainable.contains(id);
                matcherOk = true;
            } else if (recipe.isPresent() && !recipe.get().ingredients().isEmpty()) {
                survivalOk = survivalOk && ingredientsReachableFromOffered(recipe.get(), reachable(reach, worldDrops));
            }

            boolean itemSetupOk = upstreamItemSetupOk(id, recipe);

            if (!survivalOk) {
                missing.add(id);
            } else if (!matcherOk || !itemSetupOk) {
                partial.add(id);
            } else {
                full++;
            }
        }

        return new ParitySnapshot(full, partial.size(), missing.size(), partial, missing);
    }

    private static boolean upstreamItemSetupOk(SlimefunItemId id, Optional<SlimefunRecipe> recipe) {
        if (GastroPerfectFoods.isPerfect(id)) {
            return true;
        }
        Optional<GastroUpstreamCraftCatalog.CraftExpectation> craft =
                GastroUpstreamCraftCatalog.forPortId(id);
        if (craft.isPresent()) {
            return recipe.filter(r -> GastroItemSetupFidelity.matchesUpstream(r, craft.get())).isPresent();
        }
        Optional<GastroUpstreamStationCatalog.StationExpectation> station =
                GastroUpstreamStationCatalog.forPortId(id);
        if (station.isEmpty()) {
            return true;
        }
        return recipe.filter(r -> GastroItemSetupFidelity.matchesStation(r, station.get())).isPresent();
    }

    private static Set<SlimefunItemId> reachable(
            GastroRecipeReachability.ReachabilityResult reach, Set<SlimefunItemId> worldDrops) {
        Set<SlimefunItemId> all = new HashSet<>(reach.reachableIds());
        all.addAll(worldDrops);
        return all;
    }

    private static boolean recipeMatchesMatcher(
            RecipeRegistry recipes, SlimefunRecipe recipe, Set<SlimefunItemId> materialPool) {
        if (recipe.type() == RecipeType.NULL || recipe.ingredients().isEmpty()) {
            return true;
        }
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            LogicalItemStack stack = stackForIngredient(ingredient, materialPool);
            if (stack == null) {
                return false;
            }
            offered.add(stack);
        }
        return GastroRecipeMatching.recipeMatchesProbe(recipes, recipe, offered);
    }

    private static boolean ingredientsReachableFromOffered(SlimefunRecipe recipe, Set<SlimefunItemId> materialPool) {
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (stackForIngredient(ingredient, materialPool) == null) {
                return false;
            }
        }
        return true;
    }

    private static LogicalItemStack stackForIngredient(RecipeIngredient ingredient, Set<SlimefunItemId> materialPool) {
        if (ingredient.isEmptySlot()) {
            return LogicalItemStack.EMPTY;
        }
        var slimefun = ingredient.slimefunId();
        if (slimefun.isPresent() && materialPool.contains(slimefun.get())) {
            return LogicalItemStack.ofSlimefun(slimefun.get(), ingredient.count());
        }
        var vanilla = ingredient.vanillaItemId();
        if (vanilla.isPresent()) {
            return LogicalItemStack.ofVanilla(vanilla.get(), ingredient.count());
        }
        return null;
    }

    public static Set<SlimefunItemId> allGastroItems(SlimefunApi api) {
        Set<SlimefunItemId> gastro = new HashSet<>();
        api.items()
                .all()
                .forEach(item -> {
                    SlimefunItemId id = item.getId();
                    if (Gastronomicon.MOD_ID.equals(id.namespace())) {
                        gastro.add(id);
                    }
                });
        return gastro;
    }

    public record ParitySnapshot(
            int full, int partial, int missing, List<SlimefunItemId> partialIds, List<SlimefunItemId> missingIds) {

        public int fillableGaps() {
            return partial + missing;
        }

        public String summary() {
            return "FULL=" + full + " PARTIAL=" + partial + " MISSING=" + missing + " (registered gastro items="
                    + (full + partial + missing) + ")";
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