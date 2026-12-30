package io.github.imazere.supreme.items;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream tier-II / tier-III machine upgrades (SetupMachines). */
public final class SupremeMachineTierRecipes {
    private SupremeMachineTierRecipes() {}

    public static void register(RecipeRegistry recipes) {
        electricCoreStyleIi(recipes, Machines.ELECTRIC_CRAFTER_II, Machines.ELECTRIC_CRAFTER_I);
        electricCoreStyleIii(recipes, Machines.ELECTRIC_CRAFTER_III, Machines.ELECTRIC_CRAFTER_II);

        electricCoreStyleIi(recipes, UpstreamSupremeFabricators.ELECTRIC_MAGICAL_II, UpstreamSupremeFabricators.ELECTRIC_MAGICAL_I);
        electricCoreStyleIii(
                recipes, UpstreamSupremeFabricators.ELECTRIC_MAGICAL_III, UpstreamSupremeFabricators.ELECTRIC_MAGICAL_II);

        electricCoreStyleIi(recipes, Machines.MOB_COLLECTOR_MACHINE_II, Machines.MOB_COLLECTOR_MACHINE_I);
        electricCoreStyleIii(recipes, Machines.MOB_COLLECTOR_MACHINE_III, Machines.MOB_COLLECTOR_MACHINE_II);

        electricCoreStyleIi(recipes, Machines.MOB_TECH_COLLECTOR_MACHINE_II, Machines.MOB_TECH_COLLECTOR_MACHINE);
        electricCoreStyleIii(
                recipes, Machines.MOB_TECH_COLLECTOR_MACHINE_III, Machines.MOB_TECH_COLLECTOR_MACHINE_II);

        virtualGardenStyleIi(recipes, Machines.VIRTUAL_AQUARIUM_II, Machines.VIRTUAL_AQUARIUM_I);
        electricCoreStyleIii(recipes, Machines.VIRTUAL_AQUARIUM_III, Machines.VIRTUAL_AQUARIUM_II);
    }

    private static void electricCoreStyleIi(RecipeRegistry recipes, SlimefunItemId result, SlimefunItemId previous) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CONVEYANCE_MACHINE),
                        RecipeIngredient.ofSlimefun(Materials.CETRUS_LUX),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CONVEYANCE_MACHINE),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTOR_MACHINE),
                        RecipeIngredient.ofSlimefun(previous),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTOR_MACHINE),
                        RecipeIngredient.ofSlimefun(Machines.BLEND_MACHINE),
                        RecipeIngredient.ofSlimefun(Materials.CETRUS_IGNIS),
                        RecipeIngredient.ofSlimefun(Machines.BLEND_MACHINE)));
    }

    private static void electricCoreStyleIii(RecipeRegistry recipes, SlimefunItemId result, SlimefunItemId previous) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.THORNERITE),
                        RecipeIngredient.ofSlimefun(Materials.CETRUS_LUX),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.THORNERITE),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.SUPREME),
                        RecipeIngredient.ofSlimefun(previous),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.SUPREME),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CRYSTALLIZER_MACHINE),
                        RecipeIngredient.ofSlimefun(Materials.CETRUS_LUMIUM),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CRYSTALLIZER_MACHINE)));
    }

    private static void virtualGardenStyleIi(RecipeRegistry recipes, SlimefunItemId result, SlimefunItemId previous) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        result,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CONVEYANCE_MACHINE),
                        RecipeIngredient.ofSlimefun(Materials.CETRUS_LUMIUM),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CONVEYANCE_MACHINE),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTOR_MACHINE),
                        RecipeIngredient.ofSlimefun(previous),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTOR_MACHINE),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.THORNERITE),
                        RecipeIngredient.ofSlimefun(Materials.CETRUS_AQUA),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.THORNERITE)));
    }
}