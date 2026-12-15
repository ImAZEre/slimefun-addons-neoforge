package io.github.imazere.supreme.items;

import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream machine crafts missing from the generated recipe batch (tech generator, mob collector). */
public final class SupremeMachineCraftRecipes {
    private SupremeMachineCraftRecipes() {}

    public static void register(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId cap = catalogId(catalog, "carbonado_edged_capacitor");
        recipes.register(SlimefunRecipe.ofIngredients(
                Machines.TECH_GENERATOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.RUSTLESS_MACHINE),
                RecipeIngredient.ofSlimefun(SlimefunItemId.parse("slimefun:programmable_android_3")),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.RUSTLESS_MACHINE),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTIVE_MACHINE),
                RecipeIngredient.ofSlimefun(Materials.SYNTHETIC_RUBY),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTIVE_MACHINE),
                RecipeIngredient.ofSlimefun(motor),
                RecipeIngredient.ofSlimefun(cap),
                RecipeIngredient.ofSlimefun(motor)));
        recipes.register(SlimefunRecipe.ofIngredients(
                Machines.MOB_TECH_COLLECTOR_MACHINE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CONVEYANCE_MACHINE),
                RecipeIngredient.ofSlimefun(Materials.MOB_COLLECTOR_TOOL_I),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.CONVEYANCE_MACHINE),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTOR_MACHINE),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.EMPTY_MOBTECH),
                RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.INDUCTOR_MACHINE),
                RecipeIngredient.ofSlimefun(Machines.BLEND_MACHINE),
                RecipeIngredient.ofSlimefun(Machines.TECH_ROBOTIC),
                RecipeIngredient.ofSlimefun(Machines.BLEND_MACHINE)));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id).orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id)).id();
    }
}