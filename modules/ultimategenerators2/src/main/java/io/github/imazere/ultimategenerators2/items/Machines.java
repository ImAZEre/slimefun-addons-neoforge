package io.github.imazere.ultimategenerators2.items;

import java.util.List;

import io.github.imazere.ultimategenerators2.UltimateGenerators2;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** UltimateGenerators2 machines — first playable slice. */
public final class Machines {
    public static final RecipeType UG2_ASSEMBLY_TYPE = new RecipeType(UltimateGenerators2.MOD_ID, "ug2_assembly");

    public static final SlimefunItemId BIO_GENERATOR = id("bio_generator");
    public static final SlimefunItemId ADVANCED_SOLAR_GENERATOR = id("advanced_solar_generator");
    public static final SlimefunItemId ENDER_GENERATOR = id("ender_generator");
    public static final SlimefunItemId MAGMA_GENERATOR = id("magma_generator");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(UG2_ASSEMBLY_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(BIO_GENERATOR, "Bio Generator"));
        bridge.registerBoundMachine(items, item(ADVANCED_SOLAR_GENERATOR, "Advanced Solar Generator"));
        bridge.registerBoundMachine(items, item(ENDER_GENERATOR, "Ender Generator"));
        bridge.registerBoundMachine(items, item(MAGMA_GENERATOR, "Magma Generator"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(BIO_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.GENERATOR_CORE)));
        recipes.register(new SlimefunRecipe(ADVANCED_SOLAR_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.BIOFUEL_CELL)));
        recipes.register(new SlimefunRecipe(ENDER_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.SOLAR_WAFER)));
        recipes.register(new SlimefunRecipe(MAGMA_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ENDER_CRYSTAL_SHARD)));
        recipes.register(new SlimefunRecipe(Materials.REACTOR_CASING, Machines.UG2_ASSEMBLY_TYPE, List.of(Materials.GENERATOR_CORE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(UltimateGenerators2.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
