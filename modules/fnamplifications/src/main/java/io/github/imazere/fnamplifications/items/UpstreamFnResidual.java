package io.github.imazere.fnamplifications.items;

import java.util.List;

import io.github.imazere.fnamplifications.FNAmplifications;
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/**
 * Residual FN-FAL Amplifications catalog from public {@code FNAmpItems} stack IDs
 * registered via RegisterStaffs / Quiver / Sticks / MaterialGenerators / PowerXpansion /
 * Gears / Tools / FnScrapRecipes / FnMagicAltar / FnMysteryStickAltar.
 */
public final class UpstreamFnResidual {
    public static final int ITEM_COUNT = 96;

    public static final SlimefunItemId FN_GEAR_BOOTS = id("fn_gear_boots");
    public static final SlimefunItemId FN_GEAR_CHESTPLATE = id("fn_gear_chestplate");
    public static final SlimefunItemId FN_GEAR_HELMET = id("fn_gear_helmet");
    public static final SlimefunItemId FN_GEAR_LEGGINGS = id("fn_gear_leggings");
    public static final SlimefunItemId FN_HOE_5X5 = id("fn_hoe_5x5");
    public static final SlimefunItemId FN_HOE_5X5_AUTO_PLANT = id("fn_hoe_5x5_auto_plant");
    public static final SlimefunItemId FN_ORIENT_PEARL = id("fn_orient_pearl");
    public static final SlimefunItemId FN_THROWABLE_TORCH = id("fn_throwable_torch");
    public static final SlimefunItemId FN_JUKEBOX_I = id("fn_jukebox_i");
    public static final SlimefunItemId FN_JUKEBOX_II = id("fn_jukebox_ii");
    public static final SlimefunItemId FN_JUKEBOX_III = id("fn_jukebox_iii");
    public static final SlimefunItemId FN_MAT_GEN_UPGRADES_FAST_PRODUCE = id("fn_mat_gen_upgrades_fast_produce");
    public static final SlimefunItemId FN_MAT_GEN_UPGRADES_REPAIR_ITEM = id("fn_mat_gen_upgrades_repair_item");
    public static final SlimefunItemId FN_MYSTERY_STICK_1 = id("fn_mystery_stick_1");
    public static final SlimefunItemId FN_MYSTERY_STICK_2 = id("fn_mystery_stick_2");
    public static final SlimefunItemId FN_MYSTERY_STICK_3 = id("fn_mystery_stick_3");
    public static final SlimefunItemId FN_MYSTERY_STICK_4 = id("fn_mystery_stick_4");
    public static final SlimefunItemId FN_MYSTERY_STICK_5 = id("fn_mystery_stick_5");
    public static final SlimefunItemId FN_MYSTERY_STICK_6 = id("fn_mystery_stick_6");
    public static final SlimefunItemId FN_MYSTERY_STICK_7 = id("fn_mystery_stick_7");
    public static final SlimefunItemId FN_MYSTERY_STICK_8 = id("fn_mystery_stick_8");
    public static final SlimefunItemId FN_MYSTERY_STICK_9 = id("fn_mystery_stick_9");
    public static final SlimefunItemId FN_MYSTERY_STICK_10 = id("fn_mystery_stick_10");
    public static final SlimefunItemId FN_MYSTERY_STICK_11 = id("fn_mystery_stick_11");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R1 = id("fn_power_xpansion_power_r1");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R2 = id("fn_power_xpansion_power_r2");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R3 = id("fn_power_xpansion_power_r3");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R4 = id("fn_power_xpansion_power_r4");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R5 = id("fn_power_xpansion_power_r5");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R6 = id("fn_power_xpansion_power_r6");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R7 = id("fn_power_xpansion_power_r7");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R8 = id("fn_power_xpansion_power_r8");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R9 = id("fn_power_xpansion_power_r9");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R10 = id("fn_power_xpansion_power_r10");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R11 = id("fn_power_xpansion_power_r11");
    public static final SlimefunItemId FN_POWER_XPANSION_POWER_R12 = id("fn_power_xpansion_power_r12");
    public static final SlimefunItemId FN_QUIVER = id("fn_quiver");
    public static final SlimefunItemId FN_SPECTRAL_QUIVER = id("fn_spectral_quiver");
    public static final SlimefunItemId FN_UPGRADED_QUIVER = id("fn_upgraded_quiver");
    public static final SlimefunItemId FN_UPGRADED_SPECTRAL_QUIVER = id("fn_upgraded_spectral_quiver");
    public static final SlimefunItemId FN_STAFF_AIR_STRIDER = id("fn_staff_air_strider");
    public static final SlimefunItemId FN_STAFF_AWARENESS = id("fn_staff_awareness");
    public static final SlimefunItemId FN_STAFF_COBWEB = id("fn_staff_cobweb");
    public static final SlimefunItemId FN_STAFF_CONFUSION = id("fn_staff_confusion");
    public static final SlimefunItemId FN_STAFF_DEEPFREEZE = id("fn_staff_deepfreeze");
    public static final SlimefunItemId FN_STAFF_EXPLOSION = id("fn_staff_explosion");
    public static final SlimefunItemId FN_STAFF_FANGS = id("fn_staff_fangs");
    public static final SlimefunItemId FN_STAFF_FORCE = id("fn_staff_force");
    public static final SlimefunItemId FN_STAFF_GRAVITY = id("fn_staff_gravity");
    public static final SlimefunItemId FN_STAFF_HEALING = id("fn_staff_healing");
    public static final SlimefunItemId FN_STAFF_HELLFIRE = id("fn_staff_hellfire");
    public static final SlimefunItemId FN_STAFF_INVI = id("fn_staff_invi");
    public static final SlimefunItemId FN_STAFF_INVULNERABILITY = id("fn_staff_invulnerability");
    public static final SlimefunItemId FN_STAFF_LOCOMOTION = id("fn_staff_locomotion");
    public static final SlimefunItemId FN_STAFF_MINERALS = id("fn_staff_minerals");
    public static final SlimefunItemId FN_STAFF_MUSTER = id("fn_staff_muster");
    public static final SlimefunItemId FN_STAFF_SKULLS = id("fn_staff_skulls");
    public static final SlimefunItemId FN_STAFF_STALLION = id("fn_staff_stallion");
    public static final SlimefunItemId FN_STAFF_TP = id("fn_staff_tp");
    public static final SlimefunItemId FMG_GENERATOR_AMETHYST = id("fmg_generator_amethyst");
    public static final SlimefunItemId FMG_GENERATOR_AMETHYST_BROKEN = id("fmg_generator_amethyst_broken");
    public static final SlimefunItemId FMG_GENERATOR_BONE = id("fmg_generator_bone");
    public static final SlimefunItemId FMG_GENERATOR_BONE_BROKEN = id("fmg_generator_bone_broken");
    public static final SlimefunItemId FMG_GENERATOR_CLAY = id("fmg_generator_clay");
    public static final SlimefunItemId FMG_GENERATOR_CLAY_BROKEN = id("fmg_generator_clay_broken");
    public static final SlimefunItemId FMG_GENERATOR_DIAMOND = id("fmg_generator_diamond");
    public static final SlimefunItemId FMG_GENERATOR_DIAMOND_BROKEN = id("fmg_generator_diamond_broken");
    public static final SlimefunItemId FMG_GENERATOR_DIRT = id("fmg_generator_dirt");
    public static final SlimefunItemId FMG_GENERATOR_DIRT_BROKEN = id("fmg_generator_dirt_broken");
    public static final SlimefunItemId FMG_GENERATOR_EMERALD = id("fmg_generator_emerald");
    public static final SlimefunItemId FMG_GENERATOR_EMERALD_BROKEN = id("fmg_generator_emerald_broken");
    public static final SlimefunItemId FMG_GENERATOR_HONEYCOMB = id("fmg_generator_honeycomb");
    public static final SlimefunItemId FMG_GENERATOR_HONEYCOMB_BROKEN = id("fmg_generator_honeycomb_broken");
    public static final SlimefunItemId FMG_GENERATOR_MULTIBLOCK = id("fmg_generator_multiblock");
    public static final SlimefunItemId FMG_GENERATOR_QUARTZ = id("fmg_generator_quartz");
    public static final SlimefunItemId FMG_GENERATOR_QUARTZ_BROKEN = id("fmg_generator_quartz_broken");
    public static final SlimefunItemId FMG_GENERATOR_TERRACOTTA = id("fmg_generator_terracotta");
    public static final SlimefunItemId FMG_GENERATOR_TERRACOTTA_BROKEN = id("fmg_generator_terracotta_broken");
    public static final SlimefunItemId FMG_GENERATOR_WARPED = id("fmg_generator_warped");
    public static final SlimefunItemId FMG_GENERATOR_WARPED_BROKEN = id("fmg_generator_warped_broken");
    public static final SlimefunItemId FN_MACHINERY_BRASS_PLATING = id("fn_machinery_brass_plating");
    public static final SlimefunItemId FN_MACHINERY_COMPONENT_PART_SCRAP = id("fn_machinery_component_part_scrap");
    public static final SlimefunItemId FN_MACHINERY_COMPRESSOR_PART = id("fn_machinery_compressor_part");
    public static final SlimefunItemId FN_MACHINERY_CONDENSER_PART = id("fn_machinery_condenser_part");
    public static final SlimefunItemId FN_MACHINERY_DIAMOND_PLATING = id("fn_machinery_diamond_plating");
    public static final SlimefunItemId FN_MACHINERY_DOWNGRADER_PART = id("fn_machinery_downgrader_part");
    public static final SlimefunItemId FN_MACHINERY_FUNNEL_PART = id("fn_machinery_funnel_part");
    public static final SlimefunItemId FN_MACHINERY_FUNNEL_PART_SCRAP = id("fn_machinery_funnel_part_scrap");
    public static final SlimefunItemId FN_MACHINERY_GEAR_PART_SCRAP = id("fn_machinery_gear_part_scrap");
    public static final SlimefunItemId FN_MACHINERY_MOTOR_SWITCH_SCRAP = id("fn_machinery_motor_switch_scrap");
    public static final SlimefunItemId FN_MACHINERY_POWER_COMPONENT_SCRAP = id("fn_machinery_power_component_scrap");
    public static final SlimefunItemId FN_MACHINERY_RECYCLER_PART = id("fn_machinery_recycler_part");
    public static final SlimefunItemId FN_MACHINERY_THREAD_PART = id("fn_machinery_thread_part");
    public static final SlimefunItemId FN_MACHINERY_THREAD_PART_SCRAP = id("fn_machinery_thread_part_scrap");
    public static final SlimefunItemId FN_MAGIC_ALTAR = id("fn_magic_altar");
    public static final SlimefunItemId FN_STICK_ALTAR = id("fn_stick_altar");

