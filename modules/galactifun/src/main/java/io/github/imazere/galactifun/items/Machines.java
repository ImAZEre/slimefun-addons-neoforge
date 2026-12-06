package io.github.imazere.galactifun.items;

import java.util.List;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Galactifun workshop machines (placeable blocks). */
public final class Machines {
    public static final RecipeType CIRCUIT_PRESS_TYPE =
            new RecipeType(Galactifun.MOD_ID, "circuit_press");
    public static final RecipeType OXYGEN_COLLECTOR_TYPE =
            new RecipeType(Galactifun.MOD_ID, "oxygen_collector");
    public static final RecipeType ASSEMBLY_TABLE_TYPE =
            new RecipeType(Galactifun.MOD_ID, "assembly_table");
    public static final RecipeType DIAMOND_ANVIL_TYPE =
            new RecipeType(Galactifun.MOD_ID, "diamond_anvil");
    public static final RecipeType ATMOSPHERIC_HARVESTER_TYPE =
            new RecipeType(Galactifun.MOD_ID, "atmospheric_harvester");
    public static final RecipeType CHEMICAL_REACTOR_TYPE =
            new RecipeType(Galactifun.MOD_ID, "chemical_reactor");
    public static final RecipeType ELECTROLYZER_TYPE =
            new RecipeType(Galactifun.MOD_ID, "electrolyzer");
    public static final RecipeType FUSION_REACTOR_TYPE =
            new RecipeType(Galactifun.MOD_ID, "fusion_reactor");
    public static final RecipeType OXYGEN_FILLER_TYPE =
            new RecipeType(Galactifun.MOD_ID, "oxygen_filler");
    public static final RecipeType WORLD_GEN_TYPE = new RecipeType(Galactifun.MOD_ID, "world_gen");
    public static final RecipeType ALIEN_DROP_TYPE = new RecipeType(Galactifun.MOD_ID, "alien_drop");

