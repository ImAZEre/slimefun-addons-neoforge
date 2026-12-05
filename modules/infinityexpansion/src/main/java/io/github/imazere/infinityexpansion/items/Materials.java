package io.github.imazere.infinityexpansion.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * InfinityExpansion materials (void chain, machine components, alloys, cobble ladder).
 *
 * <p>Ported from upstream {@code Materials} (Mooy1 / Riley31415). Crafting that depends on
 * missing Slimefun core alloys is stubbed and listed as TODO in the module README.
 */
public final class Materials {
    public static final SlimefunItemId VOID_BIT = id("void_bit");
    public static final SlimefunItemId VOID_DUST = id("void_dust");
    public static final SlimefunItemId VOID_INGOT = id("void_ingot");
    public static final SlimefunItemId MAGSTEEL = id("magsteel");
    public static final SlimefunItemId MAGSTEEL_PLATE = id("magsteel_plate");
    public static final SlimefunItemId MACHINE_CIRCUIT = id("machine_circuit");
    public static final SlimefunItemId MACHINE_CORE = id("machine_core");
    public static final SlimefunItemId MACHINE_PLATE = id("machine_plate");
    public static final SlimefunItemId COBBLE_1 = id("compressed_cobblestone_1");
    public static final SlimefunItemId COBBLE_2 = id("compressed_cobblestone_2");
    // Deepen slice
    public static final SlimefunItemId COBBLE_3 = id("compressed_cobblestone_3");
    public static final SlimefunItemId COBBLE_4 = id("compressed_cobblestone_4");
    public static final SlimefunItemId COBBLE_5 = id("compressed_cobblestone_5");
    public static final SlimefunItemId TITANIUM = id("titanium");
    public static final SlimefunItemId MYTHRIL = id("mythril");
    public static final SlimefunItemId ADAMANTITE = id("adamantite");
    public static final SlimefunItemId MAGNONIUM = id("magnonium");
    public static final SlimefunItemId ENDER_ESSENCE = id("ender_essence");
    public static final SlimefunItemId INFINITY_INGOT = id("infinity_ingot");
    public static final SlimefunItemId INFINITY_CIRCUIT = id("infinity_circuit");
    public static final SlimefunItemId INFINITY_CORE = id("infinity_core");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(VOID_BIT, "Void Bit"));
        bridge.registerBoundItem(items, item(VOID_DUST, "Void Dust"));
        bridge.registerBoundItem(items, item(VOID_INGOT, "Void Ingot"));
        bridge.registerBoundItem(items, item(MAGSTEEL, "MagSteel"));
        bridge.registerBoundItem(items, item(MAGSTEEL_PLATE, "MagSteel Plate"));
        bridge.registerBoundItem(items, item(MACHINE_CIRCUIT, "Machine Circuit"));
        bridge.registerBoundItem(items, item(MACHINE_CORE, "Machine Core"));
        bridge.registerBoundItem(items, item(MACHINE_PLATE, "Machine Plate"));
        bridge.registerBoundItem(items, item(COBBLE_1, "Single Compressed Cobblestone"));
        bridge.registerBoundItem(items, item(COBBLE_2, "Double Compressed Cobblestone"));
        bridge.registerBoundItem(items, item(COBBLE_3, "Triple Compressed Cobblestone"));
        bridge.registerBoundItem(items, item(COBBLE_4, "Quadruple Compressed Cobblestone"));
        bridge.registerBoundItem(items, item(COBBLE_5, "Quintuple Compressed Cobblestone"));
        bridge.registerBoundItem(items, item(TITANIUM, "Titanium"));
        bridge.registerBoundItem(items, item(MYTHRIL, "Mythril"));
        bridge.registerBoundItem(items, item(ADAMANTITE, "Adamantite"));
        bridge.registerBoundItem(items, item(MAGNONIUM, "Magnonium"));
        bridge.registerBoundItem(items, item(ENDER_ESSENCE, "Ender Essence"));
        bridge.registerBoundItem(items, item(INFINITY_INGOT, "Infinity Ingot"));
        bridge.registerBoundItem(items, item(INFINITY_CIRCUIT, "Infinity Circuit"));
        bridge.registerBoundItem(items, item(INFINITY_CORE, "Infinity Core"));
    }

    /**
     * Registers IE-internal recipes that do not need missing Slimefun core ingredients.
     */
    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(
                VOID_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(VOID_BIT)));
        recipes.register(new SlimefunRecipe(
                VOID_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(VOID_DUST)));

        recipes.register(new SlimefunRecipe(
                COBBLE_2, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(COBBLE_1)));
        recipes.register(new SlimefunRecipe(
                COBBLE_3, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(COBBLE_2)));
        recipes.register(new SlimefunRecipe(
                COBBLE_4, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(COBBLE_3)));
        recipes.register(new SlimefunRecipe(
                COBBLE_5, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(COBBLE_4)));

        recipes.register(new SlimefunRecipe(
                MAGSTEEL_PLATE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        MAGSTEEL, MAGSTEEL, MAGSTEEL,
                        MAGSTEEL, MAGSTEEL, MAGSTEEL,
                        MAGSTEEL, MAGSTEEL, MAGSTEEL)));

        // Alloy stubs (upstream needs SF smeltery metals)
        recipes.register(new SlimefunRecipe(TITANIUM, RecipeType.SMELTERY, List.of(MAGSTEEL)));
        recipes.register(new SlimefunRecipe(MYTHRIL, RecipeType.SMELTERY, List.of(TITANIUM)));
        recipes.register(new SlimefunRecipe(ADAMANTITE, RecipeType.SMELTERY, List.of(MYTHRIL)));
        recipes.register(new SlimefunRecipe(
                MAGNONIUM, RecipeType.SMELTERY, List.of(ADAMANTITE, MAGSTEEL)));

        recipes.register(new SlimefunRecipe(
                ENDER_ESSENCE, RecipeType.NULL, Collections.emptyList()));

        recipes.register(new SlimefunRecipe(
                INFINITY_INGOT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(VOID_INGOT, MAGNONIUM, VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_CIRCUIT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(MACHINE_CIRCUIT, INFINITY_INGOT, MACHINE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_CORE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(MACHINE_CORE, INFINITY_CIRCUIT, MACHINE_CORE)));

        recipes.register(new SlimefunRecipe(
                VOID_BIT, Machines.VOID_HARVESTER_TYPE, Collections.emptyList()));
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
