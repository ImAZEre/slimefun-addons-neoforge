package io.github.imazere.supreme.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Supreme machines deepen: first-slice fabricators kept; quarries/forges/generators/capacitors added.
 */
public final class Machines {
    public static final RecipeType CORE_FORGE_TYPE = new RecipeType(Supreme.MOD_ID, "core_forge");
    public static final RecipeType SUPREME_SMELTERY_TYPE = new RecipeType(Supreme.MOD_ID, "supreme_smeltery");

    public static final SlimefunItemId CORE_FORGE = id("core_forge");
    public static final SlimefunItemId SUPREME_SMELTERY = id("supreme_smeltery");
    public static final SlimefunItemId GEAR_FABRICATOR = id("gear_fabricator");
    public static final SlimefunItemId MOB_TECH_COLLECTOR_MACHINE = id("mob_tech_collector_machine");
    public static final SlimefunItemId BLEND_MACHINE = id("blend_machine");
    public static final SlimefunItemId CHECK_INVENTORY = id("check_inventory");
    public static final SlimefunItemId COAL_QUARRY = id("coal_quarry");
    public static final SlimefunItemId DIAMOND_QUARRY = id("diamond_quarry");
    public static final SlimefunItemId ELECTRIC_CRAFTER_I = id("electric_crafter_i");
    public static final SlimefunItemId ELECTRIC_CRAFTER_II = id("electric_crafter_ii");
    public static final SlimefunItemId ELECTRIC_CRAFTER_III = id("electric_crafter_iii");
    public static final SlimefunItemId FORGE_INGOT_I = id("forge_ingot_i");
    public static final SlimefunItemId FORGE_INGOT_II = id("forge_ingot_ii");
    public static final SlimefunItemId FORGE_INGOT_III = id("forge_ingot_iii");
    public static final SlimefunItemId FORGE_MAGICAL_I = id("forge_magical_i");
    public static final SlimefunItemId FORGE_MAGICAL_II = id("forge_magical_ii");
    public static final SlimefunItemId FORGE_MAGICAL_III = id("forge_magical_iii");
    public static final SlimefunItemId FOUNDRY_I = id("foundry_i");
    public static final SlimefunItemId FOUNDRY_II = id("foundry_ii");
    public static final SlimefunItemId FOUNDRY_III = id("foundry_iii");
    public static final SlimefunItemId GOLD_QUARRY = id("gold_quarry");
    public static final SlimefunItemId IRON_QUARRY = id("iron_quarry");
    public static final SlimefunItemId MAGIC_ALTAR_I = id("magic_altar_i");
    public static final SlimefunItemId MAGIC_ALTAR_II = id("magic_altar_ii");
    public static final SlimefunItemId MAGIC_ALTAR_III = id("magic_altar_iii");
    public static final SlimefunItemId MOB_COLLECTOR_MACHINE_I = id("mob_collector_machine_i");
    public static final SlimefunItemId MOB_COLLECTOR_MACHINE_II = id("mob_collector_machine_ii");
    public static final SlimefunItemId MOB_COLLECTOR_MACHINE_III = id("mob_collector_machine_iii");
    public static final SlimefunItemId MOB_TECH_COLLECTOR_MACHINE_II = id("mob_tech_collector_machine_ii");
    public static final SlimefunItemId MOB_TECH_COLLECTOR_MACHINE_III = id("mob_tech_collector_machine_iii");
    public static final SlimefunItemId STONE_QUARRY = id("stone_quarry");
    public static final SlimefunItemId SUPREME_NUGGETS_QUARRY = id("supreme_nuggets_quarry");
    public static final SlimefunItemId TECH_MUTATION_I = id("tech_mutation_i");
    public static final SlimefunItemId TECH_MUTATION_II = id("tech_mutation_ii");
    public static final SlimefunItemId TECH_MUTATION_III = id("tech_mutation_iii");
    public static final SlimefunItemId TECH_ROBOTIC = id("tech_robotic");
    public static final SlimefunItemId TECH_ROBOTIC_II = id("tech_robotic_ii");
    public static final SlimefunItemId TECH_ROBOTIC_III = id("tech_robotic_iii");
    public static final SlimefunItemId THORNIUM_QUARRY = id("thornium_quarry");
    public static final SlimefunItemId VIRTUAL_AQUARIUM_I = id("virtual_aquarium_i");
    public static final SlimefunItemId VIRTUAL_AQUARIUM_II = id("virtual_aquarium_ii");
    public static final SlimefunItemId VIRTUAL_AQUARIUM_III = id("virtual_aquarium_iii");
    public static final SlimefunItemId VIRTUAL_GARDEN_I = id("virtual_garden_i");
    public static final SlimefunItemId VIRTUAL_GARDEN_II = id("virtual_garden_ii");
    public static final SlimefunItemId VIRTUAL_GARDEN_III = id("virtual_garden_iii");
    public static final SlimefunItemId ADAMANTIUM_CAPACITOR = id("adamantium_capacitor");
    public static final SlimefunItemId AQUA_GENERATOR = id("aqua_generator");
    public static final SlimefunItemId AURUM_CAPACITOR = id("aurum_capacitor");
    public static final SlimefunItemId BASIC_AQUA_GENERATOR = id("basic_aqua_generator");
    public static final SlimefunItemId BASIC_IGNIS_GENERATOR = id("basic_ignis_generator");
    public static final SlimefunItemId BASIC_LUMIUM_GENERATOR = id("basic_lumium_generator");
    public static final SlimefunItemId BASIC_LUX_GENERATOR = id("basic_lux_generator");
    public static final SlimefunItemId BASIC_VENTUS_GENERATOR = id("basic_ventus_generator");
    public static final SlimefunItemId GENERATOR_MOB_ADVANCED = id("generator_mob_advanced");
    public static final SlimefunItemId GENERATOR_MOB_BASIC = id("generator_mob_basic");
    public static final SlimefunItemId GENERATOR_MOB_MEDIUM = id("generator_mob_medium");
    public static final SlimefunItemId IGNIS_GENERATOR = id("ignis_generator");
    public static final SlimefunItemId LUMIUM_GENERATOR = id("lumium_generator");
    public static final SlimefunItemId LUX_GENERATOR = id("lux_generator");
    public static final SlimefunItemId SUPREME_CAPACITOR = id("supreme_capacitor");
    public static final SlimefunItemId SUPREME_GENERATOR = id("supreme_generator");
    public static final SlimefunItemId TECH_GENERATOR = id("tech_generator");
    public static final SlimefunItemId THORNIUM_CAPACITOR = id("thornium_capacitor");
    public static final SlimefunItemId THORNIUM_GENERATOR = id("thornium_generator");
    public static final SlimefunItemId TITANIUM_CAPACITOR = id("titanium_capacitor");
    public static final SlimefunItemId VENTUS_GENERATOR = id("ventus_generator");

