package io.github.imazere.supreme.machines;

import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.ResourceCores;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Mirrors upstream {@code ElectricCoreFabricator.getAllRecipe()} resource cores (shapeless triple-stack). */
public final class SupremeElectricCoreFabricatorRecipes {
    public static final RecipeType TYPE = new RecipeType(Supreme.MOD_ID, "electric_core_fabricator");

    private SupremeElectricCoreFabricatorRecipes() {}

    public static void register(RecipeRegistry recipes) {
        recipes.registerType(TYPE);
        coreBlock(recipes, ResourceCores.CORE_STONE, "minecraft:cobblestone");
        coreBlock(recipes, ResourceCores.CORE_GRANITE, "minecraft:granite");
        coreBlock(recipes, ResourceCores.CORE_DIORITE, "minecraft:diorite");
        coreBlock(recipes, ResourceCores.CORE_ANDESITE, "minecraft:andesite");
        coreBlock(recipes, ResourceCores.CORE_GRAVEL, "minecraft:gravel");
        coreBlock(recipes, ResourceCores.CORE_SAND, "minecraft:sand");
        coreBlock(recipes, ResourceCores.CORE_ENDSTONE, "minecraft:end_stone");
        coreBlock(recipes, ResourceCores.CORE_CLAY, "minecraft:clay");
        coreBlock(recipes, ResourceCores.CORE_SNOW, "minecraft:snow_block");
        coreBlock(recipes, ResourceCores.CORE_COAL, "minecraft:coal");
        coreBlock(recipes, ResourceCores.CORE_IRON, "minecraft:iron_ingot");
        coreBlock(recipes, ResourceCores.CORE_GOLD, "minecraft:gold_ingot");
        coreBlock(recipes, ResourceCores.CORE_REDSTONE, "minecraft:redstone");
        coreBlock(recipes, ResourceCores.CORE_LAPIS, "minecraft:lapis_lazuli");
        coreBlock(recipes, ResourceCores.CORE_DIAMOND, "minecraft:diamond");
        coreBlock(recipes, ResourceCores.CORE_EMERALD, "minecraft:emerald");
        coreBlock(recipes, ResourceCores.CORE_QUARTZ, "minecraft:quartz");
        coreBlock(recipes, ResourceCores.CORE_NETHERITE, "minecraft:netherite_ingot");
        tripleSf(recipes, ResourceCores.CORE_RED, Materials.THORNIUM_DUST);
        tripleSf(recipes, ResourceCores.CORE_OAK_LOG, Materials.THORNIUM_INGOT);
    }

    public static int recipeCount() {
        return 22;
    }

    private static void coreBlock(RecipeRegistry recipes, SlimefunItemId result, String vanilla) {
        RecipeIngredient ing = RecipeIngredient.ofVanilla(vanilla, 64);
        recipes.register(
                SlimefunRecipe.ofIngredients(result, TYPE, ing, ing, ing, ing, ing, ing, ing, ing, ing));
    }

    private static void tripleSf(RecipeRegistry recipes, SlimefunItemId result, SlimefunItemId mat) {
        RecipeIngredient ing = RecipeIngredient.ofSlimefun(mat, 32);
        recipes.register(
                SlimefunRecipe.ofIngredients(result, TYPE, ing, ing, ing, ing, ing, ing, ing, ing, ing));
    }
}