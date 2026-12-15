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
 * Supreme materials deepen: first-slice IDs kept; upstream alloys/plates/thornium/cores/cetrus added.
 */
public final class Materials {

    public static final SlimefunItemId TITANIUM_ALLOY = id("titanium_alloy");
    public static final SlimefunItemId SUPREME_NUGGET = id("supreme_nugget");
    public static final SlimefunItemId CORE_OF_NATURE = id("core_of_nature");
    public static final SlimefunItemId CORE_OF_DEATH = id("core_of_death");
    public static final SlimefunItemId CORE_OF_LIFE = id("core_of_life");
    public static final SlimefunItemId ALLOY_PLATE = id("alloy_plate");
    public static final SlimefunItemId SUPREME_DUST = id("supreme_dust");
    public static final SlimefunItemId REFINED_CORE = id("refined_core");
    public static final SlimefunItemId ADAMANTIUM_PLATE = id("adamantium_plate");
    public static final SlimefunItemId ALLOY_ADAMANTIUM = id("alloy_adamantium");
    public static final SlimefunItemId ALLOY_AURUM = id("alloy_aurum");
    public static final SlimefunItemId ALLOY_IRIDIUM = id("alloy_iridium");
    public static final SlimefunItemId ALLOY_MANGANESE = id("alloy_manganese");
    public static final SlimefunItemId ALLOY_PLATINUM = id("alloy_platinum");
    public static final SlimefunItemId ALLOY_TITANIUM = id("alloy_titanium");
    public static final SlimefunItemId ALLOY_ZIRCONIUM = id("alloy_zirconium");
    public static final SlimefunItemId ATTRIBUTE_BOMB = id("attribute_bomb");
    public static final SlimefunItemId ATTRIBUTE_FORTUNE = id("attribute_fortune");
    public static final SlimefunItemId ATTRIBUTE_IMPETUS = id("attribute_impetus");
    public static final SlimefunItemId ATTRIBUTE_MAGIC = id("attribute_magic");
    public static final SlimefunItemId AURUM_PLATE = id("aurum_plate");
    public static final SlimefunItemId BOW_THORNIUM = id("bow_thornium");
    public static final SlimefunItemId CENTER_CARD_ADVANCED = id("center_card_advanced");
    public static final SlimefunItemId CENTER_CARD_SIMPLE = id("center_card_simple");
    public static final SlimefunItemId CENTER_CARD_ULTIMATE = id("center_card_ultimate");
    public static final SlimefunItemId DUST_AMETHYST = id("dust_amethyst");
    public static final SlimefunItemId DUST_GLOW_INK = id("dust_glow_ink");
    public static final SlimefunItemId DUST_NETHERITE = id("dust_netherite");
    public static final SlimefunItemId IRIDIUM_PLATE = id("iridium_plate");
    public static final SlimefunItemId MANGANESE_PLATE = id("manganese_plate");
    public static final SlimefunItemId PLATINUM_PLATE = id("platinum_plate");
    public static final SlimefunItemId SHIELD_THORNIUM = id("shield_thornium");
    public static final SlimefunItemId SYNTHETIC_AMETHYST = id("synthetic_amethyst");
    public static final SlimefunItemId SYNTHETIC_RUBY = id("synthetic_ruby");
    public static final SlimefunItemId THORNIUM_BIT = id("thornium_bit");
    public static final SlimefunItemId THORNIUM_BIT_SYNTHETIC = id("thornium_bit_synthetic");
    public static final SlimefunItemId THORNIUM_CARBONADO = id("thornium_carbonado");
    public static final SlimefunItemId THORNIUM_DUST = id("thornium_dust");
    public static final SlimefunItemId THORNIUM_DUST_SYNTHETIC = id("thornium_dust_synthetic");
    public static final SlimefunItemId THORNIUM_ENERGIZED = id("thornium_energized");
    public static final SlimefunItemId THORNIUM_INGOT = id("thornium_ingot");
    public static final SlimefunItemId THORNIUM_INGOT_SYNTHETIC = id("thornium_ingot_synthetic");
    public static final SlimefunItemId TITANIUM_PLATE = id("titanium_plate");
    public static final SlimefunItemId ZIRCONIUM_PLATE = id("zirconium_plate");
    public static final SlimefunItemId CETRUS_AQUA = id("cetrus_aqua");
    public static final SlimefunItemId CETRUS_IGNIS = id("cetrus_ignis");
    public static final SlimefunItemId CETRUS_LUMIUM = id("cetrus_lumium");
    public static final SlimefunItemId CETRUS_LUX = id("cetrus_lux");
    public static final SlimefunItemId CETRUS_VENTUS = id("cetrus_ventus");
    public static final SlimefunItemId CORE_OF_ALLOY = id("core_of_alloy");
    public static final SlimefunItemId CORE_OF_BLOCK = id("core_of_block");
    public static final SlimefunItemId CORE_OF_COLOR = id("core_of_color");
    public static final SlimefunItemId MOB_COLLECTOR_TOOL_I = id("mob_collector_tool_i");
    public static final SlimefunItemId MOB_COLLECTOR_TOOL_II = id("mob_collector_tool_ii");
    public static final SlimefunItemId MOB_COLLECTOR_TOOL_III = id("mob_collector_tool_iii");
    public static final SlimefunItemId ADAMANTIUM_BOOTS = id("adamantium_boots");
    public static final SlimefunItemId ADAMANTIUM_CHESTPLATE = id("adamantium_chestplate");
    public static final SlimefunItemId ADAMANTIUM_HELMET = id("adamantium_helmet");
    public static final SlimefunItemId ADAMANTIUM_LEGGINGS = id("adamantium_leggings");
    public static final SlimefunItemId ADAMANTIUM_PICKAXE = id("adamantium_pickaxe");
    public static final SlimefunItemId ADAMANTIUM_SWORD = id("adamantium_sword");
    public static final SlimefunItemId AURUM_BOOTS = id("aurum_boots");
    public static final SlimefunItemId AURUM_CHESTPLATE = id("aurum_chestplate");
    public static final SlimefunItemId AURUM_HELMET = id("aurum_helmet");
    public static final SlimefunItemId AURUM_LEGGINGS = id("aurum_leggings");
    public static final SlimefunItemId AURUM_PICKAXE = id("aurum_pickaxe");
    public static final SlimefunItemId AURUM_SWORD = id("aurum_sword");
    public static final SlimefunItemId TITANIUM_BOOTS = id("titanium_boots");
    public static final SlimefunItemId TITANIUM_CHESTPLATE = id("titanium_chestplate");
    public static final SlimefunItemId TITANIUM_HELMET = id("titanium_helmet");
    public static final SlimefunItemId TITANIUM_LEGGINGS = id("titanium_leggings");
    public static final SlimefunItemId TITANIUM_PICKAXE = id("titanium_pickaxe");
    public static final SlimefunItemId TITANIUM_SWORD = id("titanium_sword");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {

        bridge.registerBoundItem(items, item(TITANIUM_ALLOY, "Titanium Alloy"));
        bridge.registerBoundItem(items, item(SUPREME_NUGGET, "Supreme Nugget"));
        bridge.registerBoundItem(items, item(CORE_OF_NATURE, "Core of Nature"));
        bridge.registerBoundItem(items, item(CORE_OF_DEATH, "Core of Death"));
        bridge.registerBoundItem(items, item(CORE_OF_LIFE, "Core of Life"));
        bridge.registerBoundItem(items, item(ALLOY_PLATE, "Alloy Plate"));
        bridge.registerBoundItem(items, item(SUPREME_DUST, "Supreme Dust"));
        bridge.registerBoundItem(items, item(REFINED_CORE, "Refined Core"));
        bridge.registerBoundItem(items, item(ADAMANTIUM_PLATE, "Adamantium Plate"));
        bridge.registerBoundItem(items, item(ALLOY_ADAMANTIUM, "Alloy Adamantium"));
        bridge.registerBoundItem(items, item(ALLOY_AURUM, "Alloy Aurum"));
        bridge.registerBoundItem(items, item(ALLOY_IRIDIUM, "Alloy Iridium"));
        bridge.registerBoundItem(items, item(ALLOY_MANGANESE, "Alloy Manganese"));
        bridge.registerBoundItem(items, item(ALLOY_PLATINUM, "Alloy Platinum"));
        bridge.registerBoundItem(items, item(ALLOY_TITANIUM, "Alloy Titanium"));
        bridge.registerBoundItem(items, item(ALLOY_ZIRCONIUM, "Alloy Zirconium"));
        bridge.registerBoundItem(items, item(ATTRIBUTE_BOMB, "Attribute Bomb"));
        bridge.registerBoundItem(items, item(ATTRIBUTE_FORTUNE, "Attribute Fortune"));
        bridge.registerBoundItem(items, item(ATTRIBUTE_IMPETUS, "Attribute Impetus"));
        bridge.registerBoundItem(items, item(ATTRIBUTE_MAGIC, "Attribute Magic"));
        bridge.registerBoundItem(items, item(AURUM_PLATE, "Aurum Plate"));
        bridge.registerBoundItem(items, item(BOW_THORNIUM, "Bow Thornium"));
        bridge.registerBoundItem(items, item(CENTER_CARD_ADVANCED, "Center Card Advanced"));
        bridge.registerBoundItem(items, item(CENTER_CARD_SIMPLE, "Center Card Simple"));
        bridge.registerBoundItem(items, item(CENTER_CARD_ULTIMATE, "Center Card Ultimate"));
        bridge.registerBoundItem(items, item(DUST_AMETHYST, "Dust Amethyst"));
        bridge.registerBoundItem(items, item(DUST_GLOW_INK, "Dust Glow Ink"));
        bridge.registerBoundItem(items, item(DUST_NETHERITE, "Dust Netherite"));
        bridge.registerBoundItem(items, item(IRIDIUM_PLATE, "Iridium Plate"));
        bridge.registerBoundItem(items, item(MANGANESE_PLATE, "Manganese Plate"));
        bridge.registerBoundItem(items, item(PLATINUM_PLATE, "Platinum Plate"));
        bridge.registerBoundItem(items, item(SHIELD_THORNIUM, "Shield Thornium"));
        bridge.registerBoundItem(items, item(SYNTHETIC_AMETHYST, "Synthetic Amethyst"));
        bridge.registerBoundItem(items, item(SYNTHETIC_RUBY, "Synthetic Ruby"));
        bridge.registerBoundItem(items, item(THORNIUM_BIT, "Thornium Bit"));
        bridge.registerBoundItem(items, item(THORNIUM_BIT_SYNTHETIC, "Thornium Bit Synthetic"));
        bridge.registerBoundItem(items, item(THORNIUM_CARBONADO, "Thornium Carbonado"));
        bridge.registerBoundItem(items, item(THORNIUM_DUST, "Thornium Dust"));
        bridge.registerBoundItem(items, item(THORNIUM_DUST_SYNTHETIC, "Thornium Dust Synthetic"));
        bridge.registerBoundItem(items, item(THORNIUM_ENERGIZED, "Thornium Energized"));
        bridge.registerBoundItem(items, item(THORNIUM_INGOT, "Thornium Ingot"));
        bridge.registerBoundItem(items, item(THORNIUM_INGOT_SYNTHETIC, "Thornium Ingot Synthetic"));
        bridge.registerBoundItem(items, item(TITANIUM_PLATE, "Titanium Plate"));
        bridge.registerBoundItem(items, item(ZIRCONIUM_PLATE, "Zirconium Plate"));
        bridge.registerBoundItem(items, item(CETRUS_AQUA, "Cetrus Aqua"));
        bridge.registerBoundItem(items, item(CETRUS_IGNIS, "Cetrus Ignis"));
        bridge.registerBoundItem(items, item(CETRUS_LUMIUM, "Cetrus Lumium"));
        bridge.registerBoundItem(items, item(CETRUS_LUX, "Cetrus Lux"));
        bridge.registerBoundItem(items, item(CETRUS_VENTUS, "Cetrus Ventus"));
        bridge.registerBoundItem(items, item(CORE_OF_ALLOY, "Core Of Alloy"));
        bridge.registerBoundItem(items, item(CORE_OF_BLOCK, "Core Of Block"));
        bridge.registerBoundItem(items, item(CORE_OF_COLOR, "Core Of Color"));
        bridge.registerBoundItem(items, item(MOB_COLLECTOR_TOOL_I, "Mob Collector Tool I"));
        bridge.registerBoundItem(items, item(MOB_COLLECTOR_TOOL_II, "Mob Collector Tool Ii"));
        bridge.registerBoundItem(items, item(MOB_COLLECTOR_TOOL_III, "Mob Collector Tool Iii"));
        bridge.registerBoundItem(items, item(ADAMANTIUM_BOOTS, "Adamantium Boots"));
        bridge.registerBoundItem(items, item(ADAMANTIUM_CHESTPLATE, "Adamantium Chestplate"));
        bridge.registerBoundItem(items, item(ADAMANTIUM_HELMET, "Adamantium Helmet"));
        bridge.registerBoundItem(items, item(ADAMANTIUM_LEGGINGS, "Adamantium Leggings"));
        bridge.registerBoundItem(items, item(ADAMANTIUM_PICKAXE, "Adamantium Pickaxe"));
        bridge.registerBoundItem(items, item(ADAMANTIUM_SWORD, "Adamantium Sword"));
        bridge.registerBoundItem(items, item(AURUM_BOOTS, "Aurum Boots"));
        bridge.registerBoundItem(items, item(AURUM_CHESTPLATE, "Aurum Chestplate"));
        bridge.registerBoundItem(items, item(AURUM_HELMET, "Aurum Helmet"));
        bridge.registerBoundItem(items, item(AURUM_LEGGINGS, "Aurum Leggings"));
        bridge.registerBoundItem(items, item(AURUM_PICKAXE, "Aurum Pickaxe"));
        bridge.registerBoundItem(items, item(AURUM_SWORD, "Aurum Sword"));
        bridge.registerBoundItem(items, item(TITANIUM_BOOTS, "Titanium Boots"));
        bridge.registerBoundItem(items, item(TITANIUM_CHESTPLATE, "Titanium Chestplate"));
        bridge.registerBoundItem(items, item(TITANIUM_HELMET, "Titanium Helmet"));
        bridge.registerBoundItem(items, item(TITANIUM_LEGGINGS, "Titanium Leggings"));
        bridge.registerBoundItem(items, item(TITANIUM_PICKAXE, "Titanium Pickaxe"));
        bridge.registerBoundItem(items, item(TITANIUM_SWORD, "Titanium Sword"));
    }