    private Machines() {}

    public static void registerTypes(RecipeRegistry recipes) {
        recipes.registerType(CORE_FORGE_TYPE);
        recipes.registerType(SUPREME_SMELTERY_TYPE);
    }

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {

        bridge.registerBoundMachine(items, item(CORE_FORGE, "Core Forge"));
        bridge.registerBoundMachine(items, item(SUPREME_SMELTERY, "Supreme Smeltery"));
        bridge.registerBoundMachine(items, item(GEAR_FABRICATOR, "Gear Fabricator"));
        bridge.registerBoundMachine(items, item(MOB_TECH_COLLECTOR_MACHINE, "Mob Tech Collector Machine"));
        bridge.registerBoundMachine(items, item(BLEND_MACHINE, "Blend Machine"));
        bridge.registerBoundMachine(items, item(CHECK_INVENTORY, "Check Inventory"));
        bridge.registerBoundMachine(items, item(COAL_QUARRY, "Coal Quarry"));
        bridge.registerBoundMachine(items, item(DIAMOND_QUARRY, "Diamond Quarry"));
        bridge.registerBoundMachine(items, item(ELECTRIC_CRAFTER_I, "Electric Crafter I"));
        bridge.registerBoundMachine(items, item(ELECTRIC_CRAFTER_II, "Electric Crafter Ii"));
        bridge.registerBoundMachine(items, item(ELECTRIC_CRAFTER_III, "Electric Crafter Iii"));
        bridge.registerBoundMachine(items, item(FORGE_INGOT_I, "Forge Ingot I"));
        bridge.registerBoundMachine(items, item(FORGE_INGOT_II, "Forge Ingot Ii"));
        bridge.registerBoundMachine(items, item(FORGE_INGOT_III, "Forge Ingot Iii"));
        bridge.registerBoundMachine(items, item(FORGE_MAGICAL_I, "Forge Magical I"));
        bridge.registerBoundMachine(items, item(FORGE_MAGICAL_II, "Forge Magical Ii"));
        bridge.registerBoundMachine(items, item(FORGE_MAGICAL_III, "Forge Magical Iii"));
        bridge.registerBoundMachine(items, item(FOUNDRY_I, "Foundry I"));
        bridge.registerBoundMachine(items, item(FOUNDRY_II, "Foundry Ii"));
        bridge.registerBoundMachine(items, item(FOUNDRY_III, "Foundry Iii"));
        bridge.registerBoundMachine(items, item(GOLD_QUARRY, "Gold Quarry"));
        bridge.registerBoundMachine(items, item(IRON_QUARRY, "Iron Quarry"));
        bridge.registerBoundMachine(items, item(MAGIC_ALTAR_I, "Magic Altar I"));
        bridge.registerBoundMachine(items, item(MAGIC_ALTAR_II, "Magic Altar Ii"));
        bridge.registerBoundMachine(items, item(MAGIC_ALTAR_III, "Magic Altar Iii"));
        bridge.registerBoundMachine(items, item(MOB_COLLECTOR_MACHINE_I, "Mob Collector Machine I"));
        bridge.registerBoundMachine(items, item(MOB_COLLECTOR_MACHINE_II, "Mob Collector Machine Ii"));
        bridge.registerBoundMachine(items, item(MOB_COLLECTOR_MACHINE_III, "Mob Collector Machine Iii"));
        bridge.registerBoundMachine(items, item(MOB_TECH_COLLECTOR_MACHINE_II, "Mob Tech Collector Machine Ii"));
        bridge.registerBoundMachine(items, item(MOB_TECH_COLLECTOR_MACHINE_III, "Mob Tech Collector Machine Iii"));
        bridge.registerBoundMachine(items, item(STONE_QUARRY, "Stone Quarry"));
        bridge.registerBoundMachine(items, item(SUPREME_NUGGETS_QUARRY, "Supreme Nuggets Quarry"));
        bridge.registerBoundMachine(items, item(TECH_MUTATION_I, "Tech Mutation I"));
        bridge.registerBoundMachine(items, item(TECH_MUTATION_II, "Tech Mutation Ii"));
        bridge.registerBoundMachine(items, item(TECH_MUTATION_III, "Tech Mutation Iii"));
        bridge.registerBoundMachine(items, item(TECH_ROBOTIC, "Tech Robotic"));
        bridge.registerBoundMachine(items, item(TECH_ROBOTIC_II, "Tech Robotic Ii"));
        bridge.registerBoundMachine(items, item(TECH_ROBOTIC_III, "Tech Robotic Iii"));
        bridge.registerBoundMachine(items, item(THORNIUM_QUARRY, "Thornium Quarry"));
        bridge.registerBoundMachine(items, item(VIRTUAL_AQUARIUM_I, "Virtual Aquarium I"));
        bridge.registerBoundMachine(items, item(VIRTUAL_AQUARIUM_II, "Virtual Aquarium Ii"));
        bridge.registerBoundMachine(items, item(VIRTUAL_AQUARIUM_III, "Virtual Aquarium Iii"));
        bridge.registerBoundMachine(items, item(VIRTUAL_GARDEN_I, "Virtual Garden I"));
        bridge.registerBoundMachine(items, item(VIRTUAL_GARDEN_II, "Virtual Garden Ii"));
        bridge.registerBoundMachine(items, item(VIRTUAL_GARDEN_III, "Virtual Garden Iii"));
        bridge.registerBoundMachine(items, item(ADAMANTIUM_CAPACITOR, "Adamantium Capacitor"));
        bridge.registerBoundMachine(items, item(AQUA_GENERATOR, "Aqua Generator"));
        bridge.registerBoundMachine(items, item(AURUM_CAPACITOR, "Aurum Capacitor"));
        bridge.registerBoundMachine(items, item(BASIC_AQUA_GENERATOR, "Basic Aqua Generator"));
        bridge.registerBoundMachine(items, item(BASIC_IGNIS_GENERATOR, "Basic Ignis Generator"));
        bridge.registerBoundMachine(items, item(BASIC_LUMIUM_GENERATOR, "Basic Lumium Generator"));
        bridge.registerBoundMachine(items, item(BASIC_LUX_GENERATOR, "Basic Lux Generator"));
        bridge.registerBoundMachine(items, item(BASIC_VENTUS_GENERATOR, "Basic Ventus Generator"));
        bridge.registerBoundMachine(items, item(GENERATOR_MOB_ADVANCED, "Generator Mob Advanced"));
        bridge.registerBoundMachine(items, item(GENERATOR_MOB_BASIC, "Generator Mob Basic"));
        bridge.registerBoundMachine(items, item(GENERATOR_MOB_MEDIUM, "Generator Mob Medium"));
        bridge.registerBoundMachine(items, item(IGNIS_GENERATOR, "Ignis Generator"));
        bridge.registerBoundMachine(items, item(LUMIUM_GENERATOR, "Lumium Generator"));
        bridge.registerBoundMachine(items, item(LUX_GENERATOR, "Lux Generator"));
        bridge.registerBoundMachine(items, item(SUPREME_CAPACITOR, "Supreme Capacitor"));
        bridge.registerBoundMachine(items, item(SUPREME_GENERATOR, "Supreme Generator"));
        bridge.registerBoundMachine(items, item(TECH_GENERATOR, "Tech Generator"));
        bridge.registerBoundMachine(items, item(THORNIUM_CAPACITOR, "Thornium Capacitor"));
        bridge.registerBoundMachine(items, item(THORNIUM_GENERATOR, "Thornium Generator"));
        bridge.registerBoundMachine(items, item(TITANIUM_CAPACITOR, "Titanium Capacitor"));
        bridge.registerBoundMachine(items, item(VENTUS_GENERATOR, "Ventus Generator"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(CORE_FORGE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ALLOY_PLATE, Materials.CORE_OF_LIFE)));
        recipes.register(new SlimefunRecipe(SUPREME_SMELTERY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.TITANIUM_ALLOY, Materials.SUPREME_NUGGET)));
        recipes.register(new SlimefunRecipe(GEAR_FABRICATOR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(Materials.ALLOY_PLATE, Materials.REFINED_CORE)));

