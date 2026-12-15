package io.github.imazere.gastronomicon.world;

import java.util.HashSet;
import java.util.Set;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.gastronomicon.machines.GastroMachineRecipes;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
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

    public static Set<SlimefunItemId> expandStrictSurvival(
            SlimefunApi api, Set<SlimefunItemId> recipeReachable) {
        Set<SlimefunItemId> expanded = new HashSet<>(recipeReachable);
        expanded.addAll(GastroObtainability.expandPlantHarvest(expanded));
        expanded.addAll(passiveProductsForReachableMachines(expanded));
        expanded.addAll(crossAddonIngredientsForReachableRecipes(api, expanded));
        expanded.addAll(GastroObtainability.expandPlantHarvest(expanded));
        return Set.copyOf(expanded);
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