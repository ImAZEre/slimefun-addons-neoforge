package io.github.imazere.galactifun.items;

import java.util.List;

import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream {@code MachineBlock} chemical reactor outputs (BaseItems ~717–726). */
public final class GalChemicalReactorRecipes {
    private GalChemicalReactorRecipes() {}

    public static void register(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId carbon = catalogId(catalog, "carbon");

        recipes.register(new SlimefunRecipe(
                carbon, Machines.CHEMICAL_REACTOR_TYPE, List.of(Gases.CARBON_DIOXIDE)));
        recipes.register(new SlimefunRecipe(
                Gases.HYDROGEN, Machines.CHEMICAL_REACTOR_TYPE, List.of(Gases.METHANE, carbon)));
        recipes.register(new SlimefunRecipe(
                Gases.METHANE, Machines.CHEMICAL_REACTOR_TYPE, List.of(Gases.HYDROCARBONS)));
        catalogIdOptional(catalog, "oil_bucket")
                .ifPresent(
                        oil ->
                                recipes.register(new SlimefunRecipe(
                                        Gases.HYDROCARBONS, Machines.CHEMICAL_REACTOR_TYPE, List.of(oil))));
        recipes.register(new SlimefunRecipe(
                Gases.AMMONIA,
                Machines.CHEMICAL_REACTOR_TYPE,
                List.of(Gases.NITROGEN, Gases.HYDROGEN, Gases.HYDROGEN, Gases.HYDROGEN)));
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        return catalogIdOptional(catalog, path)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: slimefun:" + path));
    }

    private static java.util.Optional<SlimefunItemId> catalogIdOptional(
            IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id).map(entry -> entry.id());
    }
}