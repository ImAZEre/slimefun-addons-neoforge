package io.github.imazere.supreme.items;

import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream {@code SupremeCapacitor.MACHINE_*} 9-slot crafts so honest BFS reaches capacitors. */
public final class SupremeCapacitorRecipes {
    private SupremeCapacitorRecipes() {}

    public static void register(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId energized = catalogId(catalog, "energized_capacitor");
        recipes.register(SlimefunRecipe.ofIngredients(
                Machines.AURUM_CAPACITOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(Materials.AURUM_PLATE),
                RecipeIngredient.ofSlimefun(energized),
                RecipeIngredient.ofSlimefun(Materials.AURUM_PLATE),
                RecipeIngredient.ofSlimefun(Materials.AURUM_PLATE),
                RecipeIngredient.ofSlimefun(ResourceCores.CORE_IRON),
                RecipeIngredient.ofSlimefun(Materials.AURUM_PLATE),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTOR_MACHINE),
                RecipeIngredient.ofSlimefun(energized),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTOR_MACHINE)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Machines.TITANIUM_CAPACITOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(Materials.TITANIUM_PLATE),
                RecipeIngredient.ofSlimefun(Machines.AURUM_CAPACITOR),
                RecipeIngredient.ofSlimefun(Materials.TITANIUM_PLATE),
                RecipeIngredient.ofSlimefun(Materials.TITANIUM_PLATE),
                RecipeIngredient.ofSlimefun(ResourceCores.CORE_REDSTONE),
                RecipeIngredient.ofSlimefun(Materials.TITANIUM_PLATE),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.STAINLESS_MACHINE),
                RecipeIngredient.ofSlimefun(Machines.AURUM_CAPACITOR),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.STAINLESS_MACHINE)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Machines.ADAMANTIUM_CAPACITOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(Materials.ADAMANTIUM_PLATE),
                RecipeIngredient.ofSlimefun(Machines.TITANIUM_CAPACITOR),
                RecipeIngredient.ofSlimefun(Materials.ADAMANTIUM_PLATE),
                RecipeIngredient.ofSlimefun(Materials.ADAMANTIUM_PLATE),
                RecipeIngredient.ofSlimefun(ResourceCores.CORE_EMERALD),
                RecipeIngredient.ofSlimefun(Materials.ADAMANTIUM_PLATE),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CONVEYANCE_MACHINE),
                RecipeIngredient.ofSlimefun(Machines.TITANIUM_CAPACITOR),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CONVEYANCE_MACHINE)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Machines.THORNIUM_CAPACITOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(Materials.THORNIUM_ENERGIZED),
                RecipeIngredient.ofSlimefun(Machines.ADAMANTIUM_CAPACITOR),
                RecipeIngredient.ofSlimefun(Materials.THORNIUM_ENERGIZED),
                RecipeIngredient.ofSlimefun(Materials.THORNIUM_ENERGIZED),
                RecipeIngredient.ofSlimefun(Materials.CETRUS_LUMIUM),
                RecipeIngredient.ofSlimefun(Materials.THORNIUM_ENERGIZED),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CRYSTALLIZER_MACHINE),
                RecipeIngredient.ofSlimefun(Machines.ADAMANTIUM_CAPACITOR),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CRYSTALLIZER_MACHINE)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Machines.SUPREME_CAPACITOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.SUPREME),
                RecipeIngredient.ofSlimefun(Machines.THORNIUM_CAPACITOR),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.SUPREME),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.SUPREME),
                RecipeIngredient.ofSlimefun(Materials.CETRUS_LUMIUM),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.SUPREME),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.THORNERITE),
                RecipeIngredient.ofSlimefun(Machines.THORNIUM_CAPACITOR),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.THORNERITE)));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id).orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id)).id();
    }
}