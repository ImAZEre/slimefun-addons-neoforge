package io.github.imazere.fnamplifications.content;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.fnamplifications.items.Machines;
import io.github.imazere.fnamplifications.items.UpstreamFnCatalog;
import io.github.imazere.fnamplifications.items.UpstreamFnDeepen;
import io.github.imazere.fnamplifications.items.UpstreamFnMaterials;
import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.fnamplifications.machines.FnMachineRecipe;
import io.github.imazere.fnamplifications.machines.FnMachineRecipes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Shared strict parity counters for FN recipe matching and survival obtainability. */
public final class FnRecipeAudit {
    public record Result(
            int shadowedRecipes,
            int winningRecipes,
            int upstreamObtainable,
            int upstreamRoster,
            List<SlimefunItemId> shadowedResults,
            List<SlimefunItemId> unobtainableUpstream) {}

    private FnRecipeAudit() {}

    public static Result analyze(SlimefunApi api, int coreRecipeCount) {
        RecipeRegistry recipes = api.recipes();
        IngredientCatalog catalog = api.catalog();
        List<SlimefunRecipe> all = recipes.recipes();

        Set<SlimefunItemId> reachable = new LinkedHashSet<>();
        List<SlimefunItemId> shadowedResults = new ArrayList<>();
        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!recipe.result().namespace().equals(FNAmplifications.MOD_ID)) {
                continue;
            }
            if (isWinningRecipe(recipes, recipe)) {
                reachable.add(recipe.result());
            } else {
                shadowedResults.add(recipe.result());
            }
        }

        List<Edge> edges = new ArrayList<>();
        Map<String, SlimefunItemId> typeStation = Map.ofEntries(
                Map.entry(FnMachineRecipes.FN_SCRAP_RECYCLE.id(), UpstreamFnMaterials.FN_SCRAP_RECYCLER),
                Map.entry(FnMachineRecipes.FN_ASSEMBLY.id(), UpstreamFnMaterials.FN_ASSEMBLY_STATION),
                Map.entry(FnMachineRecipes.FN_GEM_BIND.id(), UpstreamFnDeepen.FN_GEM_ALTAR),
                Map.entry(FnMachineRecipes.FN_GEM_UPGRADE.id(), UpstreamFnDeepen.FN_GEM_UPGRADER),
                Map.entry(FnMachineRecipes.FN_GEM_DOWNGRADE.id(), UpstreamFnDeepen.FN_GEM_DOWNGRADER),
                Map.entry(FnMachineRecipes.FN_MAGIC_ALTAR.id(), UpstreamFnResidual.FN_MAGIC_ALTAR),
                Map.entry(FnMachineRecipes.FN_STICK_ALTAR.id(), UpstreamFnResidual.FN_STICK_ALTAR),
                Map.entry(Machines.SCRAP_RECYCLE_TYPE.id(), Machines.SCRAP_RECYCLER),
                Map.entry(Machines.AMPLIFIER_TYPE.id(), Machines.AMPLIFIER_STATION));

        for (int i = coreRecipeCount; i < all.size(); i++) {
            SlimefunRecipe recipe = all.get(i);
            if (!reachable.contains(recipe.result())) {
                continue;
            }
            if (!isWinningRecipe(recipes, recipe)) {
                continue;
            }
            List<SlimefunItemId> inputs = new ArrayList<>();
            recipe.ingredients().forEach(ing -> ing.slimefunId().ifPresent(inputs::add));
            edges.add(new Edge(inputs, typeStation.get(recipe.type().id()), recipe.result()));
        }

        Map<SlimefunItemId, List<FnMachineRecipe>> menu = new LinkedHashMap<>();
        menu.put(UpstreamFnDeepen.FN_GEM_ALTAR, FnMachineRecipes.gemAltarRecipes(recipes));
        menu.put(UpstreamFnDeepen.FN_GEM_UPGRADER, FnMachineRecipes.gemUpgraderRecipes());
        menu.put(UpstreamFnDeepen.FN_GEM_DOWNGRADER, FnMachineRecipes.gemDowngraderRecipes());
        menu.put(UpstreamFnResidual.FN_MAGIC_ALTAR, FnMachineRecipes.magicAltarRecipes(recipes));
        menu.put(UpstreamFnResidual.FN_STICK_ALTAR, FnMachineRecipes.stickAltarRecipes(recipes));
        menu.put(UpstreamFnDeepen.FN_FAL_RECYCLER_1, FnMachineRecipes.recyclerRecipes(catalog));
        menu.put(UpstreamFnDeepen.FN_FAL_DOWNGRADER, FnMachineRecipes.downgraderRecipes(catalog));
        menu.put(UpstreamFnDeepen.FN_FAL_COMPRESSOR_1, FnMachineRecipes.compressorRecipes(catalog));
        menu.put(UpstreamFnDeepen.FN_FAL_CONDENSER_1, FnMachineRecipes.condenserRecipes(catalog));
        menu.put(UpstreamFnDeepen.FN_FAL_TRANSFORMER_1, FnMachineRecipes.transformerRecipes(catalog));

        menu.forEach((station, list) -> {
            List<List<RecipeIngredient>> seen = new ArrayList<>();
            for (FnMachineRecipe menuRecipe : list) {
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
                    if (input.namespace().equals(FNAmplifications.MOD_ID) && !have.contains(input)) {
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

        List<SlimefunItemId> upstreamRoster = new ArrayList<>();
        for (var item : api.items().all()) {
            if (item.getId().namespace().equals(FNAmplifications.MOD_ID)) {
                upstreamRoster.add(item.getId());
            }
        }
        // Trim port-only ids from upstream roster count
        int upstreamCount = UpstreamFnCatalog.ITEM_COUNT;
        List<SlimefunItemId> unobtainable = new ArrayList<>();
        for (var item : api.items().all()) {
            SlimefunItemId id = item.getId();
            if (!id.namespace().equals(FNAmplifications.MOD_ID)) {
                continue;
            }
            if (isPortOnly(id)) {
                continue;
            }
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

    private static boolean isPortOnly(SlimefunItemId id) {
        String path = id.path();
        return path.equals("scrap")
                || path.equals("metal_scrap")
                || path.equals("amplifier_chip")
                || path.equals("fal_alloy")
                || path.equals("power_crystal")
                || path.equals("scrap_recycler")
                || path.equals("amplifier_station")
                || path.equals("fal_generator");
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