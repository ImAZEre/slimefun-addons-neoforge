package io.github.imazere.gastronomicon.world;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.machines.GastroMachineRecipes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeMatcher;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * Strict survival expansion: passive workstation products and cross-addon ingredients only after
 * the owning workstation or a consuming gastro recipe is reachable (no harness loot pre-seeding).
 */
public final class GastroStrictObtainability {
    private GastroStrictObtainability() {}

    public static Set<SlimefunItemId> passiveProductsForReachableMachines(Set<SlimefunItemId> reachable) {
        Set<SlimefunItemId> extra = new HashSet<>();
        if (hasAny(
                reachable,
                Machines.FISHING_NET,
                Machines.FISHING_NET_I,
                Machines.FISHING_NET_II,
                Machines.FISHING_NET_III)) {
            addSlimefunStacks(extra, GastroMachineRecipes.fishingLoot());
        }
        if (hasAny(reachable, Machines.HUNTING_TRAP)) {
            addSlimefunStacks(extra, GastroMachineRecipes.huntingTrapLoot());
        }
        if (hasAny(reachable, Tools.CRAB_TRAP)) {
            extra.add(io.github.imazere.gastronomicon.items.Crops.CRAB);
        }
        return Set.copyOf(extra);
    }

    /**
     * Cross-addon ids required by {@link SlimefunRecipe}s whose gastro results are already reachable
     * (station JSON bootstrap parity without granting all exoticgarden outputs up front).
     */
    public static Set<SlimefunItemId> crossAddonIngredientsForReachableRecipes(
            SlimefunApi api, Set<SlimefunItemId> reachableGastro) {
        Set<SlimefunItemId> extra = new HashSet<>();
        boolean changed = true;
        while (changed) {
            changed = false;
            for (SlimefunRecipe recipe : api.recipes().recipes()) {
                if (!reachableGastro.contains(recipe.result())) {
                    continue;
                }
                for (RecipeIngredient ingredient : recipe.ingredients()) {
                    var slimefun = ingredient.slimefunId();
                    if (slimefun.isEmpty()) {
                        continue;
                    }
                    SlimefunItemId id = slimefun.get();
                    if (Gastronomicon.MOD_ID.equals(id.namespace())) {
                        continue;
                    }
                    if (extra.add(id)) {
                        changed = true;
                    }
                }
            }
        }
        return Set.copyOf(extra);
    }

    /**
     * Cross-addon ids for gastro crafts whose vanilla + port gastro inputs are already strict-reachable
     * (grants Slimefun / ExoticGarden inputs only for pending machine and station chains).
     */
    public static Set<SlimefunItemId> crossAddonIngredientsForPendingGastroCrafts(
            SlimefunApi api, Set<SlimefunItemId> reachable) {
        Set<SlimefunItemId> extra = new HashSet<>();
        for (SlimefunRecipe recipe : api.recipes().recipes()) {
            if (!Gastronomicon.MOD_ID.equals(recipe.result().namespace()) || reachable.contains(recipe.result())) {
                continue;
            }
            if (!GastroStrictPendingCraftTargets.allowsPendingBootstrap(api, recipe.result())) {
                continue;
            }
            if (!pendingGastroCraftInputsReady(recipe, reachable)) {
                continue;
            }
            for (RecipeIngredient ingredient : recipe.ingredients()) {
                var slimefun = ingredient.slimefunId();
                if (slimefun.isEmpty()) {
                    continue;
                }
                SlimefunItemId id = slimefun.get();
                if (!Gastronomicon.MOD_ID.equals(id.namespace()) && !reachable.contains(id)) {
                    extra.add(id);
                }
            }
        }
        return Set.copyOf(extra);
    }

    public static Set<SlimefunItemId> expandStrictSurvival(
            SlimefunApi api, Set<SlimefunItemId> recipeReachable) {
        Set<SlimefunItemId> expanded = new HashSet<>(recipeReachable);
        expanded.addAll(GastroObtainability.expandPlantHarvest(expanded));
        expanded.addAll(passiveProductsForReachableMachines(expanded));
        expanded.addAll(crossAddonIngredientsForReachableRecipes(api, expanded));
        expanded.addAll(GastroObtainability.expandPlantHarvest(expanded));
        return Set.copyOf(expanded);
    }

    private static boolean pendingGastroCraftInputsReady(SlimefunRecipe recipe, Set<SlimefunItemId> reachable) {
        List<LogicalItemStack> offered = new ArrayList<>();
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            LogicalItemStack stack = stackAssumingCrossAddonAvailable(ingredient, reachable);
            if (stack == null) {
                return false;
            }
            offered.add(stack);
        }
        if (recipe.ingredients().isEmpty()) {
            return false;
        }
        if (recipe.ingredients().size() == 9) {
            return RecipeMatcher.matchesShaped(recipe, offered);
        }
        return RecipeMatcher.matchesShapeless(recipe, offered);
    }

    private static LogicalItemStack stackAssumingCrossAddonAvailable(
            RecipeIngredient ingredient, Set<SlimefunItemId> reachable) {
        if (ingredient.isEmptySlot()) {
            return LogicalItemStack.EMPTY;
        }
        var vanilla = ingredient.vanillaItemId();
        if (vanilla.isPresent()) {
            return LogicalItemStack.ofVanilla(vanilla.get(), ingredient.count());
        }
        var slimefun = ingredient.slimefunId();
        if (slimefun.isEmpty()) {
            return null;
        }
        SlimefunItemId id = slimefun.get();
        if (Gastronomicon.MOD_ID.equals(id.namespace()) && !reachable.contains(id)) {
            return null;
        }
        return LogicalItemStack.ofSlimefun(id, ingredient.count());
    }

    private static void addSlimefunStacks(Set<SlimefunItemId> into, Iterable<LogicalItemStack> stacks) {
        for (LogicalItemStack stack : stacks) {
            stack.slimefunId().ifPresent(into::add);
        }
    }

    private static boolean hasAny(Set<SlimefunItemId> reachable, SlimefunItemId... ids) {
        for (SlimefunItemId id : ids) {
            if (reachable.contains(id)) {
                return true;
            }
        }
        return false;
    }
}