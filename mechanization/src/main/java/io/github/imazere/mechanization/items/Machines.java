package io.github.imazere.mechanization.items;

import java.util.List;

import io.github.imazere.mechanization.Mechanization;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Mechanization machines (placeable) — upstream loot_table/machines. */
public final class Machines {
    public static final SlimefunItemId ALLOY_FURNACE = id("alloy_furnace");
    public static final SlimefunItemId ARC_FURNACE = id("arc_furnace");
    public static final SlimefunItemId AUTO_FARM = id("auto_farm");
    public static final SlimefunItemId AUTO_FISHER = id("auto_fisher");
    public static final SlimefunItemId BIO_GENERATOR = id("bio_generator");
    public static final SlimefunItemId BLOCK_BREAKER = id("block_breaker");
    public static final SlimefunItemId CASTING_BASIN = id("casting_basin");
    public static final SlimefunItemId CONDUCTIVE_CABLE = id("conductive_cable");
    public static final SlimefunItemId COPPER_CABLE = id("copper_cable");
    public static final SlimefunItemId CREATIVE_BATTERY = id("creative_battery");
    public static final SlimefunItemId DIMENSIONAL_GENERATOR = id("dimensional_generator");
    public static final SlimefunItemId ELECTRIC_FURNACE = id("electric_furnace");
    public static final SlimefunItemId ELECTRIC_LAMP = id("electric_lamp");
    public static final SlimefunItemId ENCHANTING_STATION = id("enchanting_station");
    public static final SlimefunItemId ENERGY_RELAY = id("energy_relay");
    public static final SlimefunItemId FLUID_ACCUMULATOR = id("fluid_accumulator");
    public static final SlimefunItemId FLUID_PIPE = id("fluid_pipe");
    public static final SlimefunItemId FLUID_PIPE_X2 = id("fluid_pipe_x2");
    public static final SlimefunItemId GRINDER = id("grinder");
    public static final SlimefunItemId GROWTH_ACCELERATOR = id("growth_accelerator");
    public static final SlimefunItemId HARDENED_FLUID_TANK = id("hardened_fluid_tank");
    public static final SlimefunItemId ITEM_REFORMER = id("item_reformer");
    public static final SlimefunItemId LIGHTNING_GENERATOR = id("lightning_generator");
    public static final SlimefunItemId MACHINE_OBSERVER = id("machine_observer");
    public static final SlimefunItemId MOB_GRINDER = id("mob_grinder");
    public static final SlimefunItemId PRESSURIZED_FLUID_TANK = id("pressurized_fluid_tank");
    public static final SlimefunItemId QUARRY = id("quarry");
    public static final SlimefunItemId SOLAR_PANEL = id("solar_panel");
    public static final SlimefunItemId SPAWNER_CONTROLLER = id("spawner_controller");
    public static final SlimefunItemId SPAWNER_MOVER = id("spawner_mover");
    public static final SlimefunItemId STEAM_GENERATOR = id("steam_generator");
    public static final SlimefunItemId SUPER_CONDUCTIVE_CABLE = id("super_conductive_cable");
    public static final SlimefunItemId TELEPORTER = id("teleporter");
    public static final SlimefunItemId THERMOELECTRIC_GENERATOR = id("thermoelectric_generator");
    public static final SlimefunItemId TIER1_BATTERY = id("tier1_battery");
    public static final SlimefunItemId TIER2_BATTERY = id("tier2_battery");
    public static final SlimefunItemId TIER3_BATTERY = id("tier3_battery");
    public static final SlimefunItemId TREE_FELLER = id("tree_feller");
    public static final SlimefunItemId WOODEN_FLUID_TANK = id("wooden_fluid_tank");