    public static final SlimefunItemId ASSEMBLY_TABLE = id("assembly_table");
    public static final SlimefunItemId CIRCUIT_PRESS = id("circuit_press");
    public static final SlimefunItemId OXYGEN_COLLECTOR = id("oxygen_collector");
    public static final SlimefunItemId DIAMOND_ANVIL = id("diamond_anvil");
    public static final SlimefunItemId ATMOSPHERIC_HARVESTER = id("atmospheric_harvester");
    public static final SlimefunItemId CHEMICAL_REACTOR = id("chemical_reactor");
    public static final SlimefunItemId ELECTROLYZER = id("electrolyzer");
    public static final SlimefunItemId FUSION_REACTOR = id("fusion_reactor");
    public static final SlimefunItemId OXYGEN_FILLER = id("oxygen_filler");
    public static final SlimefunItemId COOLING_UNIT_1 = id("cooling_unit_1");
    public static final SlimefunItemId SPACE_HEATER_1 = id("space_heater_1");
    public static final SlimefunItemId ION_DISPERSER_1 = id("ion_disperser_1");
    public static final SlimefunItemId OXYGEN_SEALER = id("oxygen_sealer");
    public static final SlimefunItemId LAUNCH_PAD_CORE = id("launch_pad_core");
    public static final SlimefunItemId LAUNCH_PAD_FLOOR = id("launch_pad_floor");
    public static final SlimefunItemId STARGATE_RING = id("stargate_ring");
    public static final SlimefunItemId STARGATE_CONTROLLER = id("stargate_controller");
    public static final SlimefunItemId OBSERVATORY = id("observatory");
    public static final SlimefunItemId PLANETARY_ANALYZER = id("planetary_analyzer");
    public static final SlimefunItemId SPACE_SUIT_UPGRADER = id("space_suit_upgrader");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(CIRCUIT_PRESS_TYPE);
        recipes.registerType(OXYGEN_COLLECTOR_TYPE);
        recipes.registerType(ASSEMBLY_TABLE_TYPE);
        recipes.registerType(DIAMOND_ANVIL_TYPE);
        recipes.registerType(ATMOSPHERIC_HARVESTER_TYPE);
        recipes.registerType(CHEMICAL_REACTOR_TYPE);
        recipes.registerType(ELECTROLYZER_TYPE);
        recipes.registerType(FUSION_REACTOR_TYPE);
        recipes.registerType(OXYGEN_FILLER_TYPE);
        recipes.registerType(WORLD_GEN_TYPE);
        recipes.registerType(ALIEN_DROP_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        registerBlock(bridge, items, ASSEMBLY_TABLE, "Assembly Table");
        registerBlock(bridge, items, CIRCUIT_PRESS, "Circuit Press");
        registerBlock(bridge, items, OXYGEN_COLLECTOR, "Oxygen Collector");
        registerBlock(bridge, items, DIAMOND_ANVIL, "Diamond Anvil");
        registerBlock(bridge, items, ATMOSPHERIC_HARVESTER, "Atmospheric Harvester");
        registerBlock(bridge, items, CHEMICAL_REACTOR, "Chemical Reactor");
        registerBlock(bridge, items, ELECTROLYZER, "Electrolyzer");
        registerBlock(bridge, items, FUSION_REACTOR, "Fusion Reactor");
        registerBlock(bridge, items, OXYGEN_FILLER, "Oxygen Filler");
        registerBlock(bridge, items, COOLING_UNIT_1, "Cooling Unit I");
        registerBlock(bridge, items, SPACE_HEATER_1, "Space Heater I");
        registerBlock(bridge, items, ION_DISPERSER_1, "Ion Disperser I");
        registerBlock(bridge, items, OXYGEN_SEALER, "Oxygen Sealer");
        registerBlock(bridge, items, LAUNCH_PAD_CORE, "Launch Pad Core");
        registerBlock(bridge, items, LAUNCH_PAD_FLOOR, "Launch Pad Floor");
        registerBlock(bridge, items, STARGATE_RING, "Stargate Ring");
        registerBlock(bridge, items, STARGATE_CONTROLLER, "Stargate Controller");
        registerBlock(bridge, items, OBSERVATORY, "Observatory");
        registerBlock(bridge, items, PLANETARY_ANALYZER, "Planetary Analyzer");
        registerBlock(bridge, items, SPACE_SUIT_UPGRADER, "Space Suit Upgrader");
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ASSEMBLY_TABLE, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.HEAVY_DUTY_SHEET, Materials.DIAMOND_CIRCUIT, Materials.HEAVY_DUTY_SHEET)));
        recipes.register(new SlimefunRecipe(CIRCUIT_PRESS, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.HEAVY_DUTY_SHEET, Materials.REDSTONE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(OXYGEN_COLLECTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.HEAVY_DUTY_SHEET, Materials.REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(DIAMOND_ANVIL, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.SPACE_GRADE_PLATE, Materials.DIAMOND_ANVIL_CELL)));
        recipes.register(new SlimefunRecipe(ATMOSPHERIC_HARVESTER, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.FAN_BLADE, Materials.REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(CHEMICAL_REACTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.REINFORCED_CHANNEL, Materials.NOZZLE)));
        recipes.register(new SlimefunRecipe(ELECTROLYZER, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.GOLD_FOIL, Materials.REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(FUSION_REACTOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ADVANCED_PROCESSING_UNIT, Materials.LIFE_SUPPORT_MODULE)));
        recipes.register(new SlimefunRecipe(OXYGEN_FILLER, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.OXYGEN_REGENERATOR, Materials.OXYGEN_CANISTER)));
        recipes.register(new SlimefunRecipe(COOLING_UNIT_1, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ADVANCED_PROCESSING_UNIT, Materials.FAN_BLADE)));
        recipes.register(new SlimefunRecipe(SPACE_HEATER_1, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.GLOWSTONE_CIRCUIT, Materials.REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(ION_DISPERSER_1, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.LAPIS_CIRCUIT, Materials.REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(OXYGEN_SEALER, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.OXYGEN_REGENERATOR, Materials.REINFORCED_CHANNEL)));
        recipes.register(new SlimefunRecipe(LAUNCH_PAD_CORE, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ULTRA_DUTY_SHEET, Materials.ADVANCED_PROCESSING_UNIT)));
        recipes.register(new SlimefunRecipe(LAUNCH_PAD_FLOOR, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.SPACE_GRADE_PLATE)));
        recipes.register(new SlimefunRecipe(STARGATE_RING, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.LUNAR_GLASS, Materials.ENDER_BLOCK)));
        recipes.register(new SlimefunRecipe(STARGATE_CONTROLLER, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(STARGATE_RING, Materials.ADVANCED_PROCESSING_UNIT)));
        recipes.register(new SlimefunRecipe(OBSERVATORY, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.LUNAR_GLASS, Materials.LAPIS_CIRCUIT)));
        recipes.register(new SlimefunRecipe(PLANETARY_ANALYZER, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ADVANCED_PROCESSING_UNIT, Materials.GLOWSTONE_CIRCUIT)));
        recipes.register(new SlimefunRecipe(SPACE_SUIT_UPGRADER, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(Materials.ADVANCED_PROCESSING_UNIT, Materials.LIFE_SUPPORT_MODULE,
                        Materials.HEAVY_DUTY_SHEET)));
    }

    private static void registerBlock(
            MinecraftItemBridge bridge, ItemRegistry items, SlimefunItemId id, String name) {
        bridge.registerBoundMachine(items, new SlimefunItem(id, name));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Galactifun.MOD_ID, path);
    }
}
