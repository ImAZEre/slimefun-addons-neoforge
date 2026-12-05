package io.github.imazere.supreme.items;

import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice Supreme machines (placeable blocks).
 *
 * <p>Logical tick/energy is wired via {@link io.github.imazere.supreme.machines.MachineBehaviors}.
 */
public final class Machines {
    public static final RecipeType CORE_FORGE_TYPE =
            new RecipeType(Supreme.MOD_ID, "core_forge");
    public static final RecipeType SUPREME_SMELTERY_TYPE =
            new RecipeType(Supreme.MOD_ID, "supreme_smeltery");

    public static final SlimefunItemId CORE_FORGE = id("core_forge");
    public static final SlimefunItemId SUPREME_SMELTERY = id("supreme_smeltery");
    public static final SlimefunItemId GEAR_FABRICATOR = id("gear_fabricator");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(CORE_FORGE_TYPE);
        recipes.registerType(SUPREME_SMELTERY_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, item(CORE_FORGE, "Core Forge"));
        bridge.registerBoundBlock(items, item(SUPREME_SMELTERY, "Supreme Smeltery"));
        bridge.registerBoundBlock(items, item(GEAR_FABRICATOR, "Gear Fabricator"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(CORE_FORGE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ALLOY_PLATE, Materials.CORE_OF_LIFE)));
        recipes.register(new SlimefunRecipe(SUPREME_SMELTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TITANIUM_ALLOY, Materials.SUPREME_NUGGET)));
        recipes.register(new SlimefunRecipe(GEAR_FABRICATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ALLOY_PLATE, Materials.REFINED_CORE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
