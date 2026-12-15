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
 * Full InfinityExpansion machines catalog (placeable blocks + recipe types).
 *
 * <p>Logical tick/energy behaviour lives in {@code machines.*Logic} via
 * {@link io.github.imazere.infinityexpansion.machines.MachineBehaviors}.
 */
public final class Machines {
    public static final RecipeType VOID_HARVESTER_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "void_harvester");
    public static final RecipeType QUARRY_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "quarry");
    public static final RecipeType RESOURCE_SYNTHESIZER_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "resource_synthesizer");
    public static final RecipeType SINGULARITY_CONSTRUCTOR_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "singularity_constructor");
    public static final RecipeType GEO_QUARRY_TYPE =
            new RecipeType(InfinityExpansion.MOD_ID, "geo_quarry");

    public static final SlimefunItemId VOID_HARVESTER = id("void_harvester");
    public static final SlimefunItemId INFINITE_VOID_HARVESTER = id("infinite_void_harvester");
    public static final SlimefunItemId COBBLE_PRESS = id("cobble_press");
    public static final SlimefunItemId RESOURCE_SYNTHESIZER = id("resource_synthesizer");
    public static final SlimefunItemId SINGULARITY_CONSTRUCTOR = id("singularity_constructor");
    public static final SlimefunItemId INFINITY_CONSTRUCTOR = id("infinity_constructor");
    public static final SlimefunItemId BASIC_VIRTUAL_FARM = id("basic_virtual_farm");
    public static final SlimefunItemId ADVANCED_VIRTUAL_FARM = id("advanced_virtual_farm");
    public static final SlimefunItemId INFINITY_VIRTUAL_FARM = id("infinity_virtual_farm");
    public static final SlimefunItemId BASIC_TREE_GROWER = id("basic_tree_grower");
    public static final SlimefunItemId ADVANCED_TREE_GROWER = id("advanced_tree_grower");
    public static final SlimefunItemId INFINITY_TREE_GROWER = id("infinity_tree_grower");
    public static final SlimefunItemId POWERED_BEDROCK = id("powered_bedrock");
    public static final SlimefunItemId GEO_QUARRY = id("geo_quarry");
    public static final SlimefunItemId EXTREME_FREEZER = id("extreme_freezer");
    public static final SlimefunItemId DUST_EXTRACTOR = id("dust_extractor");
    public static final SlimefunItemId INFINITY_DUST_EXTRACTOR = id("infinity_dust_extractor");
    public static final SlimefunItemId INGOT_FORMER = id("ingot_former");
    public static final SlimefunItemId INFINITY_INGOT_FORMER = id("infinity_ingot_former");
    public static final SlimefunItemId URANIUM_EXTRACTOR = id("uranium_extractor");
    public static final SlimefunItemId DECOMPRESSOR = id("decompressor");
    public static final SlimefunItemId GEAR_TRANSFORMER = id("gear_transformer");
    public static final SlimefunItemId BASIC_COBBLE_GEN = id("basic_cobble_gen");
    public static final SlimefunItemId ADVANCED_COBBLE_GEN = id("advanced_cobble_gen");
    public static final SlimefunItemId INFINITY_COBBLE_GEN = id("infinity_cobble_gen");
    public static final SlimefunItemId BASIC_OBSIDIAN_GEN = id("basic_obsidian_gen");
    public static final SlimefunItemId STONEWORKS_FACTORY = id("stoneworks_factory");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(VOID_HARVESTER_TYPE);
        recipes.registerType(QUARRY_TYPE);
        recipes.registerType(RESOURCE_SYNTHESIZER_TYPE);
        recipes.registerType(SINGULARITY_CONSTRUCTOR_TYPE);
        recipes.registerType(GEO_QUARRY_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(VOID_HARVESTER, "Void Harvester"));
        bridge.registerBoundMachine(items, item(INFINITE_VOID_HARVESTER, "Infinite Void Harvester"));
        bridge.registerBoundMachine(items, item(COBBLE_PRESS, "Cobble Press"));
        bridge.registerBoundMachine(items, item(RESOURCE_SYNTHESIZER, "Resource Synthesizer"));
        bridge.registerBoundMachine(items, item(SINGULARITY_CONSTRUCTOR, "Singularity Constructor"));
        bridge.registerBoundMachine(items, item(INFINITY_CONSTRUCTOR, "Infinity Constructor"));
        bridge.registerBoundMachine(items, item(BASIC_VIRTUAL_FARM, "Basic Virtual Farm"));
        bridge.registerBoundMachine(items, item(ADVANCED_VIRTUAL_FARM, "Advanced Virtual Farm"));
        bridge.registerBoundMachine(items, item(INFINITY_VIRTUAL_FARM, "Infinity Virtual Farm"));
        bridge.registerBoundMachine(items, item(BASIC_TREE_GROWER, "Basic Tree Grower"));
        bridge.registerBoundMachine(items, item(ADVANCED_TREE_GROWER, "Advanced Tree Grower"));
        bridge.registerBoundMachine(items, item(INFINITY_TREE_GROWER, "Infinity Tree Grower"));
        bridge.registerBoundMachine(items, item(POWERED_BEDROCK, "Powered Bedrock"));
        bridge.registerBoundMachine(items, item(GEO_QUARRY, "Geo Quarry"));
        bridge.registerBoundMachine(items, item(EXTREME_FREEZER, "Extreme Freezer"));
        bridge.registerBoundMachine(items, item(DUST_EXTRACTOR, "Dust Extractor"));
        bridge.registerBoundMachine(items, item(INFINITY_DUST_EXTRACTOR, "Infinity Dust Extractor"));
        bridge.registerBoundMachine(items, item(INGOT_FORMER, "Ingot Former"));
        bridge.registerBoundMachine(items, item(INFINITY_INGOT_FORMER, "Infinity Ingot Former"));
        bridge.registerBoundMachine(items, item(URANIUM_EXTRACTOR, "Uranium Extractor"));
        bridge.registerBoundMachine(items, item(DECOMPRESSOR, "Decompressor"));
        bridge.registerBoundMachine(items, item(GEAR_TRANSFORMER, "Gear Transformer"));
        bridge.registerBoundMachine(items, item(BASIC_COBBLE_GEN, "Basic Cobble Generator"));
        bridge.registerBoundMachine(items, item(ADVANCED_COBBLE_GEN, "Advanced Cobble Generator"));
        bridge.registerBoundMachine(items, item(INFINITY_COBBLE_GEN, "Infinity Cobble Generator"));
        bridge.registerBoundMachine(items, item(BASIC_OBSIDIAN_GEN, "Obsidian Generator"));
        bridge.registerBoundMachine(items, item(STONEWORKS_FACTORY, "Stoneworks Factory"));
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
                INFINITE_VOID_HARVESTER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.VOID_INGOT, Materials.INFINITY_CIRCUIT, Materials.VOID_INGOT,
                        Materials.INFINITY_CIRCUIT, VOID_HARVESTER, Materials.INFINITY_CIRCUIT,
                        Materials.VOID_INGOT, Materials.INFINITY_CORE, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                COBBLE_PRESS,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_PLATE, Materials.COBBLE_2, Materials.MACHINE_PLATE,
                        Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MACHINE_CIRCUIT,
                        Materials.MACHINE_PLATE, Materials.COBBLE_2, Materials.MACHINE_PLATE)));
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
                INFINITY_CONSTRUCTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.INFINITY_INGOT, Materials.INFINITY_CIRCUIT, Materials.INFINITY_INGOT,
                        Materials.INFINITY_CIRCUIT, SINGULARITY_CONSTRUCTOR, Materials.INFINITY_CIRCUIT,
                        Materials.INFINITY_INGOT, Materials.INFINITY_CORE, Materials.INFINITY_INGOT)));
        recipes.register(new SlimefunRecipe(
                BASIC_VIRTUAL_FARM,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MACHINE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_VIRTUAL_FARM,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MAGSTEEL_PLATE, BASIC_VIRTUAL_FARM, Materials.MAGSTEEL_PLATE)));
        recipes.register(new SlimefunRecipe(
                INFINITY_VIRTUAL_FARM,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, ADVANCED_VIRTUAL_FARM, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                BASIC_TREE_GROWER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MACHINE_PLATE)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_TREE_GROWER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MAGSTEEL_PLATE, BASIC_TREE_GROWER, Materials.MAGSTEEL_PLATE)));
        recipes.register(new SlimefunRecipe(
                INFINITY_TREE_GROWER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, ADVANCED_TREE_GROWER, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                POWERED_BEDROCK,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.VOID_INGOT, Materials.INFINITY_CORE, Materials.VOID_INGOT)));
        recipes.register(new SlimefunRecipe(
                GEO_QUARRY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        Materials.MACHINE_PLATE, Materials.MACHINE_CIRCUIT, Materials.MACHINE_PLATE,
                        Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MACHINE_CIRCUIT,
                        Materials.MAGSTEEL_PLATE, Materials.TITANIUM, Materials.MAGSTEEL_PLATE)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        EXTREME_FREEZER,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        IeRecipeShapes.centerRow(
                                Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.COBBLE_2)));
        recipes.register(new SlimefunRecipe(
                DUST_EXTRACTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.COBBLE_2)));
        recipes.register(new SlimefunRecipe(
                INFINITY_DUST_EXTRACTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, DUST_EXTRACTOR, Materials.INFINITY_CORE)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        INGOT_FORMER,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        IeRecipeShapes.centerRow(
                                Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.VOID_DUST)));
        recipes.register(new SlimefunRecipe(
                INFINITY_INGOT_FORMER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, INGOT_FORMER, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                URANIUM_EXTRACTOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.MACHINE_CORE, Materials.MAGSTEEL)));
        recipes.register(new SlimefunRecipe(
                DECOMPRESSOR,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, Materials.COBBLE_3, Materials.MACHINE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                GEAR_TRANSFORMER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, Materials.ADAMANTITE, Materials.MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                BASIC_COBBLE_GEN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.COBBLE_1, Materials.MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_COBBLE_GEN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MAGSTEEL_PLATE, BASIC_COBBLE_GEN, Materials.MAGSTEEL_PLATE)));
        recipes.register(new SlimefunRecipe(
                INFINITY_COBBLE_GEN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.INFINITY_CIRCUIT, ADVANCED_COBBLE_GEN, Materials.INFINITY_CORE)));
        recipes.register(new SlimefunRecipe(
                BASIC_OBSIDIAN_GEN,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_CIRCUIT, Materials.VOID_INGOT, Materials.MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                STONEWORKS_FACTORY,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.MACHINE_PLATE, BASIC_COBBLE_GEN, Materials.MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(Materials.COBBLE_2, RecipeType.MACHINE, List.of(Materials.COBBLE_1)));
        recipes.register(new SlimefunRecipe(Materials.COBBLE_3, RecipeType.MACHINE, List.of(Materials.COBBLE_2)));
        recipes.register(new SlimefunRecipe(Materials.TITANIUM, QUARRY_TYPE, List.of()));
        recipes.register(new SlimefunRecipe(
                Materials.MAGSTEEL, RESOURCE_SYNTHESIZER_TYPE, List.of(Materials.VOID_DUST)));
        recipes.register(new SlimefunRecipe(Materials.ENDER_ESSENCE, GEO_QUARRY_TYPE, List.of()));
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
