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
 * First-slice InfinityExpansion materials (void chain + machine components).
 *
 * <p>Ported from upstream {@code Materials} (Mooy1 / Riley31415). Crafting that depends on
 * missing Slimefun core alloys is omitted and listed as TODO in the module README.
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
    }

    /**
     * Registers IE-internal recipes that do not need missing Slimefun core ingredients.
     */
    public static void registerRecipes(RecipeRegistry recipes) {
        // 9 void bits → void dust (enhanced crafting)
        recipes.register(new SlimefunRecipe(
                VOID_DUST,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                nineOf(VOID_BIT)));

        // 9 void dust → void ingot
        recipes.register(new SlimefunRecipe(
                VOID_INGOT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                nineOf(VOID_DUST)));

        // 9 cobble_1 → cobble_2 (vanilla cobble → cobble_1 needs Minecraft stack matching — TODO)
        recipes.register(new SlimefunRecipe(
                COBBLE_2,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                nineOf(COBBLE_1)));

        // MagSteel plate from MagSteel only (upstream also needs HARDENED_METAL_INGOT — TODO)
        recipes.register(new SlimefunRecipe(
                MAGSTEEL_PLATE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        MAGSTEEL, MAGSTEEL, MAGSTEEL,
                        MAGSTEEL, MAGSTEEL, MAGSTEEL,
                        MAGSTEEL, MAGSTEEL, MAGSTEEL)));

        // Void bit output of the Void Harvester machine (logical recipe stub)
        recipes.register(new SlimefunRecipe(
                VOID_BIT,
                Machines.VOID_HARVESTER_TYPE,
                Collections.emptyList()));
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
