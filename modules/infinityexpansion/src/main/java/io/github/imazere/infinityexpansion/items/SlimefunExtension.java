package io.github.imazere.infinityexpansion.items;

import java.util.List;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.recipe.IeRecipeShapes;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * InfinityExpansion upgrades / extensions of Slimefun machines (chargers, enchanters, capacitors…).
 */
public final class SlimefunExtension {
    public static final SlimefunItemId ADVANCED_GEO_MINER = id("advanced_geo_miner");
    public static final SlimefunItemId ADVANCED_SMELTERY = id("advanced_smeltery");
    public static final SlimefunItemId ADVANCED_CHARGER = id("advanced_charger");
    public static final SlimefunItemId INFINITY_CHARGER = id("infinity_charger");
    public static final SlimefunItemId ADVANCED_NETHER_STAR_REACTOR = id("advanced_nether_star_reactor");
    public static final SlimefunItemId ADVANCED_ENCHANTER = id("advanced_enchanter");
    public static final SlimefunItemId ADVANCED_DISENCHANTER = id("advanced_disenchanter");
    public static final SlimefunItemId INFINITY_ENCHANTER = id("infinity_enchanter");
    public static final SlimefunItemId INFINITY_DISENCHANTER = id("infinity_disenchanter");
    public static final SlimefunItemId INFINITY_CAPACITOR = id("infinity_capacitor");
    public static final SlimefunItemId VOID_CAPACITOR = id("void_capacitor");

    private SlimefunExtension() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(ADVANCED_GEO_MINER, "Advanced GeoMiner"));
        bridge.registerBoundMachine(items, item(ADVANCED_SMELTERY, "Advanced Smeltery"));
        bridge.registerBoundMachine(items, item(ADVANCED_CHARGER, "Advanced Charger"));
        bridge.registerBoundMachine(items, item(INFINITY_CHARGER, "Infinity Charger"));
        bridge.registerBoundMachine(items, item(ADVANCED_NETHER_STAR_REACTOR, "Advanced Nether Star Reactor"));
        bridge.registerBoundMachine(items, item(ADVANCED_ENCHANTER, "Advanced Enchanter"));
        bridge.registerBoundMachine(items, item(ADVANCED_DISENCHANTER, "Advanced Disenchanter"));
        bridge.registerBoundMachine(items, item(INFINITY_ENCHANTER, "Infinity Enchanter"));
        bridge.registerBoundMachine(items, item(INFINITY_DISENCHANTER, "Infinity Disenchanter"));
        bridge.registerBoundMachine(items, item(INFINITY_CAPACITOR, "Infinite Capacitor"));
        bridge.registerBoundMachine(items, item(VOID_CAPACITOR, "Void Capacitor"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                ADVANCED_GEO_MINER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, Materials.MACHINE_CORE, Materials.TITANIUM)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_SMELTERY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MAGSTEEL_PLATE, Materials.MACHINE_CORE)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        ADVANCED_CHARGER,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        IeRecipeShapes.centerRow(
                                Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.TITANIUM)));
        recipes.register(new SlimefunRecipe(
                INFINITY_CHARGER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, ADVANCED_CHARGER, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_NETHER_STAR_REACTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VOID_INGOT, Materials.MACHINE_CORE, Materials.ADAMANTITE)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_ENCHANTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MYTHRIL, Materials.MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_DISENCHANTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MAGNONIUM, Materials.MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                INFINITY_ENCHANTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, ADVANCED_ENCHANTER, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                INFINITY_DISENCHANTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, ADVANCED_DISENCHANTER, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                VOID_CAPACITOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VOID_INGOT, Materials.MACHINE_CORE, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_CAPACITOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_INGOT, VOID_CAPACITOR, Materials.INFINITY_CORE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(InfinityExpansion.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }

    private static List<SlimefunItemId> nineOf(SlimefunItemId id) {
        return List.of(id, id, id, id, id, id, id, id, id);
    }
}
