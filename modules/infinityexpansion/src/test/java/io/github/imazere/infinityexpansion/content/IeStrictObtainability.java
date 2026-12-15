package io.github.imazere.infinityexpansion.content;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.UpstreamIe;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Survival expansion without NULL seeding or pre-seeded machine outputs. */
final class IeStrictObtainability {
    private IeStrictObtainability() {}

    static Set<SlimefunItemId> expand(SlimefunApi api, int coreRecipeCount) {
        Set<SlimefunItemId> have = new LinkedHashSet<>();
        boolean changed = true;
        List<SlimefunRecipe> all = api.recipes().recipes();
        while (changed) {
            changed = false;
            have.addAll(passiveMachineProducts(have));
            for (int i = 0; i < all.size(); i++) {
                SlimefunRecipe recipe = all.get(i);
                if (!UpstreamIe.isUpstream(recipe.result()) || have.contains(recipe.result())) {
                    continue;
                }
                if (RecipeType.NULL.equals(recipe.type())) {
                    continue;
                }
                if (!IeRecipeAudit_isWinning(api, recipe)) {
                    continue;
                }
                if (craftInputsReady(recipe, have)) {
                    have.add(recipe.result());
                    changed = true;
                }
            }
        }
        return Set.copyOf(have);
    }

    private static boolean IeRecipeAudit_isWinning(SlimefunApi api, SlimefunRecipe recipe) {
        return IeRecipeAuditWinning.isWinning(api.recipes(), recipe);
    }

    private static boolean craftInputsReady(SlimefunRecipe recipe, Set<SlimefunItemId> have) {
        for (RecipeIngredient ingredient : recipe.ingredients()) {
            var slimefun = ingredient.slimefunId();
            if (slimefun.isPresent()
                    && UpstreamIe.isUpstream(slimefun.get())
                    && !have.contains(slimefun.get())) {
                return false;
            }
        }
        return true;
    }

    private static Set<SlimefunItemId> passiveMachineProducts(Set<SlimefunItemId> reachable) {
        Set<SlimefunItemId> extra = new LinkedHashSet<>();
        if (reachable.contains(Machines.VOID_HARVESTER)
                || reachable.contains(Machines.INFINITE_VOID_HARVESTER)) {
            extra.add(Materials.VOID_BIT);
        }
        if (reachable.contains(Machines.RESOURCE_SYNTHESIZER)) {
            extra.add(Materials.MAGSTEEL);
        }
        if (reachable.contains(Machines.SINGULARITY_CONSTRUCTOR)) {
            extra.add(Materials.IRON_SINGULARITY);
            extra.add(Materials.COPPER_SINGULARITY);
            extra.add(Materials.GOLD_SINGULARITY);
        }
        if (reachable.contains(Machines.GEO_QUARRY)) {
            extra.add(Materials.ENDER_ESSENCE);
        }
        if (hasAny(
                reachable,
                Quarries.BASIC_QUARRY,
                Quarries.ADVANCED_QUARRY,
                Quarries.VOID_QUARRY,
                Quarries.INFINITY_QUARRY)) {
            extra.add(Materials.TITANIUM);
        }
        return extra;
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