    private UpstreamFnResidual() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEAR_BOOTS, "Fn Gear Boots"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEAR_CHESTPLATE, "Fn Gear Chestplate"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEAR_HELMET, "Fn Gear Helmet"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_GEAR_LEGGINGS, "Fn Gear Leggings"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_HOE_5X5, "Fn Hoe 5x5"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_HOE_5X5_AUTO_PLANT, "Fn Hoe 5x5 Auto Plant"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_ORIENT_PEARL, "Fn Orient Pearl"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_THROWABLE_TORCH, "Fn Throwable Torch"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_JUKEBOX_I, "Fn Jukebox I"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_JUKEBOX_II, "Fn Jukebox II"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_JUKEBOX_III, "Fn Jukebox III"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAT_GEN_UPGRADES_FAST_PRODUCE, "Fn Mat Gen Upgrades Fast Produce"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MAT_GEN_UPGRADES_REPAIR_ITEM, "Fn Mat Gen Upgrades Repair Item"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_1, "Fn Mystery Stick 1"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_2, "Fn Mystery Stick 2"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_3, "Fn Mystery Stick 3"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_4, "Fn Mystery Stick 4"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_5, "Fn Mystery Stick 5"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_6, "Fn Mystery Stick 6"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_7, "Fn Mystery Stick 7"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_8, "Fn Mystery Stick 8"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_9, "Fn Mystery Stick 9"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_10, "Fn Mystery Stick 10"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MYSTERY_STICK_11, "Fn Mystery Stick 11"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R1, "Fn Power Xpansion Power R1"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R2, "Fn Power Xpansion Power R2"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R3, "Fn Power Xpansion Power R3"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R4, "Fn Power Xpansion Power R4"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R5, "Fn Power Xpansion Power R5"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R6, "Fn Power Xpansion Power R6"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R7, "Fn Power Xpansion Power R7"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R8, "Fn Power Xpansion Power R8"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R9, "Fn Power Xpansion Power R9"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R10, "Fn Power Xpansion Power R10"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R11, "Fn Power Xpansion Power R11"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_POWER_XPANSION_POWER_R12, "Fn Power Xpansion Power R12"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_QUIVER, "Fn Quiver"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_SPECTRAL_QUIVER, "Fn Spectral Quiver"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_UPGRADED_QUIVER, "Fn Upgraded Quiver"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_UPGRADED_SPECTRAL_QUIVER, "Fn Upgraded Spectral Quiver"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_AIR_STRIDER, "Fn Staff Air Strider"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_AWARENESS, "Fn Staff Awareness"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_COBWEB, "Fn Staff Cobweb"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_CONFUSION, "Fn Staff Confusion"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_DEEPFREEZE, "Fn Staff Deepfreeze"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_EXPLOSION, "Fn Staff Explosion"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_FANGS, "Fn Staff Fangs"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_FORCE, "Fn Staff Force"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_GRAVITY, "Fn Staff Gravity"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_HEALING, "Fn Staff Healing"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_HELLFIRE, "Fn Staff Hellfire"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_INVI, "Fn Staff Invi"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_INVULNERABILITY, "Fn Staff Invulnerability"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_LOCOMOTION, "Fn Staff Locomotion"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_MINERALS, "Fn Staff Minerals"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_MUSTER, "Fn Staff Muster"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_SKULLS, "Fn Staff Skulls"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_STALLION, "Fn Staff Stallion"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_STAFF_TP, "Fn Staff TP"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_AMETHYST, "Fmg Generator Amethyst"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_AMETHYST_BROKEN, "Fmg Generator Amethyst Broken"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_BONE, "Fmg Generator Bone"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_BONE_BROKEN, "Fmg Generator Bone Broken"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_CLAY, "Fmg Generator Clay"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_CLAY_BROKEN, "Fmg Generator Clay Broken"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_DIAMOND, "Fmg Generator Diamond"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_DIAMOND_BROKEN, "Fmg Generator Diamond Broken"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_DIRT, "Fmg Generator Dirt"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_DIRT_BROKEN, "Fmg Generator Dirt Broken"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_EMERALD, "Fmg Generator Emerald"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_EMERALD_BROKEN, "Fmg Generator Emerald Broken"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_HONEYCOMB, "Fmg Generator Honeycomb"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_HONEYCOMB_BROKEN, "Fmg Generator Honeycomb Broken"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_MULTIBLOCK, "Fmg Generator Multiblock"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_QUARTZ, "Fmg Generator Quartz"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_QUARTZ_BROKEN, "Fmg Generator Quartz Broken"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_TERRACOTTA, "Fmg Generator Terracotta"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_TERRACOTTA_BROKEN, "Fmg Generator Terracotta Broken"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_WARPED, "Fmg Generator Warped"));
        bridge.registerBoundMachine(items, new SlimefunItem(FMG_GENERATOR_WARPED_BROKEN, "Fmg Generator Warped Broken"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_BRASS_PLATING, "Fn Machinery Brass Plating"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_COMPONENT_PART_SCRAP, "Fn Machinery Component Part Scrap"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_COMPRESSOR_PART, "Fn Machinery Compressor Part"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_CONDENSER_PART, "Fn Machinery Condenser Part"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_DIAMOND_PLATING, "Fn Machinery Diamond Plating"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_DOWNGRADER_PART, "Fn Machinery Downgrader Part"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_FUNNEL_PART, "Fn Machinery Funnel Part"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_FUNNEL_PART_SCRAP, "Fn Machinery Funnel Part Scrap"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_GEAR_PART_SCRAP, "Fn Machinery Gear Part Scrap"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_MOTOR_SWITCH_SCRAP, "Fn Machinery Motor Switch Scrap"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_POWER_COMPONENT_SCRAP, "Fn Machinery Power Component Scrap"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_RECYCLER_PART, "Fn Machinery Recycler Part"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_THREAD_PART, "Fn Machinery Thread Part"));
        bridge.registerBoundItem(items, new SlimefunItem(FN_MACHINERY_THREAD_PART_SCRAP, "Fn Machinery Thread Part Scrap"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_MAGIC_ALTAR, "Fn Magic Altar"));
        bridge.registerBoundMachine(items, new SlimefunItem(FN_STICK_ALTAR, "Fn Stick Altar"));
    }

    public static void registerRecipes(RecipeRegistry recipes, IngredientCatalog catalog) {
        SlimefunItemId motor = catalogId(catalog, "electric_motor");
        SlimefunItemId blankRune = catalogId(catalog, "blank_rune");
        // Simplified crafts — full upstream recipes depend on assembly/scrap runtime.
        for (SlimefunItemId scrap : scrapParts()) {
            recipes.register(new SlimefunRecipe(scrap, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_METAL_SCRAPS)));
        }
        for (SlimefunItemId part : machineParts()) {
            recipes.register(new SlimefunRecipe(part, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_MACHINERY_MACHINE_PART, motor)));
        }
        recipes.register(new SlimefunRecipe(FN_MACHINERY_BRASS_PLATING, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(UpstreamFnMaterials.FN_MACHINERY_ALUMINUM_PLATING)));
        recipes.register(new SlimefunRecipe(FN_MACHINERY_DIAMOND_PLATING, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(UpstreamFnMaterials.FN_MACHINERY_GOLD_PLATING)));
        recipes.register(new SlimefunRecipe(FN_MAGIC_ALTAR, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(UpstreamFnMaterials.FN_MACHINERY_HIGHTECH_MACHINE_BLOCK, blankRune)));
        recipes.register(new SlimefunRecipe(FN_STICK_ALTAR, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(FN_MAGIC_ALTAR, blankRune)));
        recipes.register(new SlimefunRecipe(FN_JUKEBOX_I, RecipeType.ENHANCED_CRAFTING_TABLE,
                List.of(UpstreamFnMaterials.FN_MACHINERY_BASIC_MACHINE_BLOCK, motor)));
        recipes.register(new SlimefunRecipe(FN_JUKEBOX_II, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_JUKEBOX_I, motor)));
        recipes.register(new SlimefunRecipe(FN_JUKEBOX_III, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(FN_JUKEBOX_II, motor)));
        SlimefunItemId prev = null;
        for (SlimefunItemId tier : powerXpansion()) {
            if (prev == null) {
                recipes.register(new SlimefunRecipe(tier, RecipeType.ENHANCED_CRAFTING_TABLE,
                        List.of(UpstreamFnMaterials.FN_FAL_GENERATOR_TIER1, UpstreamFnMaterials.FN_MACHINERY_POWER_COMPONENT)));
            } else {
                recipes.register(new SlimefunRecipe(tier, RecipeType.ENHANCED_CRAFTING_TABLE,
                        List.of(prev, UpstreamFnMaterials.FN_MACHINERY_POWER_COMPONENT)));
            }
            prev = tier;
        }
        for (SlimefunItemId gen : materialGenerators()) {
            recipes.register(new SlimefunRecipe(gen, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_MACHINERY_BASIC_MACHINE_BLOCK, motor)));
        }
        for (SlimefunItemId upgrade : List.of(FN_MAT_GEN_UPGRADES_FAST_PRODUCE, FN_MAT_GEN_UPGRADES_REPAIR_ITEM)) {
            recipes.register(new SlimefunRecipe(upgrade, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_MACHINERY_GEAR_PART, motor)));
        }
        for (SlimefunItemId gear : gears()) {
            recipes.register(new SlimefunRecipe(gear, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_MACHINERY_GEAR_PART, blankRune)));
        }
        for (SlimefunItemId staff : staffs()) {
            recipes.register(new SlimefunRecipe(staff, RecipeType.ANCIENT_ALTAR, List.of(blankRune, blankRune)));
        }
        for (SlimefunItemId quiver : quivers()) {
            recipes.register(new SlimefunRecipe(quiver, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_MACHINERY_BASIC_MACHINE_BLOCK)));
        }
        for (SlimefunItemId stick : mysterySticks()) {
            recipes.register(new SlimefunRecipe(stick, RecipeType.ANCIENT_ALTAR, List.of(blankRune)));
        }
        for (SlimefunItemId tool : List.of(FN_HOE_5X5, FN_HOE_5X5_AUTO_PLANT, FN_ORIENT_PEARL, FN_THROWABLE_TORCH)) {
            recipes.register(new SlimefunRecipe(tool, RecipeType.ENHANCED_CRAFTING_TABLE,
                    List.of(UpstreamFnMaterials.FN_MACHINERY_MACHINE_PART, motor)));
        }
    }

    public static List<SlimefunItemId> allStaffIds() {
        return staffs();
    }

    public static List<SlimefunItemId> allQuiverIds() {
        return quivers();
    }

    public static List<SlimefunItemId> allMysteryStickIds() {
        return mysterySticks();
    }

    public static List<SlimefunItemId> allGearIds() {
        return gears();
    }

    public static List<SlimefunItemId> allMaterialGeneratorIds() {
        return materialGenerators();
    }

    public static List<SlimefunItemId> allPowerExpansionIds() {
        return powerXpansion();
    }

    private static List<SlimefunItemId> scrapParts() {
        return List.of(
                FN_MACHINERY_COMPONENT_PART_SCRAP,
                FN_MACHINERY_FUNNEL_PART_SCRAP,
                FN_MACHINERY_GEAR_PART_SCRAP,
                FN_MACHINERY_MOTOR_SWITCH_SCRAP,
                FN_MACHINERY_POWER_COMPONENT_SCRAP,
                FN_MACHINERY_THREAD_PART_SCRAP
        );
    }

    private static List<SlimefunItemId> machineParts() {
        return List.of(
                FN_MACHINERY_COMPRESSOR_PART,
                FN_MACHINERY_CONDENSER_PART,
                FN_MACHINERY_DOWNGRADER_PART,
                FN_MACHINERY_FUNNEL_PART,
                FN_MACHINERY_RECYCLER_PART,
                FN_MACHINERY_THREAD_PART
        );
    }

    private static List<SlimefunItemId> powerXpansion() {
        return List.of(
                FN_POWER_XPANSION_POWER_R1,
                FN_POWER_XPANSION_POWER_R2,
                FN_POWER_XPANSION_POWER_R3,
                FN_POWER_XPANSION_POWER_R4,
                FN_POWER_XPANSION_POWER_R5,
                FN_POWER_XPANSION_POWER_R6,
                FN_POWER_XPANSION_POWER_R7,
                FN_POWER_XPANSION_POWER_R8,
                FN_POWER_XPANSION_POWER_R9,
                FN_POWER_XPANSION_POWER_R10,
                FN_POWER_XPANSION_POWER_R11,
                FN_POWER_XPANSION_POWER_R12
        );
    }

    private static List<SlimefunItemId> materialGenerators() {
        return List.of(
                FMG_GENERATOR_AMETHYST,
                FMG_GENERATOR_AMETHYST_BROKEN,
                FMG_GENERATOR_BONE,
                FMG_GENERATOR_BONE_BROKEN,
                FMG_GENERATOR_CLAY,
                FMG_GENERATOR_CLAY_BROKEN,
                FMG_GENERATOR_DIAMOND,
                FMG_GENERATOR_DIAMOND_BROKEN,
                FMG_GENERATOR_DIRT,
                FMG_GENERATOR_DIRT_BROKEN,
                FMG_GENERATOR_EMERALD,
                FMG_GENERATOR_EMERALD_BROKEN,
                FMG_GENERATOR_HONEYCOMB,
                FMG_GENERATOR_HONEYCOMB_BROKEN,
                FMG_GENERATOR_MULTIBLOCK,
                FMG_GENERATOR_QUARTZ,
                FMG_GENERATOR_QUARTZ_BROKEN,
                FMG_GENERATOR_TERRACOTTA,
                FMG_GENERATOR_TERRACOTTA_BROKEN,
                FMG_GENERATOR_WARPED,
                FMG_GENERATOR_WARPED_BROKEN
        );
    }

    private static List<SlimefunItemId> gears() {
        return List.of(
                FN_GEAR_BOOTS,
                FN_GEAR_CHESTPLATE,
                FN_GEAR_HELMET,
                FN_GEAR_LEGGINGS
        );
    }

    private static List<SlimefunItemId> staffs() {
        return List.of(
                FN_STAFF_AIR_STRIDER,
                FN_STAFF_AWARENESS,
                FN_STAFF_COBWEB,
                FN_STAFF_CONFUSION,
                FN_STAFF_DEEPFREEZE,
                FN_STAFF_EXPLOSION,
                FN_STAFF_FANGS,
                FN_STAFF_FORCE,
                FN_STAFF_GRAVITY,
                FN_STAFF_HEALING,
                FN_STAFF_HELLFIRE,
                FN_STAFF_INVI,
                FN_STAFF_INVULNERABILITY,
                FN_STAFF_LOCOMOTION,
                FN_STAFF_MINERALS,
                FN_STAFF_MUSTER,
                FN_STAFF_SKULLS,
                FN_STAFF_STALLION,
                FN_STAFF_TP
        );
    }

    private static List<SlimefunItemId> quivers() {
        return List.of(
                FN_QUIVER,
                FN_SPECTRAL_QUIVER,
                FN_UPGRADED_QUIVER,
                FN_UPGRADED_SPECTRAL_QUIVER
        );
    }

    private static List<SlimefunItemId> mysterySticks() {
        return List.of(
                FN_MYSTERY_STICK_1,
                FN_MYSTERY_STICK_2,
                FN_MYSTERY_STICK_3,
                FN_MYSTERY_STICK_4,
                FN_MYSTERY_STICK_5,
                FN_MYSTERY_STICK_6,
                FN_MYSTERY_STICK_7,
                FN_MYSTERY_STICK_8,
                FN_MYSTERY_STICK_9,
                FN_MYSTERY_STICK_10,
                FN_MYSTERY_STICK_11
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
