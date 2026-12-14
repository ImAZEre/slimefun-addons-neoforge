package io.github.imazere.electricspawners.items;

import java.util.List;

import io.github.imazere.electricspawners.ElectricSpawners;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** ElectricSpawners PORT_ONLY demo machines (not upstream roster). */
public final class Machines {
    public static final RecipeType ESSENCE_EXTRACT_TYPE = new RecipeType(ElectricSpawners.MOD_ID, "essence_extract");

    /** Inventory family soft-id {@code ELECTRIC_SPAWNER}. */
    public static final SlimefunItemId ELECTRIC_SPAWNER = id("electric_spawner");
    public static final SlimefunItemId ESSENCE_EXTRACTOR = id("essence_extractor");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(ESSENCE_EXTRACT_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(ELECTRIC_SPAWNER, "Electric Spawner"));
        bridge.registerBoundMachine(items, item(ESSENCE_EXTRACTOR, "Essence Extractor"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ELECTRIC_SPAWNER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.SPAWNER_CORE)));
        recipes.register(new SlimefunRecipe(ESSENCE_EXTRACTOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.MOB_ESSENCE_SKELETON)));
        recipes.register(new SlimefunRecipe(Materials.MOB_ESSENCE_COW, Machines.ESSENCE_EXTRACT_TYPE, List.of(Materials.SPAWNER_CORE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ElectricSpawners.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}