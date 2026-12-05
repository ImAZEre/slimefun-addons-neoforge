package io.github.imazere.dynatech.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.dynatech.DynaTech;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * First-slice DynaTech materials and mechanical components.
 *
 * <p>Ported from upstream {@code me.profelements.dynatech.registries.Items}
 * (ProfElements). Full craft trees need Slimefun core alloys — stubbed for now.
 */
public final class Materials {
    public static final SlimefunItemId WOOD_MACHINE_CORE = id("wood_machine_core");
    public static final SlimefunItemId STONE_MACHINE_CORE = id("stone_machine_core");
    public static final SlimefunItemId IRON_MACHINE_CORE = id("iron_machine_core");
    public static final SlimefunItemId STAINLESS_STEEL_INGOT = id("stainless_steel_ingot");
    public static final SlimefunItemId STAINLESS_STEEL_ROTOR = id("stainless_steel_rotor");
    public static final SlimefunItemId BEE = id("bee");
    public static final SlimefunItemId SCOOP = id("scoop");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(WOOD_MACHINE_CORE, "Wood Machine Core"));
        bridge.registerBoundItem(items, item(STONE_MACHINE_CORE, "Stone Machine Core"));
        bridge.registerBoundItem(items, item(IRON_MACHINE_CORE, "Iron Machine Core"));
        bridge.registerBoundItem(items, item(STAINLESS_STEEL_INGOT, "Stainless Steel Ingot"));
        bridge.registerBoundItem(items, item(STAINLESS_STEEL_ROTOR, "Stainless Steel Rotor"));
        bridge.registerBoundItem(items, item(BEE, "Bee"));
        bridge.registerBoundItem(items, item(SCOOP, "Scoop"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Core progression stubs (upstream needs vanilla wood/stone + SF parts)
        recipes.register(new SlimefunRecipe(
                WOOD_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                STONE_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(WOOD_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                IRON_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STONE_MACHINE_CORE)));

        recipes.register(new SlimefunRecipe(
                STAINLESS_STEEL_INGOT, RecipeType.SMELTERY, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                STAINLESS_STEEL_ROTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(STAINLESS_STEEL_INGOT, STAINLESS_STEEL_INGOT, STAINLESS_STEEL_INGOT)));

        // Scoop crafts empty; Bee obtained via scoop (world harvest TODO)
        recipes.register(new SlimefunRecipe(
                SCOOP, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BEE, RecipeType.NULL, List.of(SCOOP)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(DynaTech.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
