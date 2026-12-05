package io.github.imazere.mechanization.items;

import java.util.Collections;
import java.util.List;

import io.github.imazere.mechanization.Mechanization;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** Full Mechanization base materials catalog (upstream ICY105/Mechanization loot_table/base). */
public final class Materials {
    public static final SlimefunItemId AMETHYST_GEAR = id("amethyst_gear");
    public static final SlimefunItemId AMETHYST_PLATE = id("amethyst_plate");
    public static final SlimefunItemId AMETHYST_ROD = id("amethyst_rod");
    public static final SlimefunItemId COAL_GEAR = id("coal_gear");
    public static final SlimefunItemId COAL_PLATE = id("coal_plate");
    public static final SlimefunItemId COAL_ROD = id("coal_rod");
    public static final SlimefunItemId CONDUCTIVE_GEAR = id("conductive_gear");
    public static final SlimefunItemId CONDUCTIVE_INGOT = id("conductive_ingot");
    public static final SlimefunItemId CONDUCTIVE_NUGGET = id("conductive_nugget");
    public static final SlimefunItemId CONDUCTIVE_PLATE = id("conductive_plate");
    public static final SlimefunItemId CONDUCTIVE_RAW = id("conductive_raw");
    public static final SlimefunItemId CONDUCTIVE_ROD = id("conductive_rod");
    public static final SlimefunItemId COPPER_GEAR = id("copper_gear");
    public static final SlimefunItemId COPPER_PLATE = id("copper_plate");
    public static final SlimefunItemId COPPER_ROD = id("copper_rod");
    public static final SlimefunItemId CRYSTAL_COMPOSITE = id("crystal_composite");
    public static final SlimefunItemId CRYSTAL_COMPOSITE_GEAR = id("crystal_composite_gear");
    public static final SlimefunItemId CRYSTAL_COMPOSITE_PLATE = id("crystal_composite_plate");
    public static final SlimefunItemId CRYSTAL_COMPOSITE_ROD = id("crystal_composite_rod");
    public static final SlimefunItemId DIAMOND_GEAR = id("diamond_gear");
    public static final SlimefunItemId DIAMOND_PLATE = id("diamond_plate");
    public static final SlimefunItemId DIAMOND_ROD = id("diamond_rod");
    public static final SlimefunItemId EMERALD_GEAR = id("emerald_gear");
    public static final SlimefunItemId EMERALD_PLATE = id("emerald_plate");
    public static final SlimefunItemId EMERALD_ROD = id("emerald_rod");
    public static final SlimefunItemId ENDER_ALLOY_GEAR = id("ender_alloy_gear");
    public static final SlimefunItemId ENDER_ALLOY_INGOT = id("ender_alloy_ingot");
    public static final SlimefunItemId ENDER_ALLOY_NUGGET = id("ender_alloy_nugget");
    public static final SlimefunItemId ENDER_ALLOY_PLATE = id("ender_alloy_plate");
    public static final SlimefunItemId ENDER_ALLOY_RAW = id("ender_alloy_raw");
    public static final SlimefunItemId ENDER_ALLOY_ROD = id("ender_alloy_rod");
    public static final SlimefunItemId ENDER_UPGRADE = id("ender_upgrade");
    public static final SlimefunItemId EXPERIENCE_GEAR = id("experience_gear");
    public static final SlimefunItemId EXPERIENCE_PLATE = id("experience_plate");
    public static final SlimefunItemId EXPERIENCE_ROD = id("experience_rod");
    public static final SlimefunItemId VIAL_OF_BEETROOT_SOUP = id("vial_of_beetroot_soup");
    public static final SlimefunItemId VIAL_OF_EXPERIENCE = id("vial_of_experience");
    public static final SlimefunItemId VIAL_OF_HONEY = id("vial_of_honey");
    public static final SlimefunItemId VIAL_OF_LAVA = id("vial_of_lava");
    public static final SlimefunItemId VIAL_OF_MILK = id("vial_of_milk");
    public static final SlimefunItemId VIAL_OF_MOLTEN_AMETHYST = id("vial_of_molten_amethyst");
    public static final SlimefunItemId VIAL_OF_MOLTEN_COAL = id("vial_of_molten_coal");
    public static final SlimefunItemId VIAL_OF_MOLTEN_CONDUCTIVE_ALLOY = id("vial_of_molten_conductive_alloy");
    public static final SlimefunItemId VIAL_OF_MOLTEN_COPPER = id("vial_of_molten_copper");
    public static final SlimefunItemId VIAL_OF_MOLTEN_CRYSTAL_COMPOSITE = id("vial_of_molten_crystal_composite");
    public static final SlimefunItemId VIAL_OF_MOLTEN_DIAMOND = id("vial_of_molten_diamond");
    public static final SlimefunItemId VIAL_OF_MOLTEN_EMERALD = id("vial_of_molten_emerald");
    public static final SlimefunItemId VIAL_OF_MOLTEN_ENDER_ALLOY = id("vial_of_molten_ender_alloy");
    public static final SlimefunItemId VIAL_OF_MOLTEN_GLOWSTONE = id("vial_of_molten_glowstone");
    public static final SlimefunItemId VIAL_OF_MOLTEN_GOLD = id("vial_of_molten_gold");
    public static final SlimefunItemId VIAL_OF_MOLTEN_IRON = id("vial_of_molten_iron");
    public static final SlimefunItemId VIAL_OF_MOLTEN_LAPIS_LAZULI = id("vial_of_molten_lapis_lazuli");
    public static final SlimefunItemId VIAL_OF_MOLTEN_NETHER_ALLOY = id("vial_of_molten_nether_alloy");
    public static final SlimefunItemId VIAL_OF_MOLTEN_NETHERITE = id("vial_of_molten_netherite");
    public static final SlimefunItemId VIAL_OF_MOLTEN_PLUTONIUM = id("vial_of_molten_plutonium");
    public static final SlimefunItemId VIAL_OF_MOLTEN_QUARTZ = id("vial_of_molten_quartz");
    public static final SlimefunItemId VIAL_OF_MOLTEN_REDSTONE = id("vial_of_molten_redstone");
    public static final SlimefunItemId VIAL_OF_MOLTEN_REINFORCED_STRUCTURAL_ALLOY = id("vial_of_molten_reinforced_structural_alloy");
    public static final SlimefunItemId VIAL_OF_MOLTEN_STEEL = id("vial_of_molten_steel");
    public static final SlimefunItemId VIAL_OF_MOLTEN_STRUCTURAL_ALLOY = id("vial_of_molten_structural_alloy");
    public static final SlimefunItemId VIAL_OF_MOLTEN_SUPER_CONDUCTIVE_ALLOY = id("vial_of_molten_super_conductive_alloy");
    public static final SlimefunItemId VIAL_OF_MOLTEN_TIN = id("vial_of_molten_tin");
    public static final SlimefunItemId VIAL_OF_MOLTEN_TITANIUM = id("vial_of_molten_titanium");
    public static final SlimefunItemId VIAL_OF_MOLTEN_TITANIUM_STEEL = id("vial_of_molten_titanium_steel");
    public static final SlimefunItemId VIAL_OF_MOLTEN_URANIUM = id("vial_of_molten_uranium");
    public static final SlimefunItemId VIAL_OF_MUSHROOM_STEW = id("vial_of_mushroom_stew");
    public static final SlimefunItemId VIAL_OF_POWDER_SNOW = id("vial_of_powder_snow");
    public static final SlimefunItemId VIAL_OF_RABBIT_STEW = id("vial_of_rabbit_stew");
    public static final SlimefunItemId VIAL_OF_STEAM = id("vial_of_steam");
    public static final SlimefunItemId VIAL_OF_WATER = id("vial_of_water");
    public static final SlimefunItemId GLOWSTONE_GEAR = id("glowstone_gear");
    public static final SlimefunItemId GLOWSTONE_PLATE = id("glowstone_plate");
    public static final SlimefunItemId GLOWSTONE_ROD = id("glowstone_rod");
    public static final SlimefunItemId GOLD_GEAR = id("gold_gear");
    public static final SlimefunItemId GOLD_PLATE = id("gold_plate");
    public static final SlimefunItemId GOLD_ROD = id("gold_rod");
    public static final SlimefunItemId GPS = id("gps");
    public static final SlimefunItemId IRON_GEAR = id("iron_gear");
    public static final SlimefunItemId IRON_PLATE = id("iron_plate");
    public static final SlimefunItemId IRON_ROD = id("iron_rod");
    public static final SlimefunItemId LAPIS_GEAR = id("lapis_gear");
    public static final SlimefunItemId LAPIS_PLATE = id("lapis_plate");
    public static final SlimefunItemId LAPIS_ROD = id("lapis_rod");
    public static final SlimefunItemId MACHINE_CRAFTING_TABLE = id("machine_crafting_table");
    public static final SlimefunItemId MACHINE_UPGRADE = id("machine_upgrade");
    public static final SlimefunItemId MUFFLER_UPGRADE = id("muffler_upgrade");
    public static final SlimefunItemId MULTIMETER = id("multimeter");
    public static final SlimefunItemId NETHER_ALLOY_GEAR = id("nether_alloy_gear");
    public static final SlimefunItemId NETHER_ALLOY_INGOT = id("nether_alloy_ingot");
    public static final SlimefunItemId NETHER_ALLOY_NUGGET = id("nether_alloy_nugget");
    public static final SlimefunItemId NETHER_ALLOY_PLATE = id("nether_alloy_plate");
    public static final SlimefunItemId NETHER_ALLOY_RAW = id("nether_alloy_raw");
    public static final SlimefunItemId NETHER_ALLOY_ROD = id("nether_alloy_rod");
    public static final SlimefunItemId NETHER_UPGRADE = id("nether_upgrade");
    public static final SlimefunItemId NETHERITE_GEAR = id("netherite_gear");
    public static final SlimefunItemId NETHERITE_PLATE = id("netherite_plate");
    public static final SlimefunItemId NETHERITE_ROD = id("netherite_rod");
    public static final SlimefunItemId OBSIDIAN_GEAR = id("obsidian_gear");
    public static final SlimefunItemId OBSIDIAN_PLATE = id("obsidian_plate");
    public static final SlimefunItemId OBSIDIAN_ROD = id("obsidian_rod");
    public static final SlimefunItemId PIPE_WRENCH = id("pipe_wrench");
    public static final SlimefunItemId PLUTONIUM_GEAR = id("plutonium_gear");
    public static final SlimefunItemId PLUTONIUM_INGOT = id("plutonium_ingot");
    public static final SlimefunItemId PLUTONIUM_NUGGET = id("plutonium_nugget");
    public static final SlimefunItemId PLUTONIUM_PLATE = id("plutonium_plate");
    public static final SlimefunItemId PLUTONIUM_RAW = id("plutonium_raw");
    public static final SlimefunItemId PLUTONIUM_ROD = id("plutonium_rod");
    public static final SlimefunItemId QUARTZ_GEAR = id("quartz_gear");
    public static final SlimefunItemId QUARTZ_PLATE = id("quartz_plate");
    public static final SlimefunItemId QUARTZ_ROD = id("quartz_rod");
    public static final SlimefunItemId REDSTONE_GEAR = id("redstone_gear");
    public static final SlimefunItemId REDSTONE_PLATE = id("redstone_plate");
    public static final SlimefunItemId REDSTONE_ROD = id("redstone_rod");
    public static final SlimefunItemId REINFORCED_STRUCTURAL_GEAR = id("reinforced_structural_gear");
    public static final SlimefunItemId REINFORCED_STRUCTURAL_INGOT = id("reinforced_structural_ingot");
    public static final SlimefunItemId REINFORCED_STRUCTURAL_NUGGET = id("reinforced_structural_nugget");
    public static final SlimefunItemId REINFORCED_STRUCTURAL_PLATE = id("reinforced_structural_plate");
    public static final SlimefunItemId REINFORCED_STRUCTURAL_RAW = id("reinforced_structural_raw");
    public static final SlimefunItemId REINFORCED_STRUCTURAL_ROD = id("reinforced_structural_rod");
    public static final SlimefunItemId STEEL_GEAR = id("steel_gear");
    public static final SlimefunItemId STEEL_INGOT = id("steel_ingot");
    public static final SlimefunItemId STEEL_NUGGET = id("steel_nugget");
    public static final SlimefunItemId STEEL_PLATE = id("steel_plate");
    public static final SlimefunItemId STEEL_RAW = id("steel_raw");
    public static final SlimefunItemId STEEL_ROD = id("steel_rod");
    public static final SlimefunItemId STRUCTURAL_GEAR = id("structural_gear");
    public static final SlimefunItemId STRUCTURAL_INGOT = id("structural_ingot");
    public static final SlimefunItemId STRUCTURAL_NUGGET = id("structural_nugget");
    public static final SlimefunItemId STRUCTURAL_PLATE = id("structural_plate");
    public static final SlimefunItemId STRUCTURAL_RAW = id("structural_raw");
    public static final SlimefunItemId STRUCTURAL_ROD = id("structural_rod");
    public static final SlimefunItemId SUPER_CONDUCTIVE_GEAR = id("super_conductive_gear");
    public static final SlimefunItemId SUPER_CONDUCTIVE_INGOT = id("super_conductive_ingot");
    public static final SlimefunItemId SUPER_CONDUCTIVE_NUGGET = id("super_conductive_nugget");
    public static final SlimefunItemId SUPER_CONDUCTIVE_PLATE = id("super_conductive_plate");
    public static final SlimefunItemId SUPER_CONDUCTIVE_RAW = id("super_conductive_raw");
    public static final SlimefunItemId SUPER_CONDUCTIVE_ROD = id("super_conductive_rod");
    public static final SlimefunItemId TIER1_MACHINE_FRAME = id("tier1_machine_frame");
    public static final SlimefunItemId TIER2_MACHINE_FRAME = id("tier2_machine_frame");
    public static final SlimefunItemId TIER3_MACHINE_FRAME = id("tier3_machine_frame");
    public static final SlimefunItemId TIN_GEAR = id("tin_gear");
    public static final SlimefunItemId TIN_INGOT = id("tin_ingot");
    public static final SlimefunItemId TIN_NUGGET = id("tin_nugget");
    public static final SlimefunItemId TIN_PLATE = id("tin_plate");
    public static final SlimefunItemId TIN_RAW = id("tin_raw");
    public static final SlimefunItemId TIN_ROD = id("tin_rod");
    public static final SlimefunItemId TITANIUM_GEAR = id("titanium_gear");
    public static final SlimefunItemId TITANIUM_INGOT = id("titanium_ingot");
    public static final SlimefunItemId TITANIUM_NUGGET = id("titanium_nugget");
    public static final SlimefunItemId TITANIUM_PLATE = id("titanium_plate");
    public static final SlimefunItemId TITANIUM_RAW = id("titanium_raw");
    public static final SlimefunItemId TITANIUM_ROD = id("titanium_rod");
    public static final SlimefunItemId TITANIUM_STEEL_GEAR = id("titanium_steel_gear");
    public static final SlimefunItemId TITANIUM_STEEL_INGOT = id("titanium_steel_ingot");
    public static final SlimefunItemId TITANIUM_STEEL_NUGGET = id("titanium_steel_nugget");
    public static final SlimefunItemId TITANIUM_STEEL_PLATE = id("titanium_steel_plate");
    public static final SlimefunItemId TITANIUM_STEEL_RAW = id("titanium_steel_raw");
    public static final SlimefunItemId TITANIUM_STEEL_ROD = id("titanium_steel_rod");
    public static final SlimefunItemId URANIUM_GEAR = id("uranium_gear");
    public static final SlimefunItemId URANIUM_INGOT = id("uranium_ingot");
    public static final SlimefunItemId URANIUM_NUGGET = id("uranium_nugget");
    public static final SlimefunItemId URANIUM_PLATE = id("uranium_plate");
    public static final SlimefunItemId URANIUM_RAW = id("uranium_raw");
    public static final SlimefunItemId URANIUM_ROD = id("uranium_rod");
    public static final SlimefunItemId VIAL = id("vial");
    public static final SlimefunItemId WRENCH = id("wrench");
    public static final SlimefunItemId CONDUCTIVE_BLOCK = id("conductive_block");
    public static final SlimefunItemId CONDUCTIVE_RAW_BLOCK = id("conductive_raw_block");
    public static final SlimefunItemId CRYSTAL_COMPOSITE_BLOCK = id("crystal_composite_block");
    public static final SlimefunItemId ENDER_ALLOY_BLOCK = id("ender_alloy_block");
    public static final SlimefunItemId ENDER_ALLOY_RAW_BLOCK = id("ender_alloy_raw_block");
    public static final SlimefunItemId NETHER_ALLOY_BLOCK = id("nether_alloy_block");
    public static final SlimefunItemId NETHER_ALLOY_RAW_BLOCK = id("nether_alloy_raw_block");
    public static final SlimefunItemId PLUTONIUM_BLOCK = id("plutonium_block");
    public static final SlimefunItemId PLUTONIUM_RAW_BLOCK = id("plutonium_raw_block");
    public static final SlimefunItemId REINFORCED_STRUCTURAL_BLOCK = id("reinforced_structural_block");
    public static final SlimefunItemId REINFORCED_STRUCTURAL_RAW_BLOCK = id("reinforced_structural_raw_block");
    public static final SlimefunItemId STEEL_BLOCK = id("steel_block");
    public static final SlimefunItemId STEEL_RAW_BLOCK = id("steel_raw_block");
    public static final SlimefunItemId STRUCTURAL_BLOCK = id("structural_block");
    public static final SlimefunItemId STRUCTURAL_RAW_BLOCK = id("structural_raw_block");
    public static final SlimefunItemId SUPER_CONDUCTIVE_BLOCK = id("super_conductive_block");
    public static final SlimefunItemId SUPER_CONDUCTIVE_RAW_BLOCK = id("super_conductive_raw_block");
    public static final SlimefunItemId TIN_BLOCK = id("tin_block");
    public static final SlimefunItemId TIN_ORE = id("tin_ore");
    public static final SlimefunItemId TIN_ORE_DEEPSLATE = id("tin_ore_deepslate");
    public static final SlimefunItemId TIN_RAW_BLOCK = id("tin_raw_block");
    public static final SlimefunItemId TITANIUM_BLOCK = id("titanium_block");
    public static final SlimefunItemId TITANIUM_ORE = id("titanium_ore");
    public static final SlimefunItemId TITANIUM_ORE_DEEPSLATE = id("titanium_ore_deepslate");
    public static final SlimefunItemId TITANIUM_RAW_BLOCK = id("titanium_raw_block");
    public static final SlimefunItemId TITANIUM_STEEL_BLOCK = id("titanium_steel_block");
    public static final SlimefunItemId TITANIUM_STEEL_RAW_BLOCK = id("titanium_steel_raw_block");
    public static final SlimefunItemId URANIUM_BLOCK = id("uranium_block");
    public static final SlimefunItemId URANIUM_ORE = id("uranium_ore");
    public static final SlimefunItemId URANIUM_ORE_DEEPSLATE = id("uranium_ore_deepslate");
    public static final SlimefunItemId URANIUM_RAW_BLOCK = id("uranium_raw_block");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(AMETHYST_GEAR, "Amethyst Gear"));
        bridge.registerBoundItem(items, item(AMETHYST_PLATE, "Amethyst Plate"));
        bridge.registerBoundItem(items, item(AMETHYST_ROD, "Amethyst Rod"));
        bridge.registerBoundItem(items, item(COAL_GEAR, "Coal Gear"));
        bridge.registerBoundItem(items, item(COAL_PLATE, "Coal Plate"));
        bridge.registerBoundItem(items, item(COAL_ROD, "Coal Rod"));
        bridge.registerBoundItem(items, item(CONDUCTIVE_GEAR, "Conductive Gear"));
        bridge.registerBoundItem(items, item(CONDUCTIVE_INGOT, "Conductive Ingot"));
        bridge.registerBoundItem(items, item(CONDUCTIVE_NUGGET, "Conductive Nugget"));
        bridge.registerBoundItem(items, item(CONDUCTIVE_PLATE, "Conductive Plate"));
        bridge.registerBoundItem(items, item(CONDUCTIVE_RAW, "Conductive Raw"));
        bridge.registerBoundItem(items, item(CONDUCTIVE_ROD, "Conductive Rod"));
        bridge.registerBoundItem(items, item(COPPER_GEAR, "Copper Gear"));
        bridge.registerBoundItem(items, item(COPPER_PLATE, "Copper Plate"));
        bridge.registerBoundItem(items, item(COPPER_ROD, "Copper Rod"));
        bridge.registerBoundItem(items, item(CRYSTAL_COMPOSITE, "Crystal Composite"));
        bridge.registerBoundItem(items, item(CRYSTAL_COMPOSITE_GEAR, "Crystal Composite Gear"));
        bridge.registerBoundItem(items, item(CRYSTAL_COMPOSITE_PLATE, "Crystal Composite Plate"));
        bridge.registerBoundItem(items, item(CRYSTAL_COMPOSITE_ROD, "Crystal Composite Rod"));
        bridge.registerBoundItem(items, item(DIAMOND_GEAR, "Diamond Gear"));
        bridge.registerBoundItem(items, item(DIAMOND_PLATE, "Diamond Plate"));
        bridge.registerBoundItem(items, item(DIAMOND_ROD, "Diamond Rod"));
        bridge.registerBoundItem(items, item(EMERALD_GEAR, "Emerald Gear"));
        bridge.registerBoundItem(items, item(EMERALD_PLATE, "Emerald Plate"));
        bridge.registerBoundItem(items, item(EMERALD_ROD, "Emerald Rod"));
        bridge.registerBoundItem(items, item(ENDER_ALLOY_GEAR, "Ender Alloy Gear"));
        bridge.registerBoundItem(items, item(ENDER_ALLOY_INGOT, "Ender Alloy Ingot"));
        bridge.registerBoundItem(items, item(ENDER_ALLOY_NUGGET, "Ender Alloy Nugget"));
        bridge.registerBoundItem(items, item(ENDER_ALLOY_PLATE, "Ender Alloy Plate"));
        bridge.registerBoundItem(items, item(ENDER_ALLOY_RAW, "Ender Alloy Raw"));
        bridge.registerBoundItem(items, item(ENDER_ALLOY_ROD, "Ender Alloy Rod"));
        bridge.registerBoundItem(items, item(ENDER_UPGRADE, "Ender Upgrade"));
        bridge.registerBoundItem(items, item(EXPERIENCE_GEAR, "Experience Gear"));
        bridge.registerBoundItem(items, item(EXPERIENCE_PLATE, "Experience Plate"));
        bridge.registerBoundItem(items, item(EXPERIENCE_ROD, "Experience Rod"));
        bridge.registerBoundItem(items, item(VIAL_OF_BEETROOT_SOUP, "Vial Of Beetroot Soup"));
        bridge.registerBoundItem(items, item(VIAL_OF_EXPERIENCE, "Vial Of Experience"));
        bridge.registerBoundItem(items, item(VIAL_OF_HONEY, "Vial Of Honey"));
        bridge.registerBoundItem(items, item(VIAL_OF_LAVA, "Vial Of Lava"));
        bridge.registerBoundItem(items, item(VIAL_OF_MILK, "Vial Of Milk"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_AMETHYST, "Vial Of Molten Amethyst"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_COAL, "Vial Of Molten Coal"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_CONDUCTIVE_ALLOY, "Vial Of Molten Conductive Alloy"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_COPPER, "Vial Of Molten Copper"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_CRYSTAL_COMPOSITE, "Vial Of Molten Crystal Composite"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_DIAMOND, "Vial Of Molten Diamond"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_EMERALD, "Vial Of Molten Emerald"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_ENDER_ALLOY, "Vial Of Molten Ender Alloy"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_GLOWSTONE, "Vial Of Molten Glowstone"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_GOLD, "Vial Of Molten Gold"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_IRON, "Vial Of Molten Iron"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_LAPIS_LAZULI, "Vial Of Molten Lapis Lazuli"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_NETHER_ALLOY, "Vial Of Molten Nether Alloy"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_NETHERITE, "Vial Of Molten Netherite"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_PLUTONIUM, "Vial Of Molten Plutonium"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_QUARTZ, "Vial Of Molten Quartz"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_REDSTONE, "Vial Of Molten Redstone"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_REINFORCED_STRUCTURAL_ALLOY, "Vial Of Molten Reinforced Structural Alloy"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_STEEL, "Vial Of Molten Steel"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_STRUCTURAL_ALLOY, "Vial Of Molten Structural Alloy"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_SUPER_CONDUCTIVE_ALLOY, "Vial Of Molten Super Conductive Alloy"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_TIN, "Vial Of Molten Tin"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_TITANIUM, "Vial Of Molten Titanium"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_TITANIUM_STEEL, "Vial Of Molten Titanium Steel"));
        bridge.registerBoundItem(items, item(VIAL_OF_MOLTEN_URANIUM, "Vial Of Molten Uranium"));
        bridge.registerBoundItem(items, item(VIAL_OF_MUSHROOM_STEW, "Vial Of Mushroom Stew"));
        bridge.registerBoundItem(items, item(VIAL_OF_POWDER_SNOW, "Vial Of Powder Snow"));
        bridge.registerBoundItem(items, item(VIAL_OF_RABBIT_STEW, "Vial Of Rabbit Stew"));
        bridge.registerBoundItem(items, item(VIAL_OF_STEAM, "Vial Of Steam"));
        bridge.registerBoundItem(items, item(VIAL_OF_WATER, "Vial Of Water"));
        bridge.registerBoundItem(items, item(GLOWSTONE_GEAR, "Glowstone Gear"));
        bridge.registerBoundItem(items, item(GLOWSTONE_PLATE, "Glowstone Plate"));
        bridge.registerBoundItem(items, item(GLOWSTONE_ROD, "Glowstone Rod"));
        bridge.registerBoundItem(items, item(GOLD_GEAR, "Gold Gear"));
        bridge.registerBoundItem(items, item(GOLD_PLATE, "Gold Plate"));
        bridge.registerBoundItem(items, item(GOLD_ROD, "Gold Rod"));
        bridge.registerBoundItem(items, item(GPS, "GPS"));
        bridge.registerBoundItem(items, item(IRON_GEAR, "Iron Gear"));
        bridge.registerBoundItem(items, item(IRON_PLATE, "Iron Plate"));
        bridge.registerBoundItem(items, item(IRON_ROD, "Iron Rod"));
        bridge.registerBoundItem(items, item(LAPIS_GEAR, "Lapis Gear"));
        bridge.registerBoundItem(items, item(LAPIS_PLATE, "Lapis Plate"));
        bridge.registerBoundItem(items, item(LAPIS_ROD, "Lapis Rod"));
        bridge.registerBoundItem(items, item(MACHINE_CRAFTING_TABLE, "Machine Crafting Table"));
        bridge.registerBoundItem(items, item(MACHINE_UPGRADE, "Machine Upgrade"));
        bridge.registerBoundItem(items, item(MUFFLER_UPGRADE, "Muffler Upgrade"));
        bridge.registerBoundItem(items, item(MULTIMETER, "Multimeter"));
        bridge.registerBoundItem(items, item(NETHER_ALLOY_GEAR, "Nether Alloy Gear"));
        bridge.registerBoundItem(items, item(NETHER_ALLOY_INGOT, "Nether Alloy Ingot"));
        bridge.registerBoundItem(items, item(NETHER_ALLOY_NUGGET, "Nether Alloy Nugget"));
        bridge.registerBoundItem(items, item(NETHER_ALLOY_PLATE, "Nether Alloy Plate"));
        bridge.registerBoundItem(items, item(NETHER_ALLOY_RAW, "Nether Alloy Raw"));
        bridge.registerBoundItem(items, item(NETHER_ALLOY_ROD, "Nether Alloy Rod"));
        bridge.registerBoundItem(items, item(NETHER_UPGRADE, "Nether Upgrade"));
        bridge.registerBoundItem(items, item(NETHERITE_GEAR, "Netherite Gear"));
        bridge.registerBoundItem(items, item(NETHERITE_PLATE, "Netherite Plate"));
        bridge.registerBoundItem(items, item(NETHERITE_ROD, "Netherite Rod"));
        bridge.registerBoundItem(items, item(OBSIDIAN_GEAR, "Obsidian Gear"));
        bridge.registerBoundItem(items, item(OBSIDIAN_PLATE, "Obsidian Plate"));
        bridge.registerBoundItem(items, item(OBSIDIAN_ROD, "Obsidian Rod"));
        bridge.registerBoundItem(items, item(PIPE_WRENCH, "Pipe Wrench"));
        bridge.registerBoundItem(items, item(PLUTONIUM_GEAR, "Plutonium Gear"));
        bridge.registerBoundItem(items, item(PLUTONIUM_INGOT, "Plutonium Ingot"));
        bridge.registerBoundItem(items, item(PLUTONIUM_NUGGET, "Plutonium Nugget"));
        bridge.registerBoundItem(items, item(PLUTONIUM_PLATE, "Plutonium Plate"));
        bridge.registerBoundItem(items, item(PLUTONIUM_RAW, "Plutonium Raw"));
        bridge.registerBoundItem(items, item(PLUTONIUM_ROD, "Plutonium Rod"));
        bridge.registerBoundItem(items, item(QUARTZ_GEAR, "Quartz Gear"));
        bridge.registerBoundItem(items, item(QUARTZ_PLATE, "Quartz Plate"));
        bridge.registerBoundItem(items, item(QUARTZ_ROD, "Quartz Rod"));
        bridge.registerBoundItem(items, item(REDSTONE_GEAR, "Redstone Gear"));
        bridge.registerBoundItem(items, item(REDSTONE_PLATE, "Redstone Plate"));
        bridge.registerBoundItem(items, item(REDSTONE_ROD, "Redstone Rod"));
        bridge.registerBoundItem(items, item(REINFORCED_STRUCTURAL_GEAR, "Reinforced Structural Gear"));
        bridge.registerBoundItem(items, item(REINFORCED_STRUCTURAL_INGOT, "Reinforced Structural Ingot"));
        bridge.registerBoundItem(items, item(REINFORCED_STRUCTURAL_NUGGET, "Reinforced Structural Nugget"));
        bridge.registerBoundItem(items, item(REINFORCED_STRUCTURAL_PLATE, "Reinforced Structural Plate"));
        bridge.registerBoundItem(items, item(REINFORCED_STRUCTURAL_RAW, "Reinforced Structural Raw"));
        bridge.registerBoundItem(items, item(REINFORCED_STRUCTURAL_ROD, "Reinforced Structural Rod"));
        bridge.registerBoundItem(items, item(STEEL_GEAR, "Steel Gear"));
        bridge.registerBoundItem(items, item(STEEL_INGOT, "Steel Ingot"));
        bridge.registerBoundItem(items, item(STEEL_NUGGET, "Steel Nugget"));
        bridge.registerBoundItem(items, item(STEEL_PLATE, "Steel Plate"));
        bridge.registerBoundItem(items, item(STEEL_RAW, "Steel Raw"));
        bridge.registerBoundItem(items, item(STEEL_ROD, "Steel Rod"));
        bridge.registerBoundItem(items, item(STRUCTURAL_GEAR, "Structural Gear"));
        bridge.registerBoundItem(items, item(STRUCTURAL_INGOT, "Structural Ingot"));
        bridge.registerBoundItem(items, item(STRUCTURAL_NUGGET, "Structural Nugget"));
        bridge.registerBoundItem(items, item(STRUCTURAL_PLATE, "Structural Plate"));
        bridge.registerBoundItem(items, item(STRUCTURAL_RAW, "Structural Raw"));
        bridge.registerBoundItem(items, item(STRUCTURAL_ROD, "Structural Rod"));
        bridge.registerBoundItem(items, item(SUPER_CONDUCTIVE_GEAR, "Super Conductive Gear"));
        bridge.registerBoundItem(items, item(SUPER_CONDUCTIVE_INGOT, "Super Conductive Ingot"));
        bridge.registerBoundItem(items, item(SUPER_CONDUCTIVE_NUGGET, "Super Conductive Nugget"));
        bridge.registerBoundItem(items, item(SUPER_CONDUCTIVE_PLATE, "Super Conductive Plate"));
        bridge.registerBoundItem(items, item(SUPER_CONDUCTIVE_RAW, "Super Conductive Raw"));
        bridge.registerBoundItem(items, item(SUPER_CONDUCTIVE_ROD, "Super Conductive Rod"));
        bridge.registerBoundItem(items, item(TIER1_MACHINE_FRAME, "Tier1 Machine Frame"));
        bridge.registerBoundItem(items, item(TIER2_MACHINE_FRAME, "Tier2 Machine Frame"));
        bridge.registerBoundItem(items, item(TIER3_MACHINE_FRAME, "Tier3 Machine Frame"));
        bridge.registerBoundItem(items, item(TIN_GEAR, "Tin Gear"));
        bridge.registerBoundItem(items, item(TIN_INGOT, "Tin Ingot"));
        bridge.registerBoundItem(items, item(TIN_NUGGET, "Tin Nugget"));
        bridge.registerBoundItem(items, item(TIN_PLATE, "Tin Plate"));
        bridge.registerBoundItem(items, item(TIN_RAW, "Tin Raw"));
        bridge.registerBoundItem(items, item(TIN_ROD, "Tin Rod"));
        bridge.registerBoundItem(items, item(TITANIUM_GEAR, "Titanium Gear"));
        bridge.registerBoundItem(items, item(TITANIUM_INGOT, "Titanium Ingot"));
        bridge.registerBoundItem(items, item(TITANIUM_NUGGET, "Titanium Nugget"));
        bridge.registerBoundItem(items, item(TITANIUM_PLATE, "Titanium Plate"));
        bridge.registerBoundItem(items, item(TITANIUM_RAW, "Titanium Raw"));
        bridge.registerBoundItem(items, item(TITANIUM_ROD, "Titanium Rod"));
        bridge.registerBoundItem(items, item(TITANIUM_STEEL_GEAR, "Titanium Steel Gear"));
        bridge.registerBoundItem(items, item(TITANIUM_STEEL_INGOT, "Titanium Steel Ingot"));
        bridge.registerBoundItem(items, item(TITANIUM_STEEL_NUGGET, "Titanium Steel Nugget"));
        bridge.registerBoundItem(items, item(TITANIUM_STEEL_PLATE, "Titanium Steel Plate"));
        bridge.registerBoundItem(items, item(TITANIUM_STEEL_RAW, "Titanium Steel Raw"));
        bridge.registerBoundItem(items, item(TITANIUM_STEEL_ROD, "Titanium Steel Rod"));
        bridge.registerBoundItem(items, item(URANIUM_GEAR, "Uranium Gear"));
        bridge.registerBoundItem(items, item(URANIUM_INGOT, "Uranium Ingot"));
        bridge.registerBoundItem(items, item(URANIUM_NUGGET, "Uranium Nugget"));
        bridge.registerBoundItem(items, item(URANIUM_PLATE, "Uranium Plate"));
        bridge.registerBoundItem(items, item(URANIUM_RAW, "Uranium Raw"));
        bridge.registerBoundItem(items, item(URANIUM_ROD, "Uranium Rod"));
        bridge.registerBoundItem(items, item(VIAL, "Vial"));
        bridge.registerBoundItem(items, item(WRENCH, "Wrench"));
        bridge.registerBoundBlock(items, item(CONDUCTIVE_BLOCK, "Conductive Block"));
        bridge.registerBoundBlock(items, item(CONDUCTIVE_RAW_BLOCK, "Conductive Raw Block"));
        bridge.registerBoundBlock(items, item(CRYSTAL_COMPOSITE_BLOCK, "Crystal Composite Block"));
        bridge.registerBoundBlock(items, item(ENDER_ALLOY_BLOCK, "Ender Alloy Block"));
        bridge.registerBoundBlock(items, item(ENDER_ALLOY_RAW_BLOCK, "Ender Alloy Raw Block"));
        bridge.registerBoundBlock(items, item(NETHER_ALLOY_BLOCK, "Nether Alloy Block"));
        bridge.registerBoundBlock(items, item(NETHER_ALLOY_RAW_BLOCK, "Nether Alloy Raw Block"));
        bridge.registerBoundBlock(items, item(PLUTONIUM_BLOCK, "Plutonium Block"));
        bridge.registerBoundBlock(items, item(PLUTONIUM_RAW_BLOCK, "Plutonium Raw Block"));
        bridge.registerBoundBlock(items, item(REINFORCED_STRUCTURAL_BLOCK, "Reinforced Structural Block"));
        bridge.registerBoundBlock(items, item(REINFORCED_STRUCTURAL_RAW_BLOCK, "Reinforced Structural Raw Block"));
        bridge.registerBoundBlock(items, item(STEEL_BLOCK, "Steel Block"));
        bridge.registerBoundBlock(items, item(STEEL_RAW_BLOCK, "Steel Raw Block"));
        bridge.registerBoundBlock(items, item(STRUCTURAL_BLOCK, "Structural Block"));
        bridge.registerBoundBlock(items, item(STRUCTURAL_RAW_BLOCK, "Structural Raw Block"));
        bridge.registerBoundBlock(items, item(SUPER_CONDUCTIVE_BLOCK, "Super Conductive Block"));
        bridge.registerBoundBlock(items, item(SUPER_CONDUCTIVE_RAW_BLOCK, "Super Conductive Raw Block"));
        bridge.registerBoundBlock(items, item(TIN_BLOCK, "Tin Block"));
        bridge.registerBoundBlock(items, item(TIN_ORE, "Tin Ore"));
        bridge.registerBoundBlock(items, item(TIN_ORE_DEEPSLATE, "Tin Ore Deepslate"));
        bridge.registerBoundBlock(items, item(TIN_RAW_BLOCK, "Tin Raw Block"));
        bridge.registerBoundBlock(items, item(TITANIUM_BLOCK, "Titanium Block"));
        bridge.registerBoundBlock(items, item(TITANIUM_ORE, "Titanium Ore"));
        bridge.registerBoundBlock(items, item(TITANIUM_ORE_DEEPSLATE, "Titanium Ore Deepslate"));
        bridge.registerBoundBlock(items, item(TITANIUM_RAW_BLOCK, "Titanium Raw Block"));
        bridge.registerBoundBlock(items, item(TITANIUM_STEEL_BLOCK, "Titanium Steel Block"));
        bridge.registerBoundBlock(items, item(TITANIUM_STEEL_RAW_BLOCK, "Titanium Steel Raw Block"));
        bridge.registerBoundBlock(items, item(URANIUM_BLOCK, "Uranium Block"));
        bridge.registerBoundBlock(items, item(URANIUM_ORE, "Uranium Ore"));
        bridge.registerBoundBlock(items, item(URANIUM_ORE_DEEPSLATE, "Uranium Ore Deepslate"));
        bridge.registerBoundBlock(items, item(URANIUM_RAW_BLOCK, "Uranium Raw Block"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(TIER1_MACHINE_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STRUCTURAL_INGOT)));
        recipes.register(new SlimefunRecipe(TIER2_MACHINE_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TIER1_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(TIER3_MACHINE_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TIER2_MACHINE_FRAME)));
        recipes.register(new SlimefunRecipe(STEEL_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(IRON_PLATE)));
        recipes.register(new SlimefunRecipe(TIN_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TIN_RAW)));
        recipes.register(new SlimefunRecipe(TITANIUM_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TITANIUM_RAW)));
        recipes.register(new SlimefunRecipe(URANIUM_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(URANIUM_RAW)));
        recipes.register(new SlimefunRecipe(CONDUCTIVE_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(COPPER_PLATE)));
        recipes.register(new SlimefunRecipe(SUPER_CONDUCTIVE_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(CONDUCTIVE_INGOT)));
        recipes.register(new SlimefunRecipe(AMETHYST_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(AMETHYST_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(AMETHYST_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(COAL_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(COAL_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(COAL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CONDUCTIVE_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CONDUCTIVE_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CONDUCTIVE_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CONDUCTIVE_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CONDUCTIVE_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CONDUCTIVE_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CONDUCTIVE_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(COPPER_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(COPPER_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(COPPER_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CRYSTAL_COMPOSITE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CRYSTAL_COMPOSITE_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CRYSTAL_COMPOSITE_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CRYSTAL_COMPOSITE_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(CRYSTAL_COMPOSITE_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(DIAMOND_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(DIAMOND_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(DIAMOND_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(EMERALD_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(EMERALD_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(EMERALD_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ENDER_ALLOY_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ENDER_ALLOY_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ENDER_ALLOY_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ENDER_ALLOY_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ENDER_ALLOY_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ENDER_ALLOY_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ENDER_ALLOY_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ENDER_ALLOY_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(ENDER_UPGRADE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(EXPERIENCE_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(EXPERIENCE_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(EXPERIENCE_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_BEETROOT_SOUP, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_EXPERIENCE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_HONEY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_LAVA, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MILK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_AMETHYST, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_COAL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_CONDUCTIVE_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_COPPER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_CRYSTAL_COMPOSITE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_DIAMOND, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_EMERALD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_ENDER_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_GLOWSTONE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_GOLD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_IRON, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_LAPIS_LAZULI, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_NETHER_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_NETHERITE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_PLUTONIUM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_QUARTZ, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_REDSTONE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_REINFORCED_STRUCTURAL_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_STEEL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_STRUCTURAL_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_SUPER_CONDUCTIVE_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_TIN, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_TITANIUM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_TITANIUM_STEEL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MOLTEN_URANIUM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_MUSHROOM_STEW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_POWDER_SNOW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_RABBIT_STEW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_STEAM, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL_OF_WATER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(GLOWSTONE_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(GLOWSTONE_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(GLOWSTONE_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(GOLD_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(GOLD_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(GOLD_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(GPS, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(IRON_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(IRON_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(IRON_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(LAPIS_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(LAPIS_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(LAPIS_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(MACHINE_CRAFTING_TABLE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(MACHINE_UPGRADE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(MUFFLER_UPGRADE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(MULTIMETER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHER_ALLOY_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHER_ALLOY_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHER_ALLOY_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHER_ALLOY_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHER_ALLOY_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHER_ALLOY_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHER_ALLOY_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHER_ALLOY_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHER_UPGRADE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHERITE_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHERITE_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(NETHERITE_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(OBSIDIAN_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(OBSIDIAN_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(OBSIDIAN_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(PIPE_WRENCH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(PLUTONIUM_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(PLUTONIUM_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(PLUTONIUM_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(PLUTONIUM_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(PLUTONIUM_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(PLUTONIUM_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(PLUTONIUM_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(PLUTONIUM_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(QUARTZ_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(QUARTZ_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(QUARTZ_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REDSTONE_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REDSTONE_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REDSTONE_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REINFORCED_STRUCTURAL_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REINFORCED_STRUCTURAL_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REINFORCED_STRUCTURAL_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REINFORCED_STRUCTURAL_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REINFORCED_STRUCTURAL_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REINFORCED_STRUCTURAL_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REINFORCED_STRUCTURAL_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(REINFORCED_STRUCTURAL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STEEL_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STEEL_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STEEL_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STEEL_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STEEL_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STEEL_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STEEL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STRUCTURAL_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STRUCTURAL_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STRUCTURAL_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STRUCTURAL_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STRUCTURAL_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STRUCTURAL_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STRUCTURAL_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(STRUCTURAL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(SUPER_CONDUCTIVE_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(SUPER_CONDUCTIVE_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(SUPER_CONDUCTIVE_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(SUPER_CONDUCTIVE_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(SUPER_CONDUCTIVE_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(SUPER_CONDUCTIVE_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(SUPER_CONDUCTIVE_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TIN_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TIN_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TIN_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TIN_ORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TIN_ORE_DEEPSLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TIN_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TIN_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TIN_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TIN_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_ORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_ORE_DEEPSLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_STEEL_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_STEEL_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_STEEL_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_STEEL_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_STEEL_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_STEEL_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_STEEL_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(TITANIUM_STEEL_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_GEAR, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_NUGGET, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_ORE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_ORE_DEEPSLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_RAW, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_RAW_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(URANIUM_ROD, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(VIAL, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
        recipes.register(new SlimefunRecipe(WRENCH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(STEEL_INGOT)));
    }

    public static int catalogSize() { return 197; }

    public static List<SlimefunItemId> allIds() {
        return List.of(
                AMETHYST_GEAR,
                AMETHYST_PLATE,
                AMETHYST_ROD,
                COAL_GEAR,
                COAL_PLATE,
                COAL_ROD,
                CONDUCTIVE_BLOCK,
                CONDUCTIVE_GEAR,
                CONDUCTIVE_INGOT,
                CONDUCTIVE_NUGGET,
                CONDUCTIVE_PLATE,
                CONDUCTIVE_RAW,
                CONDUCTIVE_RAW_BLOCK,
                CONDUCTIVE_ROD,
                COPPER_GEAR,
                COPPER_PLATE,
                COPPER_ROD,
                CRYSTAL_COMPOSITE,
                CRYSTAL_COMPOSITE_BLOCK,
                CRYSTAL_COMPOSITE_GEAR,
                CRYSTAL_COMPOSITE_PLATE,
                CRYSTAL_COMPOSITE_ROD,
                DIAMOND_GEAR,
                DIAMOND_PLATE,
                DIAMOND_ROD,
                EMERALD_GEAR,
                EMERALD_PLATE,
                EMERALD_ROD,
                ENDER_ALLOY_BLOCK,
                ENDER_ALLOY_GEAR,
                ENDER_ALLOY_INGOT,
                ENDER_ALLOY_NUGGET,
                ENDER_ALLOY_PLATE,
                ENDER_ALLOY_RAW,
                ENDER_ALLOY_RAW_BLOCK,
                ENDER_ALLOY_ROD,
                ENDER_UPGRADE,
                EXPERIENCE_GEAR,
                EXPERIENCE_PLATE,
                EXPERIENCE_ROD,
                VIAL_OF_BEETROOT_SOUP,
                VIAL_OF_EXPERIENCE,
                VIAL_OF_HONEY,
                VIAL_OF_LAVA,
                VIAL_OF_MILK,
                VIAL_OF_MOLTEN_AMETHYST,
                VIAL_OF_MOLTEN_COAL,
                VIAL_OF_MOLTEN_CONDUCTIVE_ALLOY,
                VIAL_OF_MOLTEN_COPPER,
                VIAL_OF_MOLTEN_CRYSTAL_COMPOSITE,
                VIAL_OF_MOLTEN_DIAMOND,
                VIAL_OF_MOLTEN_EMERALD,
                VIAL_OF_MOLTEN_ENDER_ALLOY,
                VIAL_OF_MOLTEN_GLOWSTONE,
                VIAL_OF_MOLTEN_GOLD,
                VIAL_OF_MOLTEN_IRON,
                VIAL_OF_MOLTEN_LAPIS_LAZULI,
                VIAL_OF_MOLTEN_NETHER_ALLOY,
                VIAL_OF_MOLTEN_NETHERITE,
                VIAL_OF_MOLTEN_PLUTONIUM,
                VIAL_OF_MOLTEN_QUARTZ,
                VIAL_OF_MOLTEN_REDSTONE,
                VIAL_OF_MOLTEN_REINFORCED_STRUCTURAL_ALLOY,
                VIAL_OF_MOLTEN_STEEL,
                VIAL_OF_MOLTEN_STRUCTURAL_ALLOY,
                VIAL_OF_MOLTEN_SUPER_CONDUCTIVE_ALLOY,
                VIAL_OF_MOLTEN_TIN,
                VIAL_OF_MOLTEN_TITANIUM,
                VIAL_OF_MOLTEN_TITANIUM_STEEL,
                VIAL_OF_MOLTEN_URANIUM,
                VIAL_OF_MUSHROOM_STEW,
                VIAL_OF_POWDER_SNOW,
                VIAL_OF_RABBIT_STEW,
                VIAL_OF_STEAM,
                VIAL_OF_WATER,
                GLOWSTONE_GEAR,
                GLOWSTONE_PLATE,
                GLOWSTONE_ROD,
                GOLD_GEAR,
                GOLD_PLATE,
                GOLD_ROD,
                GPS,
                IRON_GEAR,
                IRON_PLATE,
                IRON_ROD,
                LAPIS_GEAR,
                LAPIS_PLATE,
                LAPIS_ROD,
                MACHINE_CRAFTING_TABLE,
                MACHINE_UPGRADE,
                MUFFLER_UPGRADE,
                MULTIMETER,
                NETHER_ALLOY_BLOCK,
                NETHER_ALLOY_GEAR,
                NETHER_ALLOY_INGOT,
                NETHER_ALLOY_NUGGET,
                NETHER_ALLOY_PLATE,
                NETHER_ALLOY_RAW,
                NETHER_ALLOY_RAW_BLOCK,
                NETHER_ALLOY_ROD,
                NETHER_UPGRADE,
                NETHERITE_GEAR,
                NETHERITE_PLATE,
                NETHERITE_ROD,
                OBSIDIAN_GEAR,
                OBSIDIAN_PLATE,
                OBSIDIAN_ROD,
                PIPE_WRENCH,
                PLUTONIUM_BLOCK,
                PLUTONIUM_GEAR,
                PLUTONIUM_INGOT,
                PLUTONIUM_NUGGET,
                PLUTONIUM_PLATE,
                PLUTONIUM_RAW,
                PLUTONIUM_RAW_BLOCK,
                PLUTONIUM_ROD,
                QUARTZ_GEAR,
                QUARTZ_PLATE,
                QUARTZ_ROD,
                REDSTONE_GEAR,
                REDSTONE_PLATE,
                REDSTONE_ROD,
                REINFORCED_STRUCTURAL_BLOCK,
                REINFORCED_STRUCTURAL_GEAR,
                REINFORCED_STRUCTURAL_INGOT,
                REINFORCED_STRUCTURAL_NUGGET,
                REINFORCED_STRUCTURAL_PLATE,
                REINFORCED_STRUCTURAL_RAW,
                REINFORCED_STRUCTURAL_RAW_BLOCK,
                REINFORCED_STRUCTURAL_ROD,
                STEEL_BLOCK,
                STEEL_GEAR,
                STEEL_INGOT,
                STEEL_NUGGET,
                STEEL_PLATE,
                STEEL_RAW,
                STEEL_RAW_BLOCK,
                STEEL_ROD,
                STRUCTURAL_BLOCK,
                STRUCTURAL_GEAR,
                STRUCTURAL_INGOT,
                STRUCTURAL_NUGGET,
                STRUCTURAL_PLATE,
                STRUCTURAL_RAW,
                STRUCTURAL_RAW_BLOCK,
                STRUCTURAL_ROD,
                SUPER_CONDUCTIVE_BLOCK,
                SUPER_CONDUCTIVE_GEAR,
                SUPER_CONDUCTIVE_INGOT,
                SUPER_CONDUCTIVE_NUGGET,
                SUPER_CONDUCTIVE_PLATE,
                SUPER_CONDUCTIVE_RAW,
                SUPER_CONDUCTIVE_RAW_BLOCK,
                SUPER_CONDUCTIVE_ROD,
                TIER1_MACHINE_FRAME,
                TIER2_MACHINE_FRAME,
                TIER3_MACHINE_FRAME,
                TIN_BLOCK,
                TIN_GEAR,
                TIN_INGOT,
                TIN_NUGGET,
                TIN_ORE,
                TIN_ORE_DEEPSLATE,
                TIN_PLATE,
                TIN_RAW,
                TIN_RAW_BLOCK,
                TIN_ROD,
                TITANIUM_BLOCK,
                TITANIUM_GEAR,
                TITANIUM_INGOT,
                TITANIUM_NUGGET,
                TITANIUM_ORE,
                TITANIUM_ORE_DEEPSLATE,
                TITANIUM_PLATE,
                TITANIUM_RAW,
                TITANIUM_RAW_BLOCK,
                TITANIUM_ROD,
                TITANIUM_STEEL_BLOCK,
                TITANIUM_STEEL_GEAR,
                TITANIUM_STEEL_INGOT,
                TITANIUM_STEEL_NUGGET,
                TITANIUM_STEEL_PLATE,
                TITANIUM_STEEL_RAW,
                TITANIUM_STEEL_RAW_BLOCK,
                TITANIUM_STEEL_ROD,
                URANIUM_BLOCK,
                URANIUM_GEAR,
                URANIUM_INGOT,
                URANIUM_NUGGET,
                URANIUM_ORE,
                URANIUM_ORE_DEEPSLATE,
                URANIUM_PLATE,
                URANIUM_RAW,
                URANIUM_RAW_BLOCK,
                URANIUM_ROD,
                VIAL,
                WRENCH
        );
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Mechanization.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String name) {
        return new SlimefunItem(id, name);
    }
}
