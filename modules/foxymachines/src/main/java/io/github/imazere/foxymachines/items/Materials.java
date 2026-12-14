package io.github.imazere.foxymachines.items;

import java.util.List;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.slimefun.api.item.ItemRegistry;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;
import io.github.imazere.slimefun.bridge.item.MinecraftItemBridge;

/** FoxyMachines materials — first-slice deepen IDs plus upstream craft mats. */
public final class Materials {
    public static final SlimefunItemId SCHEMATIC = id("schematic");
    public static final SlimefunItemId IMPROVEMENT_CORE = id("improvement_core");
    public static final SlimefunItemId WIRELESS_TRANSMITTER = id("wireless_transmitter");
    public static final SlimefunItemId ELECTRIC_MOTOR_FRAME = id("electric_motor_frame");
    public static final SlimefunItemId HEAT_COIL = id("heat_coil");
    public static final SlimefunItemId STABILITY_CRYSTAL = id("stability_crystal");
    public static final SlimefunItemId BOOSTED_INGOT = id("boosted_ingot");
    public static final SlimefunItemId IMPROVED_PART = id("improved_part");

    public static final SlimefunItemId REINFORCED_STRING = id("reinforced_string");
    public static final SlimefunItemId STABILIZED_BLISTERING_BLOCK = id("stabilized_blistering_block");
    public static final SlimefunItemId DAMIENIUM = id("damienium");
    public static final SlimefunItemId DEMONIC_INGOT = id("demonic_ingot");
    public static final SlimefunItemId DEMONIC_PLATE = id("demonic_plate");
    public static final SlimefunItemId SWEET_INGOT = id("sweet_ingot");
    public static final SlimefunItemId SWEETENED_SWEET_INGOT = id("sweetened_sweet_ingot");
    public static final SlimefunItemId MAGIC_LUMP_4 = id("magic_lump_4");
    public static final SlimefunItemId MAGIC_LUMP_5 = id("magic_lump_5");
    public static final SlimefunItemId CURSED_SHARD = id("cursed_shard");
    public static final SlimefunItemId CELESTIAL_SHARD = id("celestial_shard");
    public static final SlimefunItemId EQUANIMOUS_GEM = id("equanimous_gem");
    public static final SlimefunItemId AQUATIC_NETHERITE_INGOT = id("aquatic_netherite_ingot");
    public static final SlimefunItemId BLOOD = id("blood");
    public static final SlimefunItemId BUCKET_OF_BLOOD = id("bucket_of_blood");
    public static final SlimefunItemId BLOOD_INFUSED_SKULL = id("blood_infused_skull");
    public static final SlimefunItemId HUMAN_SKULL = id("human_skull");
    public static final SlimefunItemId CURSED_RABBIT_PAW = id("cursed_rabbit_paw");
    public static final SlimefunItemId PURE_BONE_DUST = id("pure_bone_dust");
    public static final SlimefunItemId PURIFIED_BONE = id("purified_bone");
    public static final SlimefunItemId UNHOLY_WITHER_SKELETON_BONE = id("unholy_wither_skeleton_bone");
    public static final SlimefunItemId PIXIE_DUST = id("pixie_dust");
    public static final SlimefunItemId PIXIE_QUEEN_HEART = id("pixie_queen_heart");
    public static final SlimefunItemId MAGMA_ESSENCE = id("magma_essence");
    public static final SlimefunItemId NUCLEAR_SALT = id("nuclear_salt");
    public static final SlimefunItemId TROPICAL_FISH_SCALE = id("tropical_fish_scale");
    public static final SlimefunItemId POLAR_FOX_HIDE = id("polar_fox_hide");
    public static final SlimefunItemId PARROT_FEATHER = id("parrot_feather");
    public static final SlimefunItemId POSEIDONS_BLESSING = id("poseidons_blessing");
    public static final SlimefunItemId COMPRESSED_SPONGE = id("compressed_sponge");
    public static final SlimefunItemId VILE_PUMPKIN = id("vile_pumpkin");
    public static final SlimefunItemId VILE_SEEDS = id("vile_seeds");
    public static final SlimefunItemId PIXIE_QUEEN_SPAWN_EGG = id("pixie_queen_spawn_egg");
    public static final SlimefunItemId HEADLESS_HORSEMAN_SPAWN_EGG = id("headless_horseman_spawn_egg");

    private Materials() {}

