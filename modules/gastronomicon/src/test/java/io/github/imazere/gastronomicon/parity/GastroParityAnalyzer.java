package io.github.imazere.gastronomicon.parity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.gastronomicon.world.GastroObtainability;
import io.github.imazere.gastronomicon.world.GastroStrictObtainability;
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
 * Fillable parity snapshots: harness (seeded reachability) vs strict independent (honest wild BFS).
 */
public final class GastroParityAnalyzer {
    private GastroParityAnalyzer() {}

    /** Harness lens: {@link GastroSurvivalSources#forReachability()} and seeded passive loot. */
    public static ParitySnapshot analyze(SlimefunApi api, Set<SlimefunItemId> gastroRegistered) {
        return analyzeInternal(api, gastroRegistered, true);
    }

    /**
     * Strict lens for upstream independent confirm: wild-only BFS roots, no trap/net loot seeds, real
     * recipe probes on {@code perfect_*} rows.
     */
    public static ParitySnapshot analyzeStrict(SlimefunApi api, Set<SlimefunItemId> gastroRegistered) {
        return analyzeInternal(api, gastroRegistered, false);
    }

    /** Strict lens on the upstream fillable port id set (craft + station + {@code perfect_*} rows). */
    public static ParitySnapshot analyzeStrictFillable(SlimefunApi api) {
        return analyzeStrict(api, upstreamFillablePortIds(api));
    }

    /**
     * Independent mechanics overlay: strict analyzer FULL only when {@link GastroParityGameplay} reports
     * upstream workstation behavior is wired (tools, containers, fermenter water, multi-stove heat, etc.).
     */
    public static ParitySnapshot analyzeStrictMechanicsFillable(SlimefunApi api) {
        ParitySnapshot strict = analyzeStrictFillable(api);
        Set<SlimefunItemId> fillable = upstreamFillablePortIds(api);
        int full = 0;
        int partial = 0;
        List<SlimefunItemId> partialIds = new ArrayList<>();
        List<SlimefunItemId> missingIds = new ArrayList<>(strict.missingIds());
        int missing = strict.missing();

        for (SlimefunItemId id : fillable) {
            if (strict.missingIds().contains(id)) {
                continue;
            }
            if (strict.partialIds().contains(id)) {
                partial++;
                partialIds.add(id);
                continue;
            }
            if (GastroParityGameplay.satisfiesMechanics(id, api)) {
                full++;
            } else {
                partial++;
                partialIds.add(id);
            }
        }
        return new ParitySnapshot(full, partial, missing, partialIds, missingIds);
    }

    private static ParitySnapshot analyzeInternal(
            SlimefunApi api, Set<SlimefunItemId> gastroRegistered, boolean harnessLens) {
        Set<SlimefunItemId> worldDrops = GastroWildHarvestCatalog.allWorldDropIds();
        GastroRecipeReachability.ReachabilityResult reach =
                harnessLens
                        ? GastroRecipeReachability.analyze(
                                api, gastroRegistered, GastroSurvivalSources.forReachability())
                        : strictReachability(api, gastroRegistered);

        Set<SlimefunItemId> obtainable;
        if (harnessLens) {
            obtainable = GastroObtainability.expandPlantHarvest(reach.reachableIds());
            obtainable = new HashSet<>(obtainable);
            obtainable.addAll(worldDrops);
            obtainable.addAll(GastroObtainability.workstationSlimefunLoot());
            obtainable = GastroObtainability.expandPlantHarvest(obtainable);
        } else {
            obtainable = new HashSet<>(reach.reachableIds());
            obtainable.addAll(worldDrops);
            obtainable = GastroStrictObtainability.expandStrictSurvival(api, obtainable);
        }

        List<SlimefunItemId> missing = new ArrayList<>();
        List<SlimefunItemId> partial = new ArrayList<>();
        int full = 0;

        RecipeRegistry recipes = api.recipes();
        Set<SlimefunItemId> materials =
                harnessLens ? reachable(reach, worldDrops) : strictMaterials(api, reach, worldDrops);
        for (SlimefunItemId id : gastroRegistered) {
            Optional<SlimefunRecipe> recipe =
                    recipes.recipes().stream().filter(r -> r.result().equals(id)).findFirst();
            boolean survivalOk = obtainable.contains(id);
            boolean matcherOk =
                    recipe.map(r -> recipeMatchesMatcher(api.recipes(), r, materials)).orElse(true);

            if (GastroPerfectFoods.isPerfect(id)) {
                SlimefunItemId base = GastroPerfectFoods.baseId(id);
                survivalOk = obtainable.contains(base);
                if (harnessLens) {
                    matcherOk = true;
                } else {
                    matcherOk =
                            recipe.map(r -> recipeMatchesMatcher(api.recipes(), r, materials)).orElse(false);
                }
            } else if (recipe.isPresent() && recipe.get().type() == RecipeType.NULL) {
                survivalOk = obtainable.contains(id);
                matcherOk = true;
            } else if (recipe.isPresent() && !recipe.get().ingredients().isEmpty()) {
                survivalOk = survivalOk && ingredientsReachableFromOffered(recipe.get(), materials);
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

    private static GastroRecipeReachability.ReachabilityResult strictReachability(
            SlimefunApi api, Set<SlimefunItemId> gastroRegistered) {
        Set<SlimefunItemId> seeds = new HashSet<>(GastroSurvivalSources.forHonestReachability());
        GastroRecipeReachability.ReachabilityResult last = null;
        for (int pass = 0; pass < 24; pass++) {
            last = GastroRecipeReachability.analyzeHonest(api, gastroRegistered, seeds);
            Set<SlimefunItemId> grown = new HashSet<>(seeds);
            grown.addAll(last.reachableIds());
            grown.addAll(GastroStrictObtainability.expandStrictSurvival(api, last.reachableIds()));
            grown.addAll(
                    GastroStrictObtainability.crossAddonIngredientsForReachableRecipes(api, last.reachableIds()));
            grown.addAll(GastroStrictStationBootstrap.ingredientsForReachableWorkstations(last.reachableIds()));
            grown.addAll(
                    GastroStrictObtainability.crossAddonIngredientsForPendingGastroCrafts(api, last.reachableIds()));
            if (grown.equals(seeds)) {
                break;
            }
            seeds = grown;
        }
        return last;
    }

    private static Set<SlimefunItemId> strictMaterials(
            SlimefunApi api,
            GastroRecipeReachability.ReachabilityResult reach,
            Set<SlimefunItemId> worldDrops) {
        Set<SlimefunItemId> materials = new HashSet<>(reach.reachableIds());
        materials.addAll(worldDrops);
        materials = GastroStrictObtainability.expandStrictSurvival(api, materials);
        return materials;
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

    public static Set<SlimefunItemId> upstreamFillablePortIds(SlimefunApi api) {
        Set<SlimefunItemId> ids = new HashSet<>();
        for (SlimefunItemId id : allGastroItems(api)) {
            if (GastroPerfectFoods.isPerfect(id)) {
                ids.add(id);
                continue;
            }
            if (GastroUpstreamCraftCatalog.forPortId(id).isPresent()
                    || GastroUpstreamStationCatalog.forPortId(id).isPresent()) {
                ids.add(id);
            }
        }
        return Set.copyOf(ids);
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