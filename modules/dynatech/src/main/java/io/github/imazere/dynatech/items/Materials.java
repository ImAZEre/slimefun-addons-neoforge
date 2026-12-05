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
 * DynaTech materials and mechanical / energy components (first slice + deepen).
 *
 * <p>Ported from upstream {@code me.profelements.dynatech.registries.Items}
 * (ProfElements). Full craft trees need Slimefun core alloys — stubbed for now.
 */
public final class Materials {
    public static final SlimefunItemId WOOD_MACHINE_CORE = id("wood_machine_core");
    public static final SlimefunItemId STONE_MACHINE_CORE = id("stone_machine_core");
    public static final SlimefunItemId IRON_MACHINE_CORE = id("iron_machine_core");
    public static final SlimefunItemId DIAMOND_MACHINE_CORE = id("diamond_machine_core");
    public static final SlimefunItemId ENCHANTED_MACHINE_CORE = id("enchanted_machine_core");
    public static final SlimefunItemId ANCIENT_MACHINE_CORE = id("ancient_machine_core");
    public static final SlimefunItemId STAINLESS_STEEL_INGOT = id("stainless_steel_ingot");
    public static final SlimefunItemId STAINLESS_STEEL_ROTOR = id("stainless_steel_rotor");
    public static final SlimefunItemId ENERGY_REGULATORY_CIRCUIT = id("energy_regulatory_circuit");
    public static final SlimefunItemId BEE = id("bee");
    public static final SlimefunItemId SCOOP = id("scoop");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(WOOD_MACHINE_CORE, "Wood Machine Core"));
        bridge.registerBoundItem(items, item(STONE_MACHINE_CORE, "Stone Machine Core"));
        bridge.registerBoundItem(items, item(IRON_MACHINE_CORE, "Iron Machine Core"));
        bridge.registerBoundItem(items, item(DIAMOND_MACHINE_CORE, "Diamond Machine Core"));
        bridge.registerBoundItem(items, item(ENCHANTED_MACHINE_CORE, "Enchanted Machine Core"));
        bridge.registerBoundItem(items, item(ANCIENT_MACHINE_CORE, "Ancient Machine Core"));
        bridge.registerBoundItem(items, item(STAINLESS_STEEL_INGOT, "Stainless Steel Ingot"));
        bridge.registerBoundItem(items, item(STAINLESS_STEEL_ROTOR, "Stainless Steel Rotor"));
        bridge.registerBoundItem(items, item(ENERGY_REGULATORY_CIRCUIT, "Energy Regulatory Circuit"));
        bridge.registerBoundItem(items, item(BEE, "Bee"));
        bridge.registerBoundItem(items, item(SCOOP, "Scoop"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Core progression stubs (wood → stone → iron → diamond → enchanted → ancient)
        recipes.register(new SlimefunRecipe(
                WOOD_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                STONE_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(WOOD_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                IRON_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STONE_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                DIAMOND_MACHINE_CORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(IRON_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ENCHANTED_MACHINE_CORE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(DIAMOND_MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ANCIENT_MACHINE_CORE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(ENCHANTED_MACHINE_CORE)));

        recipes.register(new SlimefunRecipe(
                STAINLESS_STEEL_INGOT, RecipeType.SMELTERY, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(
                STAINLESS_STEEL_ROTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(STAINLESS_STEEL_INGOT, STAINLESS_STEEL_INGOT, STAINLESS_STEEL_INGOT)));

        recipes.register(new SlimefunRecipe(
                ENERGY_REGULATORY_CIRCUIT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(IRON_MACHINE_CORE, STAINLESS_STEEL_INGOT)));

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
