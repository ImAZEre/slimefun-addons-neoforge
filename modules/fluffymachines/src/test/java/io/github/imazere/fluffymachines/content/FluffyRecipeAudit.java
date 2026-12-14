package io.github.imazere.fluffymachines.content;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.UpstreamFluffyMachines;
import io.github.imazere.fluffymachines.machines.FluffyMachineRecipe;
import io.github.imazere.fluffymachines.machines.FluffyMachineRecipes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Strict recipe matcher + survival obtainability for the upstream 45-id roster. */
final class FluffyRecipeAudit {
    record Result(
            int shadowedRecipes,
            int winningRecipes,
            int upstreamObtainable,
            int upstreamRoster,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableUpstream) {}

    private FluffyRecipeAudit() {}

    static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        IngredientCatalog catalog = api.catalog();
        List<SlimefunRecipe> all = recipes.recipes();

        Set<SlimefunItemId> reachable = new LinkedHashSet<>();
        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(FluffyMachines.MOD_ID)) {
                continue;
            }
            if (isWinningRecipe(recipes, recipe)) {
                reachable.add(recipe.result());
            } else {
                shadowedResults.add(recipe.result());
            }
        }

        List<Edge> edges = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!reachable.contains(recipe.result()) || !isWinningRecipe(recipes, recipe)) {
                continue;
            }
            List<SlimefunItemId> inputs = new ArrayList<>();
            recipe.ingredients().forEach(ing -> ing.slimefunId().ifPresent(inputs::add));
            SlimefunItemId station = stationForType(recipe.type());
            edges.add(new Edge(inputs, station, recipe.result()));
        }

        Map<SlimefunItemId, List<FluffyMachineRecipe>> menu = new LinkedHashMap<>();
        menu.put(Machines.DUST_FABRICATOR, FluffyMachineRecipes.dustFabricatorRecipes(catalog));
        menu.put(Machines.DUST_RECYCLER, FluffyMachineRecipes.dustRecyclerRecipes(catalog));
        menu.put(Machines.SMART_FACTORY, FluffyMachineRecipes.smartFactoryRecipes(catalog));
        menu.put(Machines.ADVANCED_AUTO_DISENCHANTER, FluffyMachineRecipes.disenchanterRecipes(catalog));
        menu.put(Machines.BACKPACK_LOADER, FluffyMachineRecipes.backpackLoaderRecipes());
        menu.put(Machines.BACKPACK_UNLOADER, FluffyMachineRecipes.backpackUnloaderRecipes());
        menu.put(Machines.SUPERHEATED_FURNACE, FluffyMachineRecipes.superheatedFurnaceRecipes(catalog));

        menu.forEach((station, list) -> {
            List<List<RecipeIngredient>> seen = new ArrayList<>();
            for (FluffyMachineRecipe menuRecipe : list) {
                boolean dup = seen.stream().anyMatch(s -> s.toString().equals(menuRecipe.inputs().toString()));
                seen.add(menuRecipe.inputs());
                if (dup || menuRecipe.output().slimefunId().isEmpty()) {
                    continue;
                }
                List<SlimefunItemId> inputs = new ArrayList<>();
                menuRecipe.inputs().forEach(ing -> ing.slimefunId().ifPresent(inputs::add));
                edges.add(new Edge(inputs, station, menuRecipe.output().slimefunId().get()));
            }
        });

        Set<SlimefunItemId> have = new LinkedHashSet<>();
        boolean changed = true;
        while (changed) {
            changed = false;
            for (Edge edge : edges) {
                if (have.contains(edge.output)) {
                    continue;
                }
                boolean ok = edge.station == null || have.contains(edge.station);
                for (SlimefunItemId input : edge.inputs) {
                    if (input.namespace().equals(FluffyMachines.MOD_ID) && !have.contains(input)) {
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

        int upstreamCount = UpstreamFluffyMachines.ITEM_COUNT;
        Set<SlimefunItemId> roster = Set.of(UpstreamFluffyMachines.ALL);
        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (SlimefunItemId id : roster) {
            if (!have.contains(id)) {
                unobtainable.add(id);
            }
        }

        int upstreamObtainable = upstreamCount - unobtainable.size();
        return new Result(
                shadowedResults.size(),
                reachable.size(),
                upstreamObtainable,
                upstreamCount,
                shadowedResults,
                unobtainable);
    }

    private static SlimefunItemId stationForType(RecipeType type) {
        if (type.equals(RecipeType.ANCIENT_ALTAR)
                || type.equals(RecipeType.MAGIC_WORKBENCH)
                || type.equals(RecipeType.ARMOR_FORGE)) {
            return null;
        }
        if (type.equals(FluffyMachineRecipes.TABLE_SAW)) {
            return Machines.TABLE_SAW;
        }
        return null;
    }

    private static boolean isWinningRecipe(RecipeRegistry recipes, SlimefunRecipe recipe) {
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