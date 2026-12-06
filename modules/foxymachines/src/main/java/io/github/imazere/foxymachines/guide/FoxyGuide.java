package io.github.imazere.foxymachines.guide;

import io.github.imazere.foxymachines.FoxyMachines;
import io.github.imazere.foxymachines.items.Gear;
import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.foxymachines.items.Tools;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Guide ItemGroups + researches for FoxyMachines.
 *
 * <p>Research path ids match upstream ResearchSetup NamespacedKeys so inventory PARTIAL/MISSING
 * research rows resolve.
 */
public final class FoxyGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MATERIALS = id("guide_materials");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_GEAR = id("guide_gear");
    public static final SlimefunItemId GROUP_TOOLS = id("guide_tools");

    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_IMPROVEMENT = id("research_improvement");
    public static final SlimefunItemId RESEARCH_GEAR = id("research_gear");

    private FoxyGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("FoxyMachines")
                                .tier(0)
                                .item(Materials.IMPROVEMENT_CORE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MATERIALS)
                                .displayName("Materials")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Materials.IMPROVEMENT_CORE,
                                        Materials.STABILITY_CRYSTAL,
                                        Materials.DAMIENIUM,
                                        Materials.DEMONIC_INGOT,
                                        Materials.EQUANIMOUS_GEM)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.ELECTRIC_FURNACE,
                                        Machines.IMPROVEMENT_CHAMBER,
                                        Machines.ELECTRIC_GOLD_REFINERY,
                                        Machines.POTION_MIXER,
                                        Machines.IMPROVEMENT_FORGE,
                                        Machines.FORCEFIELD_ENGINE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_GEAR)
                                .displayName("Gear")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Gear.CURSED_SWORD,
                                        Gear.CELESTIAL_SWORD,
                                        Gear.ELUCIDATOR,
                                        Gear.HEALING_BOW,
                                        Gear.AQUATIC_HELMET,
                                        Gear.RESISTANT_CHESTPLATE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_TOOLS)
                                .displayName("Tools")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Tools.ELECTRIC_WIND_STAFF,
                                        Tools.ELECTRIC_FIRE_STAFF,
                                        Tools.POSEIDONS_FISHING_ROD,
                                        Tools.REMOTE_CONTROLLER,
                                        Tools.FILL_WAND)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("FoxyMachines Basics")
                                .cost(10)
                                .unlock(Materials.IMPROVEMENT_CORE, Machines.ELECTRIC_FURNACE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_IMPROVEMENT)
                                .displayName("Improvement Tech")
                                .cost(25)
                                .unlock(Machines.IMPROVEMENT_CHAMBER, Machines.IMPROVEMENT_FORGE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_GEAR)
                                .displayName("Foxy Gear")
                                .cost(40)
                                .unlock(Gear.ELUCIDATOR, Gear.CURSED_SWORD)
                                .build());

        // Upstream ResearchSetup (path ids)
        research(guide, "electric_wind_staff", "On the wind with the power of electricity", 22, Tools.ELECTRIC_WIND_STAFF);
        research(guide, "electric_fire_staffs", "Create inferno", 34, Tools.ELECTRIC_FIRE_STAFF, Tools.ELECTRIC_FIRE_STAFF_II);
        research(guide, "healing_bow", "Support", 30, Gear.HEALING_BOW);
        research(guide, "reinforced_string", "Harder, Better, Stronger", 18, Materials.REINFORCED_STRING);
        research(guide, "improvement_forge", "Beyond imaginations", 48, Machines.IMPROVEMENT_FORGE);
        research(guide, "improvement_core", "Up 1", 28, Materials.IMPROVEMENT_CORE);
        research(guide, "potion_mixer", "Brewing like never before", 28, Machines.POTION_MIXER);
        research(guide, "electric_gold_refinery", "Get rid of the smelteries", 28, Machines.ELECTRIC_GOLD_REFINERY);
        research(guide, "chunk_loader", "Quite a useful utility", 52, Machines.CHUNK_LOADER);
        research(guide, "stabilized_blistering_block", "What a material", 26, Materials.STABILIZED_BLISTERING_BLOCK);
        research(
                guide,
                "boosted_rail",
                "Faster, Better, Stronger",
                16,
                Machines.BOOSTED_RAIL,
                Machines.BOOSTED_ACTIVATOR_RAIL,
                Machines.BOOSTED_DETECTOR_RAIL,
                Machines.BOOSTED_POWERED_RAIL);
        research(guide, "berry_bush_trimmer", "Stay safe!", 20, Tools.BERRY_BUSH_TRIMMER);
        research(guide, "forcefield_dome", "A safe space", 66, Machines.FORCEFIELD_DOME);
        research(guide, "remote_controller", "From far away", 32, Tools.REMOTE_CONTROLLER);
        research(
                guide,
                "ingots",
                "More ingots",
                24,
                Materials.DEMONIC_INGOT,
                Materials.AQUATIC_NETHERITE_INGOT,
                Materials.DAMIENIUM,
                Materials.SWEET_INGOT,
                Materials.SWEETENED_SWEET_INGOT);
        research(
                guide,
                "sacrificial_altar",
                "Sacrifice",
                40,
                Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICK_STAIRS,
                Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICK_WALL,
                Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS,
                Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE,
                Machines.SACRIFICIAL_ALTAR_SOUL_TORCH);
        research(
                guide,
                "sacrificial_altar_drops",
                "Profit",
                28,
                Materials.CURSED_RABBIT_PAW,
                Materials.HUMAN_SKULL,
                Materials.BLOOD,
                Materials.UNHOLY_WITHER_SKELETON_BONE,
                Materials.POLAR_FOX_HIDE,
                Materials.MAGMA_ESSENCE,
                Materials.TROPICAL_FISH_SCALE,
                Materials.PARROT_FEATHER);
        research(guide, "demonic_plate", "Demonic plate", 16, Materials.DEMONIC_PLATE);
        research(
                guide,
                "forcefield_materials",
                "On my way to Forcefield",
                36,
                Machines.FORCEFIELD_ENGINE,
                Machines.FORCEFIELD_STABILIZER);
        research(guide, "wireless_transmitter", "No more wires", 26, Materials.WIRELESS_TRANSMITTER);
        research(guide, "poseidons_fishing_rod", "With the power of Poseidon", 32, Tools.POSEIDONS_FISHING_ROD);
        research(guide, "fishing_materials", "Better Fishing", 26, Materials.POSEIDONS_BLESSING);
        research(guide, "swords", "Better Swords", 44, Gear.CURSED_SWORD, Gear.CELESTIAL_SWORD);
        research(guide, "magic_lumps", "More Lumps, More Magic", 12, Materials.MAGIC_LUMP_4, Materials.MAGIC_LUMP_5);
        research(guide, "purified_bone", "Purified Bone", 22, Materials.PURIFIED_BONE, Materials.PURE_BONE_DUST);
        research(guide, "blood_infused_skull", "Bloodier", 16, Materials.BLOOD_INFUSED_SKULL);
        research(
                guide,
                "armor",
                "Better Armor",
                42,
                Gear.AQUATIC_HELMET,
                Gear.RESISTANT_CHESTPLATE,
                Gear.FIERY_LEGGINGS,
                Gear.LIGHT_BOOTS);
        research(guide, "bloody_bucket", "Bloody Bucket", 20, Materials.BUCKET_OF_BLOOD);
        research(guide, "equanimous_gem", "Balanced, as things should be", 36, Materials.EQUANIMOUS_GEM);
        research(guide, "ultimate_sword", "The Ultimate Sword", 52, Gear.ELUCIDATOR);
        research(
                guide,
                "armor_frame",
                "Armor Frame",
                24,
                Gear.HELMET_FRAME,
                Gear.RESISTANT_CHESTPLATE_FRAME,
                Gear.FIERY_LEGGINGS_FRAME,
                Gear.LIGHT_BOOTS_FRAME);
        research(guide, "unbreakable_rune", "Who needs anvil?", 32, Tools.UNBREAKABLE_RUNE);
        research(guide, "pixie_queen", "A worthy opponent.", 52, Materials.PIXIE_QUEEN_SPAWN_EGG, Materials.PIXIE_QUEEN_HEART);
        research(guide, "pixie_dust", "Strength Boost.", 22, Materials.PIXIE_DUST);
        research(
                guide,
                "headless_horseman",
                "Good luck",
                56,
                Materials.HEADLESS_HORSEMAN_SPAWN_EGG,
                Materials.VILE_PUMPKIN);
        research(guide, "vile_seeds", "Health Boost.", 24, Materials.VILE_SEEDS);
        research(guide, "acri_arcum", "Bow.", 46, Gear.ACRI_ARCUM);
        research(guide, "ghost_block_remover", "Ghost Block Remover.", 44, Tools.GHOST_BLOCK_REMOVER);
        research(guide, "build_wands", "Building made easier.", 36, Tools.POSITION_SELECTOR, Tools.FILL_WAND, Tools.SPONGE_WAND);
        research(guide, "nuclear_salt", "Don't forget your hazmat suit.", 16, Materials.NUCLEAR_SALT);
        research(guide, "compressed_sponge", "Succ.", 14, Materials.COMPRESSED_SPONGE);
    }

    private static void research(
            GuideIndex guide, String path, String displayName, int cost, SlimefunItemId... unlocks) {
        guide.researches()
                .register(
                        Research.builder(id(path))
                                .displayName(displayName)
                                .cost(cost)
                                .unlock(unlocks)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FoxyMachines.MOD_ID, path);
    }
}