        recipes.register(new SlimefunRecipe(MOB_TECH_COLLECTOR_MACHINE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BLEND_MACHINE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CHECK_INVENTORY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(COAL_QUARRY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DIAMOND_QUARRY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ELECTRIC_CRAFTER_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ELECTRIC_CRAFTER_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ELECTRIC_CRAFTER_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FORGE_INGOT_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FORGE_INGOT_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FORGE_INGOT_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FORGE_MAGICAL_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FORGE_MAGICAL_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FORGE_MAGICAL_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FOUNDRY_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FOUNDRY_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(FOUNDRY_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GOLD_QUARRY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(IRON_QUARRY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MAGIC_ALTAR_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MAGIC_ALTAR_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MAGIC_ALTAR_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MOB_COLLECTOR_MACHINE_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MOB_COLLECTOR_MACHINE_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MOB_COLLECTOR_MACHINE_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MOB_TECH_COLLECTOR_MACHINE_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MOB_TECH_COLLECTOR_MACHINE_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(STONE_QUARRY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SUPREME_NUGGETS_QUARRY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TECH_MUTATION_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TECH_MUTATION_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TECH_MUTATION_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TECH_ROBOTIC, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TECH_ROBOTIC_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TECH_ROBOTIC_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_QUARRY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VIRTUAL_AQUARIUM_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VIRTUAL_AQUARIUM_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VIRTUAL_AQUARIUM_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VIRTUAL_GARDEN_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VIRTUAL_GARDEN_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VIRTUAL_GARDEN_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ADAMANTIUM_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AQUA_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AURUM_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BASIC_AQUA_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BASIC_IGNIS_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BASIC_LUMIUM_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BASIC_LUX_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BASIC_VENTUS_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GENERATOR_MOB_ADVANCED, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GENERATOR_MOB_BASIC, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(GENERATOR_MOB_MEDIUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(IGNIS_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LUMIUM_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(LUX_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SUPREME_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SUPREME_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TECH_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TITANIUM_CAPACITOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(VENTUS_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
