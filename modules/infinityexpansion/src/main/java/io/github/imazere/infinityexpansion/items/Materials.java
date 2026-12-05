package io.github.imazere.infinityexpansion.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Full InfinityExpansion materials catalog (void chain, components, alloys, singularities, strainers).
 *
 * <p>Recipes that need missing Slimefun-core ingredients are stubbed with IE-only substitutes;
 * see module README / gap list.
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
    public static final SlimefunItemId FORTUNE_SINGULARITY = id("fortune_singularity");
    public static final SlimefunItemId EARTH_SINGULARITY = id("earth_singularity");
    public static final SlimefunItemId METAL_SINGULARITY = id("metal_singularity");
    public static final SlimefunItemId MAGIC_SINGULARITY = id("magic_singularity");
    public static final SlimefunItemId COPPER_SINGULARITY = id("copper_singularity");
    public static final SlimefunItemId ZINC_SINGULARITY = id("zinc_singularity");
    public static final SlimefunItemId TIN_SINGULARITY = id("tin_singularity");
    public static final SlimefunItemId ALUMINUM_SINGULARITY = id("aluminum_singularity");
    public static final SlimefunItemId SILVER_SINGULARITY = id("silver_singularity");
    public static final SlimefunItemId MAGNESIUM_SINGULARITY = id("magnesium_singularity");
    public static final SlimefunItemId LEAD_SINGULARITY = id("lead_singularity");
    public static final SlimefunItemId GOLD_SINGULARITY = id("gold_singularity");
    public static final SlimefunItemId IRON_SINGULARITY = id("iron_singularity");
    public static final SlimefunItemId DIAMOND_SINGULARITY = id("diamond_singularity");
    public static final SlimefunItemId EMERALD_SINGULARITY = id("emerald_singularity");
    public static final SlimefunItemId NETHERITE_SINGULARITY = id("netherite_singularity");
    public static final SlimefunItemId COAL_SINGULARITY = id("coal_singularity");
    public static final SlimefunItemId REDSTONE_SINGULARITY = id("redstone_singularity");
    public static final SlimefunItemId LAPIS_SINGULARITY = id("lapis_singularity");
    public static final SlimefunItemId QUARTZ_SINGULARITY = id("quartz_singularity");
    public static final SlimefunItemId INFINITY_SINGULARITY = id("infinity_singularity");
    public static final SlimefunItemId BASIC_STRAINER = id("basic_strainer");
    public static final SlimefunItemId ADVANCED_STRAINER = id("advanced_strainer");
    public static final SlimefunItemId REINFORCED_STRAINER = id("reinforced_strainer");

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
        bridge.registerBoundItem(items, item(INFINITY_CIRCUIT, "Infinite Machine Circuit"));
        bridge.registerBoundItem(items, item(INFINITY_CORE, "Infinite Machine Core"));
        bridge.registerBoundItem(items, item(FORTUNE_SINGULARITY, "Fortune Singularity"));
        bridge.registerBoundItem(items, item(EARTH_SINGULARITY, "Earth Singularity"));
        bridge.registerBoundItem(items, item(METAL_SINGULARITY, "Metal Singularity"));
        bridge.registerBoundItem(items, item(MAGIC_SINGULARITY, "Magic Singularity"));
        bridge.registerBoundItem(items, item(COPPER_SINGULARITY, "Copper Singularity"));
        bridge.registerBoundItem(items, item(ZINC_SINGULARITY, "Zinc Singularity"));
        bridge.registerBoundItem(items, item(TIN_SINGULARITY, "Tin Singularity"));
        bridge.registerBoundItem(items, item(ALUMINUM_SINGULARITY, "Aluminum Singularity"));
        bridge.registerBoundItem(items, item(SILVER_SINGULARITY, "Silver Singularity"));
        bridge.registerBoundItem(items, item(MAGNESIUM_SINGULARITY, "Magnesium Singularity"));
        bridge.registerBoundItem(items, item(LEAD_SINGULARITY, "Lead Singularity"));
        bridge.registerBoundItem(items, item(GOLD_SINGULARITY, "Gold Singularity"));
        bridge.registerBoundItem(items, item(IRON_SINGULARITY, "Iron Singularity"));
        bridge.registerBoundItem(items, item(DIAMOND_SINGULARITY, "Diamond Singularity"));
        bridge.registerBoundItem(items, item(EMERALD_SINGULARITY, "Emerald Singularity"));
        bridge.registerBoundItem(items, item(NETHERITE_SINGULARITY, "Netherite Singularity"));
        bridge.registerBoundItem(items, item(COAL_SINGULARITY, "Coal Singularity"));
        bridge.registerBoundItem(items, item(REDSTONE_SINGULARITY, "Redstone Singularity"));
        bridge.registerBoundItem(items, item(LAPIS_SINGULARITY, "Lapis Singularity"));
        bridge.registerBoundItem(items, item(QUARTZ_SINGULARITY, "Quartz Singularity"));
        bridge.registerBoundItem(items, item(INFINITY_SINGULARITY, "Infinity Singularity"));
        bridge.registerBoundItem(items, item(BASIC_STRAINER, "Basic Strainer"));
        bridge.registerBoundItem(items, item(ADVANCED_STRAINER, "Advanced Strainer"));
        bridge.registerBoundItem(items, item(REINFORCED_STRAINER, "Reinforced Strainer"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(VOID_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(VOID_BIT)));
        recipes.register(new SlimefunRecipe(VOID_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(VOID_DUST)));
        recipes.register(
                SlimefunRecipe.ofIngredients(
                        COBBLE_1,
                        RecipeType.ENHANCED_CRAFTING_TABLE,
                        RecipeIngredient.ofVanilla("minecraft:cobblestone", 9)));
        recipes.register(new SlimefunRecipe(COBBLE_2, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(COBBLE_1)));
        recipes.register(new SlimefunRecipe(COBBLE_3, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(COBBLE_2)));
        recipes.register(new SlimefunRecipe(COBBLE_4, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(COBBLE_3)));
        recipes.register(new SlimefunRecipe(COBBLE_5, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(COBBLE_4)));
        recipes.register(new SlimefunRecipe(MAGSTEEL_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, nineOf(MAGSTEEL)));
        recipes.register(new SlimefunRecipe(TITANIUM, RecipeType.SMELTERY, List.of(MAGSTEEL)));
        recipes.register(new SlimefunRecipe(MYTHRIL, RecipeType.SMELTERY, List.of(TITANIUM, IRON_SINGULARITY)));
        recipes.register(new SlimefunRecipe(ADAMANTITE, RecipeType.SMELTERY, List.of(MAGSTEEL, DIAMOND_SINGULARITY)));
        recipes.register(new SlimefunRecipe(
                MAGNONIUM, RecipeType.SMELTERY, List.of(MAGSTEEL, MAGNESIUM_SINGULARITY, ENDER_ESSENCE)));
        recipes.register(new SlimefunRecipe(
                FORTUNE_SINGULARITY,
                RecipeType.SMELTERY,
                List.of(GOLD_SINGULARITY, DIAMOND_SINGULARITY, EMERALD_SINGULARITY, NETHERITE_SINGULARITY, ADAMANTITE)));
        recipes.register(new SlimefunRecipe(
                MAGIC_SINGULARITY,
                RecipeType.SMELTERY,
                List.of(REDSTONE_SINGULARITY, LAPIS_SINGULARITY, QUARTZ_SINGULARITY, MAGNESIUM_SINGULARITY, MAGNONIUM)));
        recipes.register(new SlimefunRecipe(
                EARTH_SINGULARITY,
                RecipeType.SMELTERY,
                List.of(COBBLE_4, COAL_SINGULARITY, IRON_SINGULARITY, COPPER_SINGULARITY, LEAD_SINGULARITY)));
        recipes.register(new SlimefunRecipe(
                METAL_SINGULARITY,
                RecipeType.SMELTERY,
                List.of(SILVER_SINGULARITY, ALUMINUM_SINGULARITY, TIN_SINGULARITY, ZINC_SINGULARITY, TITANIUM)));
        recipes.register(new SlimefunRecipe(
                INFINITY_INGOT,
                RecipeType.SMELTERY,
                List.of(
                        EARTH_SINGULARITY,
                        MYTHRIL,
                        FORTUNE_SINGULARITY,
                        MAGIC_SINGULARITY,
                        VOID_INGOT,
                        METAL_SINGULARITY)));
        recipes.register(new SlimefunRecipe(
                INFINITY_CIRCUIT,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(MACHINE_CIRCUIT, INFINITY_INGOT, MACHINE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(
                INFINITY_CORE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(MACHINE_CORE, INFINITY_CIRCUIT, MACHINE_CORE)));
        recipes.register(new SlimefunRecipe(
                MACHINE_CORE,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(
                        TITANIUM, MACHINE_CIRCUIT, TITANIUM,
                        MACHINE_CIRCUIT, MACHINE_PLATE, MACHINE_CIRCUIT,
                        TITANIUM, MACHINE_CIRCUIT, TITANIUM)));
        recipes.register(new SlimefunRecipe(
                BASIC_STRAINER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(MAGSTEEL)));
        recipes.register(new SlimefunRecipe(
                ADVANCED_STRAINER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(MAGSTEEL, BASIC_STRAINER, MAGSTEEL)));
        recipes.register(new SlimefunRecipe(
                REINFORCED_STRAINER,
                RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(TITANIUM, ADVANCED_STRAINER, TITANIUM)));
        recipes.register(new SlimefunRecipe(ENDER_ESSENCE, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VOID_BIT, Machines.VOID_HARVESTER_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(COPPER_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ZINC_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TIN_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALUMINUM_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SILVER_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MAGNESIUM_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LEAD_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GOLD_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(IRON_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DIAMOND_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(EMERALD_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(NETHERITE_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(COAL_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(REDSTONE_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LAPIS_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(QUARTZ_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(INFINITY_SINGULARITY, Machines.SINGULARITY_CONSTRUCTOR_TYPE, Collections.emptyList()));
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
