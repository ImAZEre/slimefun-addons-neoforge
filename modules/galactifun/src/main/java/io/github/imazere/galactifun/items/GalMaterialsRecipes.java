package io.github.imazere.galactifun.items;

import java.util.List;

import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream {@code BaseMats} root recipes (R1–R3) and compressor-class outputs. */
public final class GalMaterialsRecipes {
    private static final RecipeType COMPRESSOR = new RecipeType("slimefun", "compressor");
    private static final RecipeType HEATED_PRESSURE =
            new RecipeType("slimefun", "heated_pressure_chamber");

    private GalMaterialsRecipes() {}

    public static void register(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId aluminumIngot = require(catalog, "aluminum_ingot");
        SlimefunItemId magnesium = require(catalog, "magnesium_dust");
        SlimefunItemId zinc = require(catalog, "zinc_dust");
        SlimefunItemId tin = require(catalog, "tin_dust");
        SlimefunItemId aluminumDust = require(catalog, "aluminum_dust");
        SlimefunItemId silicon = require(catalog, "silicon");
        SlimefunItemId gold24kBlock = require(catalog, "gold_24k_block");
        SlimefunItemId compressedCarbon = require(catalog, "compressed_carbon");

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.ALUMINUM_COMPOSITE,
                RecipeType.SMELTERY,
                sf(aluminumIngot),
                sf(magnesium),
                sf(zinc),
                sf(tin),
                sf(aluminumDust)));

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.GOLD_FOIL,
                COMPRESSOR,
                sf(gold24kBlock),
                sf(gold24kBlock),
                sf(gold24kBlock),
                sf(gold24kBlock)));

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.REDSTONE_CIRCUIT,
                Machines.CIRCUIT_PRESS_TYPE,
                RecipeIngredient.ofVanilla("minecraft:redstone_block"),
                sf(silicon)));

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.DIAMOND_CIRCUIT,
                Machines.CIRCUIT_PRESS_TYPE,
                RecipeIngredient.ofVanilla("minecraft:diamond_block"),
                sf(silicon)));

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.LAPIS_CIRCUIT,
                Machines.CIRCUIT_PRESS_TYPE,
                RecipeIngredient.ofVanilla("minecraft:lapis_block"),
                sf(silicon)));

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.GLOWSTONE_CIRCUIT,
                Machines.CIRCUIT_PRESS_TYPE,
                RecipeIngredient.ofVanilla("minecraft:glowstone"),
                sf(silicon)));

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.ALUMINUM_COMPOSITE_SHEET,
                COMPRESSOR,
                sf(Materials.ALUMINUM_COMPOSITE),
                sf(Materials.ALUMINUM_COMPOSITE),
                sf(Materials.ALUMINUM_COMPOSITE),
                sf(Materials.ALUMINUM_COMPOSITE),
                sf(Materials.ALUMINUM_COMPOSITE),
                sf(Materials.ALUMINUM_COMPOSITE),
                sf(Materials.ALUMINUM_COMPOSITE),
                sf(Materials.ALUMINUM_COMPOSITE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.HEAVY_DUTY_SHEET,
                COMPRESSOR,
                nine(Materials.ALUMINUM_COMPOSITE_SHEET)));

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.SPACE_GRADE_PLATE,
                HEATED_PRESSURE,
                sf(Materials.HEAVY_DUTY_SHEET),
                sf(Materials.TUNGSTEN_CARBIDE)));

        recipes.register(SlimefunRecipe.ofIngredients(
                Materials.ULTRA_DUTY_SHEET,
                COMPRESSOR,
                sf(Materials.SPACE_GRADE_PLATE),
                sf(Materials.SPACE_GRADE_PLATE),
                sf(Materials.SPACE_GRADE_PLATE),
                sf(Materials.SPACE_GRADE_PLATE)));

        recipes.register(new SlimefunRecipe(
                Materials.TUNGSTEN_CARBIDE,
                RecipeType.SMELTERY,
                List.of(Materials.TUNGSTEN_INGOT, compressedCarbon)));
    }

    private static RecipeIngredient sf(SlimefunItemId id) {
        return RecipeIngredient.ofSlimefun(id);
    }

    private static RecipeIngredient[] nine(SlimefunItemId id) {
        return new RecipeIngredient[] {
            sf(id), sf(id), sf(id), sf(id), sf(id), sf(id), sf(id), sf(id), sf(id)
        };
    }

    private static SlimefunItemId require(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }
}