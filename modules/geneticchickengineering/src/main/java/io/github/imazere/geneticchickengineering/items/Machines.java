package io.github.imazere.geneticchickengineering.items;

import java.util.List;

import io.github.imazere.geneticchickengineering.GeneticChickengineering;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** GeneticChickengineering machines — first playable slice. */
public final class Machines {
    public static final RecipeType GENE_CRAFT_TYPE = new RecipeType(GeneticChickengineering.MOD_ID, "gene_craft");

    public static final SlimefunItemId GENE_SEQUENCER = id("gene_sequencer");
    public static final SlimefunItemId CHICK_INCUBATOR = id("chick_incubator");
    public static final SlimefunItemId MUTATION_CHAMBER = id("mutation_chamber");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(GENE_CRAFT_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(GENE_SEQUENCER, "Gene Sequencer"));
        bridge.registerBoundMachine(items, item(CHICK_INCUBATOR, "Chick Incubator"));
        bridge.registerBoundMachine(items, item(MUTATION_CHAMBER, "Mutation Chamber"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(GENE_SEQUENCER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.CHICKEN_GENE)));
        recipes.register(new SlimefunRecipe(CHICK_INCUBATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.FEATHER_GENE)));
        recipes.register(new SlimefunRecipe(MUTATION_CHAMBER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.GROWTH_SERUM)));
        recipes.register(new SlimefunRecipe(Materials.DNA_STRAND, Machines.GENE_CRAFT_TYPE, List.of(Materials.CHICKEN_GENE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(GeneticChickengineering.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