    private Machines() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, item(ALLOY_FURNACE, "Alloy Furnace"));
        bridge.registerBoundMachine(items, item(ARC_FURNACE, "Arc Furnace"));
        bridge.registerBoundMachine(items, item(AUTO_FARM, "Auto Farm"));
        bridge.registerBoundMachine(items, item(AUTO_FISHER, "Auto Fisher"));
        bridge.registerBoundMachine(items, item(BIO_GENERATOR, "Bio Generator"));
        bridge.registerBoundMachine(items, item(BLOCK_BREAKER, "Block Breaker"));
        bridge.registerBoundMachine(items, item(CASTING_BASIN, "Casting Basin"));
        bridge.registerBoundMachine(items, item(CONDUCTIVE_CABLE, "Conductive Cable"));
        bridge.registerBoundMachine(items, item(COPPER_CABLE, "Copper Cable"));
        bridge.registerBoundMachine(items, item(CREATIVE_BATTERY, "Creative Battery"));
        bridge.registerBoundMachine(items, item(DIMENSIONAL_GENERATOR, "Dimensional Generator"));
        bridge.registerBoundMachine(items, item(ELECTRIC_FURNACE, "Electric Furnace"));
        bridge.registerBoundMachine(items, item(ELECTRIC_LAMP, "Electric Lamp"));
        bridge.registerBoundMachine(items, item(ENCHANTING_STATION, "Enchanting Station"));
        bridge.registerBoundMachine(items, item(ENERGY_RELAY, "Energy Relay"));
        bridge.registerBoundMachine(items, item(FLUID_ACCUMULATOR, "Fluid Accumulator"));
        bridge.registerBoundMachine(items, item(FLUID_PIPE, "Fluid Pipe"));
        bridge.registerBoundMachine(items, item(FLUID_PIPE_X2, "Fluid Pipe X2"));
        bridge.registerBoundMachine(items, item(GRINDER, "Grinder"));
        bridge.registerBoundMachine(items, item(GROWTH_ACCELERATOR, "Growth Accelerator"));
        bridge.registerBoundMachine(items, item(HARDENED_FLUID_TANK, "Hardened Fluid Tank"));
        bridge.registerBoundMachine(items, item(ITEM_REFORMER, "Item Reformer"));
        bridge.registerBoundMachine(items, item(LIGHTNING_GENERATOR, "Lightning Generator"));
        bridge.registerBoundMachine(items, item(MACHINE_OBSERVER, "Machine Observer"));
        bridge.registerBoundMachine(items, item(MOB_GRINDER, "Mob Grinder"));
        bridge.registerBoundMachine(items, item(PRESSURIZED_FLUID_TANK, "Pressurized Fluid Tank"));
        bridge.registerBoundMachine(items, item(QUARRY, "Quarry"));
        bridge.registerBoundMachine(items, item(SOLAR_PANEL, "Solar Panel"));
        bridge.registerBoundMachine(items, item(SPAWNER_CONTROLLER, "Spawner Controller"));
        bridge.registerBoundMachine(items, item(SPAWNER_MOVER, "Spawner Mover"));
        bridge.registerBoundMachine(items, item(STEAM_GENERATOR, "Steam Generator"));
        bridge.registerBoundMachine(items, item(SUPER_CONDUCTIVE_CABLE, "Super Conductive Cable"));
        bridge.registerBoundMachine(items, item(TELEPORTER, "Teleporter"));
        bridge.registerBoundMachine(items, item(THERMOELECTRIC_GENERATOR, "Thermoelectric Generator"));
        bridge.registerBoundMachine(items, item(TIER1_BATTERY, "Tier1 Battery"));
        bridge.registerBoundMachine(items, item(TIER2_BATTERY, "Tier2 Battery"));
        bridge.registerBoundMachine(items, item(TIER3_BATTERY, "Tier3 Battery"));
        bridge.registerBoundMachine(items, item(TREE_FELLER, "Tree Feller"));
        bridge.registerBoundMachine(items, item(WOODEN_FLUID_TANK, "Wooden Fluid Tank"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ALLOY_FURNACE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ARC_FURNACE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(AUTO_FARM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(AUTO_FISHER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(BIO_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(BLOCK_BREAKER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(CASTING_BASIN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(CONDUCTIVE_CABLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(COPPER_CABLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(CREATIVE_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(DIMENSIONAL_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ELECTRIC_FURNACE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ELECTRIC_LAMP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ENCHANTING_STATION, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ENERGY_RELAY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(FLUID_ACCUMULATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(FLUID_PIPE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(FLUID_PIPE_X2, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(GRINDER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(GROWTH_ACCELERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(HARDENED_FLUID_TANK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(ITEM_REFORMER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(LIGHTNING_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(MACHINE_OBSERVER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(MOB_GRINDER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(PRESSURIZED_FLUID_TANK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(QUARRY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(SOLAR_PANEL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(SPAWNER_CONTROLLER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(SPAWNER_MOVER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(STEAM_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(SUPER_CONDUCTIVE_CABLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(TELEPORTER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(THERMOELECTRIC_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(TIER1_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(TIER2_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(TIER3_BATTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(TREE_FELLER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(WOODEN_FLUID_TANK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TIER1_MACHINE_FRAME)));
    }

    public static int catalogSize() { return 39; }

    public static List<SlimefunItemId> allIds() {
        return List.of(
                ALLOY_FURNACE,
                ARC_FURNACE,
                AUTO_FARM,
                AUTO_FISHER,
                BIO_GENERATOR,
                BLOCK_BREAKER,
                CASTING_BASIN,
                CONDUCTIVE_CABLE,
                COPPER_CABLE,
                CREATIVE_BATTERY,
                DIMENSIONAL_GENERATOR,
                ELECTRIC_FURNACE,
                ELECTRIC_LAMP,
                ENCHANTING_STATION,
                ENERGY_RELAY,
                FLUID_ACCUMULATOR,
                FLUID_PIPE,
                FLUID_PIPE_X2,
                GRINDER,
                GROWTH_ACCELERATOR,
                HARDENED_FLUID_TANK,
                ITEM_REFORMER,
                LIGHTNING_GENERATOR,
                MACHINE_OBSERVER,
                MOB_GRINDER,
                PRESSURIZED_FLUID_TANK,
                QUARRY,
                SOLAR_PANEL,
                SPAWNER_CONTROLLER,
                SPAWNER_MOVER,
                STEAM_GENERATOR,
                SUPER_CONDUCTIVE_CABLE,
                TELEPORTER,
                THERMOELECTRIC_GENERATOR,
                TIER1_BATTERY,
                TIER2_BATTERY,
                TIER3_BATTERY,
                TREE_FELLER,
                WOODEN_FLUID_TANK
        );
    }

    private static SlimefunItemId id(String path) { return new SlimefunItemId(Mechanization.MOD_ID, path); }
    private static SlimefunItem item(SlimefunItemId id, String name) { return new SlimefunItem(id, name); }
}