    public static void registerRecipes(RecipeRegistry recipes) {
        // First-slice recipes
        recipes.register(new SlimefunRecipe(SUPREME_DUST, RecipeType.GRIND_STONE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SUPREME_NUGGET, RecipeType.SMELTERY, List.of(SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(TITANIUM_ALLOY, RecipeType.SMELTERY, List.of(SUPREME_NUGGET)));
        recipes.register(new SlimefunRecipe(ALLOY_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(TITANIUM_ALLOY, TITANIUM_ALLOY)));
        recipes.register(new SlimefunRecipe(CORE_OF_NATURE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SUPREME_NUGGET)));
        recipes.register(new SlimefunRecipe(CORE_OF_DEATH, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(SUPREME_NUGGET)));
        recipes.register(new SlimefunRecipe(CORE_OF_LIFE, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(CORE_OF_NATURE, CORE_OF_DEATH)));
        recipes.register(new SlimefunRecipe(REFINED_CORE, RecipeType.NULL, List.of(CORE_OF_LIFE)));
        recipes.register(new SlimefunRecipe(TITANIUM_ALLOY, RecipeType.NULL, List.of(SUPREME_DUST)));
        recipes.register(new SlimefunRecipe(SUPREME_DUST, RecipeType.NULL, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALLOY_PLATE, RecipeType.NULL, Collections.emptyList()));

        recipes.register(new SlimefunRecipe(ADAMANTIUM_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALLOY_ADAMANTIUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALLOY_AURUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALLOY_IRIDIUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALLOY_MANGANESE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALLOY_PLATINUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALLOY_TITANIUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ALLOY_ZIRCONIUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ATTRIBUTE_BOMB, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ATTRIBUTE_FORTUNE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ATTRIBUTE_IMPETUS, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ATTRIBUTE_MAGIC, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AURUM_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(BOW_THORNIUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CENTER_CARD_ADVANCED, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CENTER_CARD_SIMPLE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CENTER_CARD_ULTIMATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DUST_AMETHYST, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DUST_GLOW_INK, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(DUST_NETHERITE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(IRIDIUM_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MANGANESE_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(PLATINUM_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SHIELD_THORNIUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SYNTHETIC_AMETHYST, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(SYNTHETIC_RUBY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_BIT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_BIT_SYNTHETIC, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_CARBONADO, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_DUST, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_DUST_SYNTHETIC, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_ENERGIZED, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_INGOT, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(THORNIUM_INGOT_SYNTHETIC, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TITANIUM_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ZIRCONIUM_PLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CETRUS_AQUA, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CETRUS_IGNIS, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CETRUS_LUMIUM, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CETRUS_LUX, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CETRUS_VENTUS, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CORE_OF_ALLOY, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CORE_OF_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(CORE_OF_COLOR, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MOB_COLLECTOR_TOOL_I, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MOB_COLLECTOR_TOOL_II, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(MOB_COLLECTOR_TOOL_III, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ADAMANTIUM_BOOTS, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ADAMANTIUM_CHESTPLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ADAMANTIUM_HELMET, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ADAMANTIUM_LEGGINGS, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ADAMANTIUM_PICKAXE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(ADAMANTIUM_SWORD, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AURUM_BOOTS, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AURUM_CHESTPLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AURUM_HELMET, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AURUM_LEGGINGS, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AURUM_PICKAXE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(AURUM_SWORD, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TITANIUM_BOOTS, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TITANIUM_CHESTPLATE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TITANIUM_HELMET, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TITANIUM_LEGGINGS, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TITANIUM_PICKAXE, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
        recipes.register(new SlimefunRecipe(TITANIUM_SWORD, RecipeType.ENHANCED_CRAFTING_TABLE, Collections.emptyList()));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
