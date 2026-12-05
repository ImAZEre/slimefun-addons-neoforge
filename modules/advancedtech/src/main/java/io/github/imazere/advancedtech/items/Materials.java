package io.github.imazere.advancedtech.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.advancedtech.AdvancedTech;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** AdvancedTech materials — first playable slice. */
public final class Materials {
    public static final SlimefunItemId ADVANCED_CIRCUIT = id("advanced_circuit");
    public static final SlimefunItemId NANO_WIRE = id("nano_wire");
    public static final SlimefunItemId TECH_PLATE = id("tech_plate");
    public static final SlimefunItemId QUANTUM_DUST = id("quantum_dust");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(ADVANCED_CIRCUIT, "Advanced Circuit"));
        bridge.registerBoundItem(items, item(NANO_WIRE, "Nano Wire"));
        bridge.registerBoundItem(items, item(TECH_PLATE, "Tech Plate"));
        bridge.registerBoundItem(items, item(QUANTUM_DUST, "Quantum Dust"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ADVANCED_CIRCUIT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(NANO_WIRE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(ADVANCED_CIRCUIT)));
        recipes.register(new SlimefunRecipe(TECH_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(NANO_WIRE)));
        recipes.register(new SlimefunRecipe(QUANTUM_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TECH_PLATE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(AdvancedTech.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
