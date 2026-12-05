package io.github.imazere.infinityexpansion.items;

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
 * First-slice machines: placeable blocks registered through {@link MinecraftItemBridge}.
 *
 * <p>World tick / energy / inventory behaviour is not wired yet (no BlockEntity bridge in core).
 * See module README TODOs.
 */
public final class Machines {
    /** Custom recipe type: Void Harvester produces Void Bits over time. */
    public static final RecipeType VOID_HARVESTER_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "void_harvester");

    public static final SlimefunItemId VOID_HARVESTER = id("void_harvester");
    public static final SlimefunItemId COBBLE_PRESS = id("cobble_press");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(VOID_HARVESTER_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, new SlimefunItem(VOID_HARVESTER, "Void Harvester"));
        bridge.registerBoundBlock(items, new SlimefunItem(COBBLE_PRESS, "Cobble Press"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // Crafting stubs using only first-slice IE materials (upstream also needs SF GEO_MINER / presses).
        recipes.register(new SlimefunRecipe(
                VOID_HARVESTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_PLATE, Materials.MACHINE_CIRCUIT, Materials.MACHINE_PLATE,
                        Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MACHINE_CIRCUIT,
                        Materials.MACHINE_PLATE, Materials.VOID_INGOT, Materials.MACHINE_PLATE)));

        recipes.register(new SlimefunRecipe(
                COBBLE_PRESS,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_PLATE, Materials.COBBLE_2, Materials.MACHINE_PLATE,
                        Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MACHINE_CIRCUIT,
                        Materials.MACHINE_PLATE, Materials.COBBLE_2, Materials.MACHINE_PLATE)));

        // Cobble Press processing: cobble_1 → cobble_2 (logical MACHINE recipe)
        recipes.register(new SlimefunRecipe(
                Materials.COBBLE_2,
                RecipeType.MACHINE,
                List.of(Materials.COBBLE_1)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(InfinityExpansion.MOD_ID, path);
    }
}
