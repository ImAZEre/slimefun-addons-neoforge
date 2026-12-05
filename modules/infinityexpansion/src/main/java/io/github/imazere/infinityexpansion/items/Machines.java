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
 * InfinityExpansion machines: placeable blocks + recipe types.
 *
 * <p>Logical tick/energy behaviour lives in {@code machines.*Logic} via
 * {@link io.github.imazere.infinityexpansion.machines.MachineBehaviors}. World BlockEntity
 * placement still does not auto-spawn those logics.
 */
public final class Machines {
    public static final RecipeType VOID_HARVESTER_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "void_harvester");
    public static final RecipeType QUARRY_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "quarry");
    public static final RecipeType RESOURCE_SYNTHESIZER_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "resource_synthesizer");

    public static final SlimefunItemId VOID_HARVESTER = id("void_harvester");
    public static final SlimefunItemId COBBLE_PRESS = id("cobble_press");
    public static final SlimefunItemId QUARRY = id("quarry");
    public static final SlimefunItemId RESOURCE_SYNTHESIZER = id("resource_synthesizer");
    public static final SlimefunItemId SINGULARITY_CONSTRUCTOR = id("singularity_constructor");
    public static final SlimefunItemId DATA_INFUSER = id("data_infuser");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(VOID_HARVESTER_TYPE);
        recipes.registerType(QUARRY_TYPE);
        recipes.registerType(RESOURCE_SYNTHESIZER_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundBlock(items, new SlimefunItem(VOID_HARVESTER, "Void Harvester"));
        bridge.registerBoundBlock(items, new SlimefunItem(COBBLE_PRESS, "Cobble Press"));
        bridge.registerBoundBlock(items, new SlimefunItem(QUARRY, "Quarry"));
        bridge.registerBoundBlock(items, new SlimefunItem(RESOURCE_SYNTHESIZER, "Resource Synthesizer"));
        bridge.registerBoundBlock(
                items, new SlimefunItem(SINGULARITY_CONSTRUCTOR, "Singularity Constructor"));
        bridge.registerBoundBlock(items, new SlimefunItem(DATA_INFUSER, "Data Infuser"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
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

        recipes.register(new SlimefunRecipe(
                QUARRY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_PLATE, Materials.MACHINE_CIRCUIT, Materials.MACHINE_PLATE,
                        Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MACHINE_CIRCUIT,
                        Materials.MAGSTEEL_PLATE, Materials.TITANIUM, Materials.MAGSTEEL_PLATE)));

        recipes.register(new SlimefunRecipe(
                RESOURCE_SYNTHESIZER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MACHINE_CIRCUIT,
                        Materials.VOID_INGOT, Materials.MYTHRIL, Materials.VOID_INGOT)));

        recipes.register(new SlimefunRecipe(
                SINGULARITY_CONSTRUCTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_PLATE, Materials.ADAMANTITE, Materials.MACHINE_PLATE,
                        Materials.INFINITY_CIRCUIT, Materials.MACHINE_CORE, Materials.INFINITY_CIRCUIT,
                        Materials.MACHINE_PLATE, Materials.ADAMANTITE, Materials.MACHINE_PLATE)));

        recipes.register(new SlimefunRecipe(
                DATA_INFUSER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_CIRCUIT, Materials.ENDER_ESSENCE, Materials.MACHINE_CIRCUIT,
                        Materials.VOID_INGOT, Materials.MACHINE_CORE, Materials.VOID_INGOT)));

        recipes.register(new SlimefunRecipe(
                Materials.COBBLE_2, RecipeType.MACHINE, List.of(Materials.COBBLE_1)));
        recipes.register(new SlimefunRecipe(
                Materials.COBBLE_3, RecipeType.MACHINE, List.of(Materials.COBBLE_2)));
        recipes.register(new SlimefunRecipe(
                Materials.TITANIUM, QUARRY_TYPE, List.of()));
        recipes.register(new SlimefunRecipe(
                Materials.MAGSTEEL, RESOURCE_SYNTHESIZER_TYPE, List.of(Materials.VOID_DUST)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(InfinityExpansion.MOD_ID, path);
    }
}
