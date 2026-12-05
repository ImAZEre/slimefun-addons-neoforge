package io.github.imazere.geneticchickengineering.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.geneticchickengineering.GeneticChickengineering;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** GeneticChickengineering materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId CHICKEN_GENE = id("chicken_gene");
    public static final SlimefunItemId FEATHER_GENE = id("feather_gene");
    public static final SlimefunItemId GROWTH_SERUM = id("growth_serum");
    public static final SlimefunItemId MUTATION_VIAL = id("mutation_vial");
    public static final SlimefunItemId DNA_STRAND = id("dna_strand");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(CHICKEN_GENE, "Chicken Gene"));
        bridge.registerBoundItem(items, item(FEATHER_GENE, "Feather Gene"));
        bridge.registerBoundItem(items, item(GROWTH_SERUM, "Growth Serum"));
        bridge.registerBoundItem(items, item(MUTATION_VIAL, "Mutation Vial"));
        bridge.registerBoundItem(items, item(DNA_STRAND, "DNA Strand"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(CHICKEN_GENE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FEATHER_GENE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(CHICKEN_GENE)));
        recipes.register(new SlimefunRecipe(GROWTH_SERUM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FEATHER_GENE)));
        recipes.register(new SlimefunRecipe(MUTATION_VIAL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(GROWTH_SERUM)));
        recipes.register(new SlimefunRecipe(DNA_STRAND, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(MUTATION_VIAL)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(GeneticChickengineering.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