    public static void register(ItemRegistry items, MinecraftItemBridge bridge) {
        bridge.registerBoundItem(items, item(SCHEMATIC, "Schematic"));
        bridge.registerBoundItem(items, item(IMPROVEMENT_CORE, "Improvement Core"));
        bridge.registerBoundItem(items, item(WIRELESS_TRANSMITTER, "Wireless Transmitter"));
        bridge.registerBoundItem(items, item(ELECTRIC_MOTOR_FRAME, "Electric Motor Frame"));
        bridge.registerBoundItem(items, item(HEAT_COIL, "Heat Coil"));
        bridge.registerBoundItem(items, item(STABILITY_CRYSTAL, "Stability Crystal"));
        bridge.registerBoundItem(items, item(BOOSTED_INGOT, "Boosted Ingot"));
        bridge.registerBoundItem(items, item(IMPROVED_PART, "Improved Part"));
        bridge.registerBoundItem(items, item(REINFORCED_STRING, "Reinforced String"));
        bridge.registerBoundItem(items, item(STABILIZED_BLISTERING_BLOCK, "Stabilized Blistering Block"));
        bridge.registerBoundItem(items, item(DAMIENIUM, "Damienium"));
        bridge.registerBoundItem(items, item(DEMONIC_INGOT, "Demonic Ingot"));
        bridge.registerBoundItem(items, item(DEMONIC_PLATE, "Demonic Plate"));
        bridge.registerBoundItem(items, item(SWEET_INGOT, "Sweet Ingot"));
        bridge.registerBoundItem(items, item(SWEETENED_SWEET_INGOT, "Sweetened Sweet Ingot"));
        bridge.registerBoundItem(items, item(MAGIC_LUMP_4, "Magical Lump IV"));
        bridge.registerBoundItem(items, item(MAGIC_LUMP_5, "Magical Lump V"));
        bridge.registerBoundItem(items, item(CURSED_SHARD, "Cursed Shard"));
        bridge.registerBoundItem(items, item(CELESTIAL_SHARD, "Celestial Shard"));
        bridge.registerBoundItem(items, item(EQUANIMOUS_GEM, "Equanimous Gem"));
        bridge.registerBoundItem(items, item(AQUATIC_NETHERITE_INGOT, "Aquatic Netherite Ingot"));
        bridge.registerBoundItem(items, item(BLOOD, "Blood"));
        bridge.registerBoundItem(items, item(BUCKET_OF_BLOOD, "Bucket of Blood"));
        bridge.registerBoundItem(items, item(BLOOD_INFUSED_SKULL, "Blood Infused Skull"));
        bridge.registerBoundItem(items, item(HUMAN_SKULL, "Human Skull"));
        bridge.registerBoundItem(items, item(CURSED_RABBIT_PAW, "Cursed Rabbit Paw"));
        bridge.registerBoundItem(items, item(PURE_BONE_DUST, "Pure Bone Dust"));
        bridge.registerBoundItem(items, item(PURIFIED_BONE, "Purified Bone"));
        bridge.registerBoundItem(items, item(UNHOLY_WITHER_SKELETON_BONE, "Unholy Wither Skeleton Bone"));
        bridge.registerBoundItem(items, item(PIXIE_DUST, "Pixie Dust"));
        bridge.registerBoundItem(items, item(PIXIE_QUEEN_HEART, "Pixie Queen Heart"));
        bridge.registerBoundItem(items, item(MAGMA_ESSENCE, "Magma Essence"));
        bridge.registerBoundItem(items, item(NUCLEAR_SALT, "Nuclear Salt"));
        bridge.registerBoundItem(items, item(TROPICAL_FISH_SCALE, "Tropical Fish Scale"));
        bridge.registerBoundItem(items, item(POLAR_FOX_HIDE, "Polar Fox Hide"));
        bridge.registerBoundItem(items, item(PARROT_FEATHER, "Parrot Feather"));
        bridge.registerBoundItem(items, item(POSEIDONS_BLESSING, "Poseidon's Blessing"));
        bridge.registerBoundItem(items, item(COMPRESSED_SPONGE, "Compressed Sponge"));
        bridge.registerBoundItem(items, item(VILE_PUMPKIN, "Vile Pumpkin"));
        bridge.registerBoundItem(items, item(VILE_SEEDS, "Vile Seeds"));
        bridge.registerBoundItem(items, item(PIXIE_QUEEN_SPAWN_EGG, "Pixie Queen Spawn Egg"));
        bridge.registerBoundItem(items, item(HEADLESS_HORSEMAN_SPAWN_EGG, "Headless Horseman Spawn Egg"));
    }

    /** Port-slice deepen recipes only; upstream roster crafts live in {@link FoxyUpstreamRecipes}. */
    public static void registerRecipes(RecipeRegistry recipes) {
        recipes.register(new SlimefunRecipe(ELECTRIC_MOTOR_FRAME, RecipeType.ENHANCED_CRAFTING_TABLE, List.of(HEAT_COIL)));
        recipes.register(new SlimefunRecipe(IMPROVED_PART, Machines.IMPROVEMENT_CHAMBER_TYPE, List.of(IMPROVEMENT_CORE)));
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FoxyMachines.MOD_ID, path);
    }

    private static SlimefunItem item(SlimefunItemId itemId, String displayName) {
        return new SlimefunItem(itemId, displayName);
    }
}