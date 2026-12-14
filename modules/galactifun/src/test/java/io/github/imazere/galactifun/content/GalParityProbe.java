package io.github.imazere.galactifun.content;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.Relics;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.galactifun.machines.GalMachineRecipe;
import io.github.imazere.galactifun.machines.GalMachineRecipes;
import io.github.imazere.galactifun.universe.GalPlanetGases;
import io.github.imazere.galactifun.world.GalAlienCatalog;
import io.github.imazere.galactifun.world.GalWorldMaterialMappings;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Automated RecipeMatcher + survival BFS obtainability probe. */
public final class GalParityProbe {
    /** Munpowder / spark-plug / ion-engine tree is the PR3 terrain child. */
    public static final Set<SlimefunItemId> PR3_MUNPOWDER_TREE =
            Set.of(
                    Materials.MUNPOWDER,
                    Materials.SPARK_PLUG,
                    Materials.SPARK_PLUG_2,
                    Materials.ROCKET_ENGINE_2,
                    Materials.ROCKET_ENGINE_3,
                    Materials.ION_ENGINE,
                    RocketsAndSuits.ROCKET_TIER_TWO,
                    RocketsAndSuits.ROCKET_TIER_THREE,
                    RocketsAndSuits.ION_ROCKET);

    public record Result(
            int matcherFailures,
            int shadowed,
            int obtainable,
            int roster,
            int partial,
            int missing,
            List<SlimefunItemId> matcherFailIds,
            List<SlimefunItemId> shadowedIds,
            List<SlimefunItemId> unobtainable,
            List<SlimefunItemId> unobtainableExcludingPr3) {
        public String summary() {
            return "PARTIAL="
                    + partial
                    + " MISSING="
                    + missing
                    + " matcherFail="
                    + matcherFailures
                    + " shadowed="
                    + shadowed
                    + " obtainable="
                    + obtainable
                    + "/"
                    + roster
                    + " pr3Missing="
                    + unobtainableExcludingPr3.size()
                    + " unobtainable="
                    + unobtainable;
        }
    }

    private GalParityProbe() {}

