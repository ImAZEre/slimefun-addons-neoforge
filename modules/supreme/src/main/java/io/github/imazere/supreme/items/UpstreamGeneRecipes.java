package io.github.imazere.supreme.items;

import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream {@code SetupTechComponents} gene crafts (unique 9-slot ECT winners). */
public final class UpstreamGeneRecipes {
    private UpstreamGeneRecipes() {}

    public static void register(RecipeRegistry recipes) {
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        UpstreamSupremeResidual.GENE_BERSERK,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        vanilla("minecraft:blaze_rod"),
                        vanilla("minecraft:wither_rose"),
                        vanilla("minecraft:blaze_powder"),
                        vanilla("minecraft:fermented_spider_eye"),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.EMPTY_MOBTECH),
                        vanilla("minecraft:nether_wart"),
                        vanilla("minecraft:ghast_tear"),
                        vanilla("minecraft:magma_cream"),
                        vanilla("minecraft:blaze_powder")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        UpstreamSupremeResidual.GENE_INTELLIGENCE,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        vanilla("minecraft:book"),
                        vanilla("minecraft:experience_bottle"),
                        vanilla("minecraft:lapis_lazuli"),
                        vanilla("minecraft:enchanted_book"),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.EMPTY_MOBTECH),
                        vanilla("minecraft:spyglass"),
                        vanilla("minecraft:glow_ink_sac"),
                        vanilla("minecraft:writable_book"),
                        vanilla("minecraft:ender_eye")));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        UpstreamSupremeResidual.GENE_LUCK,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        vanilla("minecraft:rabbit_foot"),
                        vanilla("minecraft:emerald"),
                        vanilla("minecraft:gold_ingot"),
                        vanilla("minecraft:golden_carrot"),
                        RecipeIngredient.ofSlimefun(UpstreamSupremeResidual.EMPTY_MOBTECH),
                        vanilla("minecraft:sunflower"),
                        vanilla("minecraft:glistering_melon_slice"),
                        vanilla("minecraft:honey_bottle"),
                        vanilla("minecraft:golden_apple")));
    }

    private static RecipeIngredient vanilla(String id) {
        return RecipeIngredient.ofVanilla(id);
    }

    private static RecipeIngredient sf(String id) {
        return RecipeIngredient.ofSlimefun(SlimefunItemId.parse(id));
    }
}