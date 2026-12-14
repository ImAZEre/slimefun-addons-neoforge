package io.github.imazere.foxymachines.content;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.items.UpstreamFoxyMachines;
import io.github.imazere.foxymachines.machines.FoxyMachineRecipe;
import io.github.imazere.foxymachines.machines.FoxyMachineRecipes;
import io.github.imazere.foxymachines.world.FoxyWorldSources;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict parity counters for Foxy recipe matching and survival obtainability. */
final class FoxyRecipeAudit {
    record Result(
            int shadowedRosterRecipes,
            int winningRosterRecipes,
            int upstreamObtainable,
            int upstreamRoster,
            int full,
            int partial,
            int missing,
            List<SlimefunItemId> shadowedRosterResults,
            List<SlimefunItemId> unobtainableUpstream,
            List<SlimefunItemId> partialUpstream) {}

    private FoxyRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        IngredientCatalog catalog = api.catalog();
        List<SlimefunRecipe> all = recipes.recipes();
        Set<SlimefunItemId> roster = new HashSet<>(Arrays.asList(UpstreamFoxyMachines.ALL));

        Set<SlimefunItemId> reachable = new LinkedHashSet<>(FoxyWorldSources.documentedWorldDrops());
        List<SlimefunItemId> shadowedRosterResults = new ArrayList<>();
        int winningRoster = 0;

        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(FoxyMachines.MOD_ID)) {
                continue;
            }
            if (!roster.contains(recipe.result())) {
                continue;
            }
            if (isWinningRecipe(recipes, recipe)) {
                reachable.add(recipe.result());
                winningRoster++;
            } else {
                shadowedRosterResults.add(recipe.result());
            }
        }

        List<Edge> edges = buildEdges(api, recipes, catalog, coreRecipeCount, reachable, roster);

        Set<SlimefunItemId> have = new LinkedHashSet<>(reachable);
        boolean changed = true;
        while (changed) {
            changed = false;
            FoxyWorldSources.expandQuestShards(have);
            have.addAll(FoxyWorldSources.bossLootWhenEggsReachable(have));
            for (Edge edge : edges) {
                if (have.contains(edge.output)) {
                    continue;
                }
                boolean ok = edge.station == null || have.contains(edge.station);
                for (SlimefunItemId input : edge.inputs) {
                    if (input.namespace().equals(FoxyMachines.MOD_ID) && !have.contains(input)) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    have.add(edge.output);
                    changed = true;
                }
            }
        }

        List<SlimefunItemId> unobtainable = new ArrayList<>();
        List<SlimefunItemId> partial = new ArrayList<>();
        int full = 0;
        for (SlimefunItemId id : UpstreamFoxyMachines.ALL) {
            boolean survivalOk = have.contains(id);
            Optional<SlimefunRecipe> recipe =
                    all.stream().filter(r -> r.result().equals(id)).findFirst();
            boolean matcherOk =
                    recipe.map(r -> isWinningRecipe(recipes, r)).orElse(survivalOk && recipe.isEmpty());
            if (recipe.isPresent() && recipe.get().type() == RecipeType.NULL) {
                matcherOk = FoxyWorldSources.documentedWorldDrops().contains(id);
                survivalOk = matcherOk;
            }
            if (!survivalOk) {
                unobtainable.add(id);
            } else if (!matcherOk) {
                partial.add(id);
            } else {
                full++;
            }
        }

        int upstreamObtainable = UpstreamFoxyMachines.ITEM_COUNT - unobtainable.size();
        return new Result(
                shadowedRosterResults.size(),
                winningRoster,
                upstreamObtainable,
                UpstreamFoxyMachines.ITEM_COUNT,
                full,
                partial.size(),
                unobtainable.size(),
                shadowedRosterResults,
                unobtainable,
                partial);
    }

    private static List<Edge> buildEdges(
            SlimefunApi api,
            RecipeRegistry recipes,
            IngredientCatalog catalog,
            int coreRecipeCount,
            Set<SlimefunItemId> reachable,
            Set<SlimefunItemId> roster) {
        List<Edge> edges = new ArrayList<>();
        Map<String, SlimefunItemId> typeStation =
                Map.of(
                        Machines.ELECTRIC_FURNACE_TYPE.id(), Machines.ELECTRIC_FURNACE,
                        Machines.IMPROVEMENT_CHAMBER_TYPE.id(), Machines.IMPROVEMENT_CHAMBER,
                        Machines.IMPROVEMENT_FORGE_TYPE.id(), Machines.IMPROVEMENT_FORGE,
                        Machines.ELECTRIC_GOLD_REFINERY_TYPE.id(), Machines.ELECTRIC_GOLD_REFINERY,
                        Machines.POTION_MIXER_TYPE.id(), Machines.POTION_MIXER);

        List<SlimefunRecipe> all = recipes.recipes();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(FoxyMachines.MOD_ID)) {
                continue;
            }
            if (!isWinningRecipe(recipes, recipe)) {
                continue;
            }
            List<SlimefunItemId> inputs = new ArrayList<>();
            recipe.ingredients().forEach(ing -> ing.slimefunId().ifPresent(inputs::add));
            edges.add(new Edge(inputs, typeStation.get(recipe.type().id()), recipe.result()));
        }

        Map<SlimefunItemId, List<FoxyMachineRecipe>> menu = new LinkedHashMap<>();
        menu.put(Machines.ELECTRIC_GOLD_REFINERY, FoxyMachineRecipes.electricGoldRefineryRecipes(catalog));
        menu.put(Machines.POTION_MIXER, FoxyMachineRecipes.potionMixerRecipes());
        menu.put(Machines.IMPROVEMENT_FORGE, FoxyMachineRecipes.improvementForgeRecipes());

        menu.forEach((station, list) -> {
            for (FoxyMachineRecipe menuRecipe : list) {
                if (menuRecipe.outputs().isEmpty()) {
                    continue;
                }
                var stack = menuRecipe.outputs().get(0);
                if (stack.slimefunId().isEmpty()) {
                    continue;
                }
                SlimefunItemId out = stack.slimefunId().get();
                if (!roster.contains(out)) {
                    continue;
                }
                List<SlimefunItemId> inputs = new ArrayList<>();
                menuRecipe.inputs().forEach(ing -> ing.slimefunId().ifPresent(inputs::add));
                edges.add(new Edge(inputs, station, out));
            }
        });

        return edges;
    }

    private static boolean isWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
        if (recipe.ingredients().isEmpty()) {
            return recipe.type() == RecipeType.NULL;
        }
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ing : recipe.ingredients()) {
            offered.add(ing.required());
        }
        List<LogicalItemStack> grid = offered;
        if (recipe.ingredients().size() == 9) {
            grid = new ArrayList<>();
            for (RecipeIngredient ing : recipe.ingredients()) {
                grid.add(ing.isEmptySlot() ? LogicalItemStack.EMPTY : ing.required());
            }
        }
        Optional<SlimefunRecipe> hit = recipe.ingredients().size() == 9
                ? recipes.findCrafting(recipe.type(), grid)
                : recipes.findShapeless(recipe.type(), offered);
        return hit.isPresent() && hit.get() == recipe;
    }

    private record Edge(List<SlimefunItemId> inputs, SlimefunItemId station, SlimefunItemId output) {}
}