    public static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        List<SlimefunRecipe> all = recipes.recipes();
        List<SlimefunItemId> matcherFailIds = new ArrayList<>();
        List<SlimefunItemId> shadowedIds = new ArrayList<>();
        List<SlimefunRecipe> winning = new ArrayList<>();

        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(Galactifun.MOD_ID)) {
                continue;
            }
            if (skipMatcher(recipe)) {
                continue;
            }
            if (!selfMatches(recipe)) {
                matcherFailIds.add(recipe.result());
                continue;
            }
            Optional<SlimefunRecipe> found = recipes.findCrafting(recipe.type(), offered(recipe));
            if (found.isEmpty() || !found.get().result().equals(recipe.result())) {
                shadowedIds.add(recipe.result());
                continue;
            }
            winning.add(recipe);
        }

        Set<SlimefunItemId> have = new LinkedHashSet<>();
        seedWorldSources(have);
        have.addAll(GalAlienCatalog.survivalDropIds());
        have.add(Relics.BROKEN_SOLAR_PANEL_RELIC);
        have.add(Relics.FALLEN_SATELLITE_RELIC);

        boolean changed = true;
        while (changed) {
            changed = false;
            if (have.contains(Machines.OXYGEN_COLLECTOR) && have.add(Materials.OXYGEN_CANISTER)) {
                changed = true;
            }
            if (have.contains(Machines.ATMOSPHERIC_HARVESTER)) {
                for (SlimefunItemId gas : GalPlanetGases.harvestableIds()) {
                    if (have.add(gas)) {
                        changed = true;
                    }
                }
            }
            for (SlimefunRecipe recipe : winning) {
                if (have.contains(recipe.result())) {
                    continue;
                }
                if (!stationReady(recipe.type(), have)) {
                    continue;
                }
                if (!inputsReady(recipe, have)) {
                    continue;
                }
                have.add(recipe.result());
                changed = true;
            }
            for (GalMachineRecipe machine : GalMachineRecipes.electrolyzerRecipes(api.catalog())) {
                if (!have.contains(Machines.ELECTROLYZER)) {
                    continue;
                }
                if (!machineInputsReady(machine, have)) {
                    continue;
                }
                for (LogicalItemStack out : machine.outputs()) {
                    Optional<SlimefunItemId> id = out.slimefunId();
                    if (id.isPresent()
                            && id.get().namespace().equals(Galactifun.MOD_ID)
                            && have.add(id.get())) {
                        changed = true;
                    }
                }
            }
        }

        List<SlimefunItemId> roster = new ArrayList<>();
        for (var item : api.items().all()) {
            if (item.getId().namespace().equals(Galactifun.MOD_ID)) {
                roster.add(item.getId());
            }
        }
        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (SlimefunItemId id : roster) {
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }
        List<SlimefunItemId> unobtainableExcludingPr3 = new ArrayList<>();
        for (SlimefunItemId id : unobtainable) {
            if (!PR3_MUNPOWDER_TREE.contains(id)) {
                unobtainableExcludingPr3.add(id);
            }
        }
        int partial = matcherFailIds.size() + shadowedIds.size();
        int missing = unobtainableExcludingPr3.size();
        return new Result(
                matcherFailIds.size(),
                shadowedIds.size(),
                have.size(),
                roster.size(),
                partial,
                missing,
                matcherFailIds,
                shadowedIds,
                unobtainable,
                unobtainableExcludingPr3);
    }

    private static boolean skipMatcher(SlimefunRecipe recipe) {
        if (!recipe.ingredients().isEmpty()) {
            return recipe.type().equals(Machines.ALIEN_DROP_TYPE);
        }
        return recipe.type().equals(Machines.WORLD_GEN_TYPE)
                || recipe.type().equals(Machines.ALIEN_DROP_TYPE)
                || recipe.type().equals(Machines.OXYGEN_COLLECTOR_TYPE)
                || recipe.type().equals(Machines.ATMOSPHERIC_HARVESTER_TYPE);
    }

    private static boolean selfMatches(SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = offered(recipe);
        if (offered.size() == 9 && RecipeMatcher.matchesShaped(recipe, offered)) {
            return true;
        }
        return RecipeMatcher.matchesShapeless(recipe, offered);
    }

    private static List<LogicalItemStack> offered(SlimefunRecipe recipe) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient.isEmptySlot()) {
                offered.add(LogicalItemStack.EMPTY);
            } else {
                offered.add(ingredient.required());
            }
        }
        return offered;
    }

    private static void seedWorldSources(Set<SlimefunItemId> have) {
        GalWorldMaterialMappings.bootstrap();
        for (GalWorldMaterialMappings.Mapping mapping : GalWorldMaterialMappings.all()) {
            have.add(mapping.drop());
        }
    }

    private static boolean stationReady(RecipeType type, Set<SlimefunItemId> have) {
        if ("slimefun".equals(type.namespace())) {
            return true;
        }
        if (!Galactifun.MOD_ID.equals(type.namespace())) {
            return true;
        }
        SlimefunItemId station = new SlimefunItemId(type.namespace(), type.path());
        return have.contains(station);
    }

    private static boolean inputsReady(SlimefunRecipe recipe, Set<SlimefunItemId> have) {
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            if (ingredient.isEmptySlot()) {
                continue;
            }
            Optional<SlimefunItemId> id = ingredient.slimefunId();
            if (id.isEmpty()) {
                continue;
            }
            if ("minecraft".equals(id.get().namespace()) || "slimefun".equals(id.get().namespace())) {
                continue;
            }
            if (id.get().namespace().equals(Galactifun.MOD_ID) && !have.contains(id.get())) {
                return false;
            }
        }
        return true;
    }

    private static boolean machineInputsReady(GalMachineRecipe recipe, Set<SlimefunItemId> have) {
        for (RecipeIngredient ingredient : recipe.inputs()) {
            Optional<SlimefunItemId> id = ingredient.slimefunId();
            if (id.isEmpty()) {
                continue;
            }
            if ("minecraft".equals(id.get().namespace()) || "slimefun".equals(id.get().namespace())) {
                continue;
            }
            if (id.get().namespace().equals(Galactifun.MOD_ID) && !have.contains(id.get())) {
                return false;
            }
        }
        return true;
    }
}
