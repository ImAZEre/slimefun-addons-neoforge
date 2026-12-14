package io.github.imazere.galactifun.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.Relics;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;

/** Multi-output machine recipes (electrolyzer, technological salvager). */
public final class GalMachineRecipes {
    private GalMachineRecipes() {}

    public static List<GalMachineRecipe> electrolyzerRecipes(IngredientCatalog catalog) {
        List<GalMachineRecipe> list = new ArrayList<>();
        list.add(
                new GalMachineRecipe(
                        List.of(RecipeIngredient.ofSlimefun(Gases.WATER)),
                        List.of(
                                LogicalItemStack.ofSlimefun(Gases.HYDROGEN, 2),
                                LogicalItemStack.ofSlimefun(Gases.OXYGEN, 1))));
        list.add(
                new GalMachineRecipe(
                        List.of(RecipeIngredient.ofVanilla("minecraft:water_bucket", 1)),
                        List.of(
                                LogicalItemStack.ofSlimefun(Gases.WATER, 1),
                                LogicalItemStack.ofVanilla("minecraft:bucket", 1))));
        optionalCatalogId(catalog, "oil_bucket")
                .ifPresent(
                        oil ->
                                list.add(
                                        new GalMachineRecipe(
                                                List.of(RecipeIngredient.ofSlimefun(oil, 1)),
                                                List.of(
                                                        LogicalItemStack.ofSlimefun(Gases.HYDROCARBONS, 1),
                                                        LogicalItemStack.ofVanilla("minecraft:bucket", 1)))));
        list.add(
                new GalMachineRecipe(
                        List.of(RecipeIngredient.ofSlimefun(Gases.HYDROCARBONS)),
                        List.of(LogicalItemStack.ofSlimefun(Gases.METHANE, 6))));
        optionalCatalogId(catalog, "carbon")
                .ifPresent(
                        carbon -> {
                            list.add(
                                    new GalMachineRecipe(
                                            List.of(RecipeIngredient.ofSlimefun(Gases.METHANE)),
                                            List.of(
                                                    LogicalItemStack.ofSlimefun(Gases.HYDROGEN, 4),
                                                    LogicalItemStack.ofSlimefun(carbon, 1))));
                            list.add(
                                    new GalMachineRecipe(
                                            List.of(RecipeIngredient.ofSlimefun(Gases.CARBON_DIOXIDE)),
                                            List.of(
                                                    LogicalItemStack.ofSlimefun(Gases.OXYGEN, 2),
                                                    LogicalItemStack.ofSlimefun(carbon, 1))));
                        });
        list.add(
                new GalMachineRecipe(
                        List.of(RecipeIngredient.ofSlimefun(Gases.AMMONIA)),
                        List.of(
                                LogicalItemStack.ofSlimefun(Gases.HYDROGEN, 3),
                                LogicalItemStack.ofSlimefun(Gases.NITROGEN, 1))));
        optionalCatalogId(catalog, "iron_dust")
                .ifPresent(
                        iron ->
                                list.add(
                                        new GalMachineRecipe(
                                                List.of(RecipeIngredient.ofSlimefun(Materials.MARS_DUST)),
                                                List.of(
                                                        LogicalItemStack.ofSlimefun(iron, 2),
                                                        LogicalItemStack.ofSlimefun(Gases.OXYGEN, 3)))));
        list.add(
                new GalMachineRecipe(
                        List.of(RecipeIngredient.ofSlimefun(Materials.MOON_DUST)),
                        List.of(LogicalItemStack.ofSlimefun(Gases.HELIUM, 3))));
        return List.copyOf(list);
    }

    public static List<GalMachineRecipe> salvagerRecipes(IngredientCatalog catalog) {
        List<GalMachineRecipe> list = new ArrayList<>();
        if (optionalCatalogId(catalog, "silicon").isPresent()
                && optionalCatalogId(catalog, "solar_panel").isPresent()) {
            list.add(
                    new GalMachineRecipe(
                            List.of(RecipeIngredient.ofSlimefun(Relics.BROKEN_SOLAR_PANEL_RELIC)),
                            List.of(
                                    LogicalItemStack.ofSlimefun(catalogId(catalog, "silicon"), 3),
                                    LogicalItemStack.ofSlimefun(catalogId(catalog, "solar_panel"), 2))));
        }
        if (optionalCatalogId(catalog, "basic_circuit_board").isPresent()) {
            list.add(
                    new GalMachineRecipe(
                            List.of(RecipeIngredient.ofSlimefun(Relics.FALLEN_SATELLITE_RELIC)),
                            List.of(
                                    LogicalItemStack.ofSlimefun(Materials.HEAVY_DUTY_SHEET, 3),
                                    LogicalItemStack.ofSlimefun(Materials.SPACE_GRADE_PLATE, 2),
                                    LogicalItemStack.ofSlimefun(catalogId(catalog, "basic_circuit_board"), 1))));
        }
        return List.copyOf(list);
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        return optionalCatalogId(catalog, path)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: slimefun:" + path));
    }

    private static Optional<SlimefunItemId> optionalCatalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        Optional<SlimefunItemId> direct = catalog.get(id).map(entry -> entry.id());
        if (direct.isPresent()) {
            return direct;
        }
        if ("oil_bucket".equals(path)) {
            return catalog.get(SlimefunItemId.parse("slimefun:bucket_of_oil")).map(entry -> entry.id());
        }
        return Optional.empty();
    }
}