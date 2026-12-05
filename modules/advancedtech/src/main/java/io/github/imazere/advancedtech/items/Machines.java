package io.github.imazere.advancedtech.items;

import java.util.List;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** AdvancedTech machines — first playable slice. */
public final class Machines {
    public static final RecipeType ADVANCED_ASSEMBLY_TYPE = new RecipeType(AdvancedTech.MOD_ID, "advanced_assembly");

    public static final SlimefunItemId ADVANCED_ASSEMBLER = id("advanced_assembler");
    public static final SlimefunItemId MATTER_FABRICATOR = id("matter_fabricator");
    public static final SlimefunItemId QUANTUM_GENERATOR = id("quantum_generator");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(ADVANCED_ASSEMBLY_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(ADVANCED_ASSEMBLER, "Advanced Assembler"));
        bridge.registerBoundMachine(items, item(MATTER_FABRICATOR, "Matter Fabricator"));
        bridge.registerBoundMachine(items, item(QUANTUM_GENERATOR, "Quantum Generator"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ADVANCED_ASSEMBLER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ADVANCED_CIRCUIT)));
        recipes.register(new SlimefunRecipe(MATTER_FABRICATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.NANO_WIRE)));
        recipes.register(new SlimefunRecipe(QUANTUM_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TECH_PLATE)));
        recipes.register(new SlimefunRecipe(Materials.QUANTUM_DUST, Machines.ADVANCED_ASSEMBLY_TYPE, List.of(Materials.ADVANCED_CIRCUIT)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(AdvancedTech.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
