package io.github.imazere.gastronomicon.parity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.GastroPerfectFoods;
import io.github.imazere.gastronomicon.items.GastroUpstreamStationMetadata;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Compares port recipes against upstream ItemSetup craft grids (station + ingredient multiset). */
public final class GastroItemSetupFidelity {
    private GastroItemSetupFidelity() {}

    public record AuditResult(int matches, List<SlimefunItemId> mismatches) {}

    public record DoughAuditResult(int matches, List<String> mismatches) {}

    public static DoughAuditResult auditDoughCraftRoster(
            io.github.imazere.slimefun.api.recipe.RecipeRegistry registry) {
        List<String> mismatches = new ArrayList<>();
        int matches = 0;
        List<SlimefunRecipe> doughRecipes = registry.byResult(Materials.DOUGH);
        for (GastroUpstreamDoughCatalog.DoughExpectation expectation : GastroUpstreamDoughCatalog.all()) {
            if (matchesDoughExpectation(doughRecipes, expectation)) {
                matches++;
            } else {
                mismatches.add(expectation.id());
            }
        }
        return new DoughAuditResult(matches, List.copyOf(mismatches));
    }

    private static boolean matchesDoughExpectation(
            List<SlimefunRecipe> doughRecipes, GastroUpstreamDoughCatalog.DoughExpectation expectation) {
        for (SlimefunRecipe recipe : doughRecipes) {
            if (!recipe.type().id().equals(expectation.type())) {
                continue;
            }
            if (!multiset(expectation.ingredients()).equals(multiset(portIngredientKeys(recipe)))) {
                continue;
            }
            return expectation.temperature().equals(GastroUpstreamStationMetadata.temperatureName(recipe.result()));
        }
        return false;
    }

    public static AuditResult auditStationRoster(Iterable<SlimefunItemId> registered, RecipeLookup recipes) {
        List<SlimefunItemId> mismatches = new ArrayList<>();
        int matches = 0;
        for (SlimefunItemId id : registered) {
            Optional<GastroUpstreamStationCatalog.StationExpectation> expectation =
                    GastroUpstreamStationCatalog.forPortId(id);
            if (expectation.isEmpty()) {
                continue;
            }
            if (GastroPerfectFoods.isPerfect(id)) {
                continue;
            }
            Optional<SlimefunRecipe> recipe = recipes.byResult(id);
            if (recipe.isPresent() && matchesStation(recipe.get(), expectation.get())) {
                matches++;
            } else {
                mismatches.add(id);
            }
        }
        return new AuditResult(matches, List.copyOf(mismatches));
    }

    public static boolean matchesStation(
            SlimefunRecipe recipe, GastroUpstreamStationCatalog.StationExpectation expectation) {
        if (!recipe.type().id().equals(expectation.type())) {
            return false;
        }
        Map<String, Integer> expected = multiset(expectation.ingredients());
        Map<String, Integer> port = multiset(portIngredientKeys(recipe));
        if (!expected.equals(port)) {
            return false;
        }
        SlimefunItemId result = recipe.result();
        if (!multiset(expectation.tools()).equals(multiset(GastroUpstreamStationMetadata.toolKeys(result)))) {
            return false;
        }
        if (!expectation.temperature().equals(GastroUpstreamStationMetadata.temperatureName(result))) {
            return false;
        }
        String catalogContainer = expectation.container();
        Optional<String> portContainer = GastroUpstreamStationMetadata.containerKey(result);
        if (catalogContainer == null || catalogContainer.isBlank()) {
            return portContainer.isEmpty();
        }
        return portContainer.filter(catalogContainer::equals).isPresent();
    }

    public static AuditResult auditCraftRoster(Iterable<SlimefunItemId> registered, RecipeLookup recipes) {
        List<SlimefunItemId> mismatches = new ArrayList<>();
        int matches = 0;
        for (SlimefunItemId id : registered) {
            Optional<GastroUpstreamCraftCatalog.CraftExpectation> expectation =
                    GastroUpstreamCraftCatalog.forPortId(id);
            if (expectation.isEmpty()) {
                continue;
            }
            if (GastroPerfectFoods.isPerfect(id)) {
                continue;
            }
            Optional<SlimefunRecipe> recipe = recipes.byResult(id);
            if (recipe.isPresent() && matchesUpstream(recipe.get(), expectation.get())) {
                matches++;
            } else {
                mismatches.add(id);
            }
        }
        return new AuditResult(matches, List.copyOf(mismatches));
    }

    public static boolean matchesUpstream(
            SlimefunRecipe recipe, GastroUpstreamCraftCatalog.CraftExpectation expectation) {
        if (!recipe.type().id().equals(expectation.type())) {
            return false;
        }
        Map<String, Integer> expected = multiset(expectation.grid());
        Map<String, Integer> port = multiset(portIngredientKeys(recipe));
        return expected.equals(port);
    }

    private static List<String> portIngredientKeys(SlimefunRecipe recipe) {
        List<String> keys = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient.isEmptySlot()) {
                continue;
            }
            keys.add(ingredientKey(ingredient));
        }
        return keys;
    }

    private static Map<String, Integer> multiset(List<String> keys) {
        Map<String, Integer> counts = new TreeMap<>();
        for (String key : keys) {
            if (key == null) {
                continue;
            }
            counts.merge(key, 1, Integer::sum);
        }
        return counts;
    }

    private static String ingredientKey(RecipeIngredient ingredient) {
        var slimefun = ingredient.slimefunId();
        if (slimefun.isPresent()) {
            return slimefun.get().namespace() + ":" + slimefun.get().path();
        }
        return ingredient.vanillaItemId().orElse("unknown");
    }

    @FunctionalInterface
    public interface RecipeLookup {
        Optional<SlimefunRecipe> byResult(SlimefunItemId result);
    }

    public static RecipeLookup fromRegistry(io.github.imazere.slimefun.api.recipe.RecipeRegistry registry) {
        Map<SlimefunItemId, SlimefunRecipe> index = new HashMap<>();
        for (SlimefunRecipe recipe : registry.recipes()) {
            index.putIfAbsent(recipe.result(), recipe);
        }
        return id -> Optional.ofNullable(index.get(id));
    }
}