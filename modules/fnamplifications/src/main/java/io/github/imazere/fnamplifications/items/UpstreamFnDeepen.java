package io.github.imazere.fnamplifications.items;

import java.util.List;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Deeper FN-FAL Amplifications catalog from
 * https://github.com/FN-FAL113/FN-FAL-s-Amplifications {@code FNAmpItems.java}.
 */
public final class UpstreamFnDeepen {
    public static final int ITEM_COUNT = 82;

    public static final SlimefunItemId FN_AUTO_LADDER = id("fn_auto_ladder");
    public static final SlimefunItemId FN_BLOCK_BREAKER_I = id("fn_block_breaker_i");
    public static final SlimefunItemId FN_BLOCK_BREAKER_II = id("fn_block_breaker_ii");
    public static final SlimefunItemId FN_BLOCK_BREAKER_III = id("fn_block_breaker_iii");
    public static final SlimefunItemId FN_BLOCK_ROTATOR = id("fn_block_rotator");
    public static final SlimefunItemId FN_FAL_COMPRESSOR_1 = id("fn_fal_compressor_1");
    public static final SlimefunItemId FN_FAL_COMPRESSOR_2 = id("fn_fal_compressor_2");
    public static final SlimefunItemId FN_FAL_COMPRESSOR_3 = id("fn_fal_compressor_3");
    public static final SlimefunItemId FN_FAL_CONDENSER_1 = id("fn_fal_condenser_1");
    public static final SlimefunItemId FN_FAL_CONDENSER_2 = id("fn_fal_condenser_2");
    public static final SlimefunItemId FN_FAL_CONDENSER_3 = id("fn_fal_condenser_3");
    public static final SlimefunItemId FN_FAL_DOWNGRADER = id("fn_fal_downgrader");
    public static final SlimefunItemId FN_FAL_GENERATOR_TIER3 = id("fn_fal_generator_tier3");
    public static final SlimefunItemId FN_FAL_GENERATOR_TIER4 = id("fn_fal_generator_tier4");
    public static final SlimefunItemId FN_FAL_GENERATOR_TIER5 = id("fn_fal_generator_tier5");
    public static final SlimefunItemId FN_FAL_GENERATOR_TIER6 = id("fn_fal_generator_tier6");
    public static final SlimefunItemId FN_FAL_GENERATOR_TIER7 = id("fn_fal_generator_tier7");
    public static final SlimefunItemId FN_FAL_GENERATOR_TIER8 = id("fn_fal_generator_tier8");
    public static final SlimefunItemId FN_FAL_RECYCLER_1 = id("fn_fal_recycler_1");
    public static final SlimefunItemId FN_FAL_RECYCLER_2 = id("fn_fal_recycler_2");
    public static final SlimefunItemId FN_FAL_RECYCLER_3 = id("fn_fal_recycler_3");
    public static final SlimefunItemId FN_FAL_TRANSFORMER_1 = id("fn_fal_transformer_1");
    public static final SlimefunItemId FN_FAL_TRANSFORMER_2 = id("fn_fal_transformer_2");
    public static final SlimefunItemId FN_FAL_TRANSFORMER_3 = id("fn_fal_transformer_3");
    public static final SlimefunItemId FN_GEM_ACHILLES_HEEL = id("fn_gem_achilles_heel");
    public static final SlimefunItemId FN_GEM_ADAMANTINE = id("fn_gem_adamantine");
    public static final SlimefunItemId FN_GEM_ALTAR = id("fn_gem_altar");
    public static final SlimefunItemId FN_GEM_ARMOR_IMPAIR = id("fn_gem_armor_impair");
    public static final SlimefunItemId FN_GEM_ARROW_AVERT = id("fn_gem_arrow_avert");
    public static final SlimefunItemId FN_GEM_ATROPHY = id("fn_gem_atrophy");
    public static final SlimefunItemId FN_GEM_AVENGE = id("fn_gem_avenge");
    public static final SlimefunItemId FN_GEM_AWAKEN = id("fn_gem_awaken");
    public static final SlimefunItemId FN_GEM_AXETHROWIE = id("fn_gem_axethrowie");
    public static final SlimefunItemId FN_GEM_BANE = id("fn_gem_bane");
    public static final SlimefunItemId FN_GEM_BERSERK = id("fn_gem_berserk");
    public static final SlimefunItemId FN_GEM_BLEMISHED_UNBIND = id("fn_gem_blemished_unbind");
    public static final SlimefunItemId FN_GEM_BLINDBIND = id("fn_gem_blindbind");
    public static final SlimefunItemId FN_GEM_CELERITY = id("fn_gem_celerity");
    public static final SlimefunItemId FN_GEM_DAMAGED_UNBIND = id("fn_gem_damaged_unbind");
    public static final SlimefunItemId FN_GEM_DAMNATION = id("fn_gem_damnation");
    public static final SlimefunItemId FN_GEM_DEBERSERK = id("fn_gem_deberserk");
    public static final SlimefunItemId FN_GEM_DECEPTION = id("fn_gem_deception");
    public static final SlimefunItemId FN_GEM_DECREPIT = id("fn_gem_decrepit");
    public static final SlimefunItemId FN_GEM_DISARM = id("fn_gem_disarm");
    public static final SlimefunItemId FN_GEM_DISARMOR = id("fn_gem_disarmor");
    public static final SlimefunItemId FN_GEM_DISRUPTED = id("fn_gem_disrupted");
    public static final SlimefunItemId FN_GEM_DOWNGRADER = id("fn_gem_downgrader");
    public static final SlimefunItemId FN_GEM_DOWNGRADE_DISPLAY_ITEM = id("fn_gem_downgrade_display_item");
    public static final SlimefunItemId FN_GEM_FINE_JASPER_CRAFTING = id("fn_gem_fine_jasper_crafting");
    public static final SlimefunItemId FN_GEM_FLAWLESS_UNBIND = id("fn_gem_flawless_unbind");
    public static final SlimefunItemId FN_GEM_GUARDIAN = id("fn_gem_guardian");
    public static final SlimefunItemId FN_GEM_HASTY = id("fn_gem_hasty");
    public static final SlimefunItemId FN_GEM_IMPOSTOR = id("fn_gem_impostor");
    public static final SlimefunItemId FN_GEM_INFERNO = id("fn_gem_inferno");
    public static final SlimefunItemId FN_GEM_LIFESTEAL = id("fn_gem_lifesteal");
    public static final SlimefunItemId FN_GEM_LOOT = id("fn_gem_loot");
    public static final SlimefunItemId FN_GEM_PARRY = id("fn_gem_parry");
    public static final SlimefunItemId FN_GEM_PRECIOUS_UNBIND = id("fn_gem_precious_unbind");
    public static final SlimefunItemId FN_GEM_PSYCHOKINESIS = id("fn_gem_psychokinesis");
    public static final SlimefunItemId FN_GEM_RETALIATE = id("fn_gem_retaliate");
    public static final SlimefunItemId FN_GEM_SEDATE = id("fn_gem_sedate");
    public static final SlimefunItemId FN_GEM_SHOCKWAVE = id("fn_gem_shockwave");
    public static final SlimefunItemId FN_GEM_SMOKE_CRIMINAL = id("fn_gem_smoke_criminal");
    public static final SlimefunItemId FN_GEM_STOUT = id("fn_gem_stout");
    public static final SlimefunItemId FN_GEM_TELEPATHY = id("fn_gem_telepathy");
    public static final SlimefunItemId FN_GEM_THORN_AWAY = id("fn_gem_thorn_away");
    public static final SlimefunItemId FN_GEM_THUNDER = id("fn_gem_thunder");
    public static final SlimefunItemId FN_GEM_TRI_SWORD = id("fn_gem_tri_sword");
    public static final SlimefunItemId FN_GEM_UPGRADER = id("fn_gem_upgrader");
    public static final SlimefunItemId FN_GEM_UPGRADES_DISPLAY_ITEM = id("fn_gem_upgrades_display_item");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_AGILITY_RUNE = id("fn_magical_items_agility_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_CLOUD_RUNE = id("fn_magical_items_cloud_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_HEART_RUNE = id("fn_magical_items_heart_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_ICE_RUNE = id("fn_magical_items_ice_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_INTELLECT_RUNE = id("fn_magical_items_intellect_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_LINGER_RUNE = id("fn_magical_items_linger_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_PESTILENCE_RUNE = id("fn_magical_items_pestilence_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_POWER_RUNE = id("fn_magical_items_power_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_SPARKLING_RUNE = id("fn_magical_items_sparkling_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_SPIRAL_FIRE_RUNE = id("fn_magical_items_spiral_fire_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_SPIRIT_RUNE = id("fn_magical_items_spirit_rune");
    public static final SlimefunItemId FN_MAGICAL_ITEMS_UNBIND_RUNE = id("fn_magical_items_unbind_rune");

    private UpstreamFnDeepen() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundMachine(items, new SlimefunItem(FN_AUTO_LADDER, "Fn Auto Ladder"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_BLOCK_BREAKER_I, "Fn Block Breaker I"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_BLOCK_BREAKER_II, "Fn Block Breaker Ii"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_BLOCK_BREAKER_III, "Fn Block Breaker Iii"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_BLOCK_ROTATOR, "Fn Block Rotator"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_COMPRESSOR_1, "Fn Fal Compressor 1"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_COMPRESSOR_2, "Fn Fal Compressor 2"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_COMPRESSOR_3, "Fn Fal Compressor 3"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_CONDENSER_1, "Fn Fal Condenser 1"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_CONDENSER_2, "Fn Fal Condenser 2"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_CONDENSER_3, "Fn Fal Condenser 3"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_DOWNGRADER, "Fn Fal Downgrader"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_GENERATOR_TIER3, "Fn Fal Generator Tier3"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_GENERATOR_TIER4, "Fn Fal Generator Tier4"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_GENERATOR_TIER5, "Fn Fal Generator Tier5"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_GENERATOR_TIER6, "Fn Fal Generator Tier6"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_GENERATOR_TIER7, "Fn Fal Generator Tier7"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_GENERATOR_TIER8, "Fn Fal Generator Tier8"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_RECYCLER_1, "Fn Fal Recycler 1"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_RECYCLER_2, "Fn Fal Recycler 2"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_RECYCLER_3, "Fn Fal Recycler 3"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_TRANSFORMER_1, "Fn Fal Transformer 1"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_TRANSFORMER_2, "Fn Fal Transformer 2"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_FAL_TRANSFORMER_3, "Fn Fal Transformer 3"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_ACHILLES_HEEL, "Fn Gem Achilles Heel"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_ADAMANTINE, "Fn Gem Adamantine"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_ALTAR, "Fn Gem Altar"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_ARMOR_IMPAIR, "Fn Gem Armor Impair"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_ARROW_AVERT, "Fn Gem Arrow Avert"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_ATROPHY, "Fn Gem Atrophy"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_AVENGE, "Fn Gem Avenge"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_AWAKEN, "Fn Gem Awaken"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_AXETHROWIE, "Fn Gem Axethrowie"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_BANE, "Fn Gem Bane"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_BERSERK, "Fn Gem Berserk"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_BLEMISHED_UNBIND, "Fn Gem Blemished Unbind"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_BLINDBIND, "Fn Gem Blindbind"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_CELERITY, "Fn Gem Celerity"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_DAMAGED_UNBIND, "Fn Gem Damaged Unbind"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_DAMNATION, "Fn Gem Damnation"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_DEBERSERK, "Fn Gem Deberserk"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_DECEPTION, "Fn Gem Deception"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_DECREPIT, "Fn Gem Decrepit"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_DISARM, "Fn Gem Disarm"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_DISARMOR, "Fn Gem Disarmor"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_DISRUPTED, "Fn Gem Disrupted"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_GEM_DOWNGRADER, "Fn Gem Downgrader"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_DOWNGRADE_DISPLAY_ITEM, "Fn Gem Downgrade Display Item"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_FINE_JASPER_CRAFTING, "Fn Gem Fine Jasper Crafting"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_FLAWLESS_UNBIND, "Fn Gem Flawless Unbind"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_GUARDIAN, "Fn Gem Guardian"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_HASTY, "Fn Gem Hasty"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_IMPOSTOR, "Fn Gem Impostor"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_INFERNO, "Fn Gem Inferno"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_LIFESTEAL, "Fn Gem Lifesteal"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_LOOT, "Fn Gem Loot"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_PARRY, "Fn Gem Parry"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_PRECIOUS_UNBIND, "Fn Gem Precious Unbind"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_PSYCHOKINESIS, "Fn Gem Psychokinesis"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_RETALIATE, "Fn Gem Retaliate"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_SEDATE, "Fn Gem Sedate"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_SHOCKWAVE, "Fn Gem Shockwave"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_SMOKE_CRIMINAL, "Fn Gem Smoke Criminal"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_STOUT, "Fn Gem Stout"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_TELEPATHY, "Fn Gem Telepathy"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_THORN_AWAY, "Fn Gem Thorn Away"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_THUNDER, "Fn Gem Thunder"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_TRI_SWORD, "Fn Gem Tri Sword"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_GEM_UPGRADER, "Fn Gem Upgrader"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEM_UPGRADES_DISPLAY_ITEM, "Fn Gem Upgrades Display Item"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_AGILITY_RUNE, "Fn Magical Items Agility Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_CLOUD_RUNE, "Fn Magical Items Cloud Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_HEART_RUNE, "Fn Magical Items Heart Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_ICE_RUNE, "Fn Magical Items Ice Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_INTELLECT_RUNE, "Fn Magical Items Intellect Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_LINGER_RUNE, "Fn Magical Items Linger Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_PESTILENCE_RUNE, "Fn Magical Items Pestilence Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_POWER_RUNE, "Fn Magical Items Power Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_SPARKLING_RUNE, "Fn Magical Items Sparkling Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_SPIRAL_FIRE_RUNE, "Fn Magical Items Spiral Fire Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_SPIRIT_RUNE, "Fn Magical Items Spirit Rune"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAGICAL_ITEMS_UNBIND_RUNE, "Fn Magical Items Unbind Rune"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId blankRune = catalogId(catalog, "blank_rune");
        SlimefunItemId emerald = catalogId(catalog, "synthetic_emerald");
        // Generators tier 3+ chain from previous tier + power component
        recipes.register(new SlimefunRecipe(FN_FAL_GENERATOR_TIER3, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(UpstreamFnMaterials.FN_FAL_GENERATOR_TIER2, UpstreamFnMaterials.FN_MACHINERY_POWER_COMPONENT)));
        recipes.register(new SlimefunRecipe(FN_FAL_GENERATOR_TIER4, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(FN_FAL_GENERATOR_TIER3, UpstreamFnMaterials.FN_MACHINERY_POWER_COMPONENT)));
        recipes.register(new SlimefunRecipe(FN_FAL_GENERATOR_TIER5, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(FN_FAL_GENERATOR_TIER4, UpstreamFnMaterials.FN_MACHINERY_POWER_COMPONENT)));
        recipes.register(new SlimefunRecipe(FN_FAL_GENERATOR_TIER6, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(FN_FAL_GENERATOR_TIER5, UpstreamFnMaterials.FN_MACHINERY_POWER_COMPONENT)));
        recipes.register(new SlimefunRecipe(FN_FAL_GENERATOR_TIER7, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(FN_FAL_GENERATOR_TIER6, UpstreamFnMaterials.FN_MACHINERY_POWER_COMPONENT)));
        recipes.register(new SlimefunRecipe(FN_FAL_GENERATOR_TIER8, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(FN_FAL_GENERATOR_TIER7, UpstreamFnMaterials.FN_MACHINERY_POWER_COMPONENT)));

        // Machines — basic/high-tech blocks + motor (simplified assembly patterns)
        for (SlimefunItemId machine : List.of(
                FN_FAL_TRANSFORMER_1,
                FN_FAL_COMPRESSOR_1,
                FN_FAL_CONDENSER_1,
                FN_FAL_RECYCLER_1,
                FN_FAL_DOWNGRADER,
                FN_BLOCK_BREAKER_I,
                FN_BLOCK_ROTATOR,
                FN_AUTO_LADDER)) {
            recipes.register(new SlimefunRecipe(machine, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_MACHINERY_BASIC_MACHINE_BLOCK, motor)));
        }
        for (SlimefunItemId machine : List.of(FN_FAL_TRANSFORMER_2, FN_FAL_COMPRESSOR_2, FN_FAL_CONDENSER_2, FN_FAL_RECYCLER_2, FN_BLOCK_BREAKER_II)) {
            recipes.register(new SlimefunRecipe(machine, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_MACHINERY_HIGHTECH_MACHINE_BLOCK, motor)));
        }
        for (SlimefunItemId machine : List.of(FN_FAL_TRANSFORMER_3, FN_FAL_COMPRESSOR_3, FN_FAL_CONDENSER_3, FN_FAL_RECYCLER_3, FN_BLOCK_BREAKER_III)) {
            recipes.register(new SlimefunRecipe(machine, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_MACHINERY_REINFORCED_CASING, motor)));
        }
        recipes.register(new SlimefunRecipe(FN_GEM_ALTAR, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(UpstreamFnMaterials.FN_MACHINERY_HIGHTECH_MACHINE_BLOCK, emerald)));
        recipes.register(new SlimefunRecipe(FN_GEM_UPGRADER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_GEM_ALTAR)));
        recipes.register(new SlimefunRecipe(FN_GEM_DOWNGRADER, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_GEM_ALTAR)));
        for (SlimefunItemId gem : allGems()) {
            recipes.register(new SlimefunRecipe(gem, RecipeType.ANCIENT_ALTAR, List.of(emerald, blankRune)));
        }
        for (SlimefunItemId rune : allMagicalRunes()) {
            recipes.register(new SlimefunRecipe(rune, RecipeType.ANCIENT_ALTAR, List.of(blankRune, blankRune)));
        }
    }

    public static List<SlimefunItemId> allGemIds() {
        return allGems();
    }

    public static List<SlimefunItemId> allRuneIds() {
        return allMagicalRunes();
    }

    private static List<SlimefunItemId> allGems() {
        return List.of(
                FN_GEM_ACHILLES_HEEL,
                FN_GEM_ADAMANTINE,
                FN_GEM_ARMOR_IMPAIR,
                FN_GEM_ARROW_AVERT,
                FN_GEM_ATROPHY,
                FN_GEM_AVENGE,
                FN_GEM_AWAKEN,
                FN_GEM_AXETHROWIE,
                FN_GEM_BANE,
                FN_GEM_BERSERK,
                FN_GEM_BLEMISHED_UNBIND,
                FN_GEM_BLINDBIND,
                FN_GEM_CELERITY,
                FN_GEM_DAMAGED_UNBIND,
                FN_GEM_DAMNATION,
                FN_GEM_DEBERSERK,
                FN_GEM_DECEPTION,
                FN_GEM_DECREPIT,
                FN_GEM_DISARM,
                FN_GEM_DISARMOR,
                FN_GEM_DISRUPTED,
                FN_GEM_DOWNGRADE_DISPLAY_ITEM,
                FN_GEM_FINE_JASPER_CRAFTING,
                FN_GEM_FLAWLESS_UNBIND,
                FN_GEM_GUARDIAN,
                FN_GEM_HASTY,
                FN_GEM_IMPOSTOR,
                FN_GEM_INFERNO,
                FN_GEM_LIFESTEAL,
                FN_GEM_LOOT,
                FN_GEM_PARRY,
                FN_GEM_PRECIOUS_UNBIND,
                FN_GEM_PSYCHOKINESIS,
                FN_GEM_RETALIATE,
                FN_GEM_SEDATE,
                FN_GEM_SHOCKWAVE,
                FN_GEM_SMOKE_CRIMINAL,
                FN_GEM_STOUT,
                FN_GEM_TELEPATHY,
                FN_GEM_THORN_AWAY,
                FN_GEM_THUNDER,
                FN_GEM_TRI_SWORD,
                FN_GEM_UPGRADES_DISPLAY_ITEM
        );
    }

    private static List<SlimefunItemId> allMagicalRunes() {
        return List.of(
                FN_MAGICAL_ITEMS_AGILITY_RUNE,
                FN_MAGICAL_ITEMS_CLOUD_RUNE,
                FN_MAGICAL_ITEMS_HEART_RUNE,
                FN_MAGICAL_ITEMS_ICE_RUNE,
                FN_MAGICAL_ITEMS_INTELLECT_RUNE,
                FN_MAGICAL_ITEMS_LINGER_RUNE,
                FN_MAGICAL_ITEMS_PESTILENCE_RUNE,
                FN_MAGICAL_ITEMS_POWER_RUNE,
                FN_MAGICAL_ITEMS_SPARKLING_RUNE,
                FN_MAGICAL_ITEMS_SPIRAL_FIRE_RUNE,
                FN_MAGICAL_ITEMS_SPIRIT_RUNE,
                FN_MAGICAL_ITEMS_UNBIND_RUNE
        );
    }

    private static SlimefunItemId catalogId(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id)
                .orElseThrow(() -> new IllegalStateException("missing catalog ingredient: " + id))
                .id();
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FNAmplifications.MOD_ID, path);
    }
}

