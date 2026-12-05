package io.github.imazere.supreme.items;

import java.util.Collections;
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
 * First-slice Supreme materials.
 *
 * <p>Full craft trees need Slimefun core alloys — stubbed for now.
 */
public final class Materials {
    public static final SlimefunItemId TITANIUM_ALLOY = id("titanium_alloy");
    public static final SlimefunItemId SUPREME_NUGGET = id("supreme_nugget");
    public static final SlimefunItemId CORE_OF_NATURE = id("core_of_nature");
    public static final SlimefunItemId CORE_OF_DEATH = id("core_of_death");
    public static final SlimefunItemId CORE_OF_LIFE = id("core_of_life");
    public static final SlimefunItemId ALLOY_PLATE = id("alloy_plate");
    public static final SlimefunItemId SUPREME_DUST = id("supreme_dust");
    public static final SlimefunItemId REFINED_CORE = id("refined_core");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(TITANIUM_ALLOY, "Titanium Alloy"));
        bridge.registerBoundItem(items, item(SUPREME_NUGGET, "Supreme Nugget"));
        bridge.registerBoundItem(items, item(CORE_OF_NATURE, "Core of Nature"));
        bridge.registerBoundItem(items, item(CORE_OF_DEATH, "Core of Death"));
        bridge.registerBoundItem(items, item(CORE_OF_LIFE, "Core of Life"));
        bridge.registerBoundItem(items, item(ALLOY_PLATE, "Alloy Plate"));
        bridge.registerBoundItem(items, item(SUPREME_DUST, "Supreme Dust"));
        bridge.registerBoundItem(items, item(REFINED_CORE, "Refined Core"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(SUPREME_DUST, RecipeType.GRIND_STONE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SUPREME_NUGGET, RecipeType.SMELTERY, List.of(SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(TITANIUM_ALLOY, RecipeType.SMELTERY, List.of(SUPREME_NUGGET)));
        recipes.register(new SlimefunRecipe(ALLOY_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TITANIUM_ALLOY, TITANIUM_ALLOY)));
        recipes.register(new SlimefunRecipe(CORE_OF_NATURE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SUPREME_NUGGET)));
        recipes.register(new SlimefunRecipe(CORE_OF_DEATH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SUPREME_NUGGET)));
        recipes.register(new SlimefunRecipe(CORE_OF_LIFE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(CORE_OF_NATURE, CORE_OF_DEATH)));
        recipes.register(new SlimefunRecipe(REFINED_CORE, Machines.CORE_FORGE_TYPE, List.of(CORE_OF_LIFE)));
        recipes.register(new SlimefunRecipe(TITANIUM_ALLOY, Machines.SUPREME_SMELTERY_TYPE, List.of(SUPREME_DUST)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
