package io.github.imazere.infinityexpansion.items;

import java.util.LinkedHashSet;
import java.util.Set;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Registered upstream InfinityExpansion Slimefun item ids (fillable denominator = 146). */
public final class UpstreamIe {
    public static final int ITEM_COUNT = 146;

    public static final Set<SlimefunItemId> ALL = buildAll();

    private UpstreamIe() {}

    private static Set<SlimefunItemId> buildAll() {
        Set<SlimefunItemId> all = new LinkedHashSet<>();
        addMaterials(all);
        addMachines(all);
        addGenerators(all);
        addGear(all);
        addStorage(all);
        addBlocks(all);
        addQuarries(all);
        addMobData(all);
        addExtensions(all);
        if (all.size() != ITEM_COUNT) {
            throw new IllegalStateException("UpstreamIe.ALL size " + all.size() + " != " + ITEM_COUNT);
        }
        return Set.copyOf(all);
    }

    private static void addMaterials(Set<SlimefunItemId> all) {
        all.add(Materials.VOID_BIT);
        all.add(Materials.VOID_DUST);
        all.add(Materials.VOID_INGOT);
        all.add(Materials.MAGSTEEL);
        all.add(Materials.MAGSTEEL_PLATE);
        all.add(Materials.MACHINE_CIRCUIT);
        all.add(Materials.MACHINE_CORE);
        all.add(Materials.MACHINE_PLATE);
        all.add(Materials.COBBLE_1);
        all.add(Materials.COBBLE_2);
        all.add(Materials.COBBLE_3);
        all.add(Materials.COBBLE_4);
        all.add(Materials.COBBLE_5);
        all.add(Materials.TITANIUM);
        all.add(Materials.MYTHRIL);
        all.add(Materials.ADAMANTITE);
        all.add(Materials.MAGNONIUM);
        all.add(Materials.ENDER_ESSENCE);
        all.add(Materials.INFINITY_INGOT);
        all.add(Materials.INFINITY_CIRCUIT);
        all.add(Materials.INFINITY_CORE);
        all.add(Materials.FORTUNE_SINGULARITY);
        all.add(Materials.EARTH_SINGULARITY);
        all.add(Materials.METAL_SINGULARITY);
        all.add(Materials.MAGIC_SINGULARITY);
        all.add(Materials.COPPER_SINGULARITY);
        all.add(Materials.ZINC_SINGULARITY);
        all.add(Materials.TIN_SINGULARITY);
        all.add(Materials.ALUMINUM_SINGULARITY);
        all.add(Materials.SILVER_SINGULARITY);
        all.add(Materials.MAGNESIUM_SINGULARITY);
        all.add(Materials.LEAD_SINGULARITY);
        all.add(Materials.GOLD_SINGULARITY);
        all.add(Materials.IRON_SINGULARITY);
        all.add(Materials.DIAMOND_SINGULARITY);
        all.add(Materials.EMERALD_SINGULARITY);
        all.add(Materials.NETHERITE_SINGULARITY);
        all.add(Materials.COAL_SINGULARITY);
        all.add(Materials.REDSTONE_SINGULARITY);
        all.add(Materials.LAPIS_SINGULARITY);
        all.add(Materials.QUARTZ_SINGULARITY);
        all.add(Materials.INFINITY_SINGULARITY);
        all.add(Materials.BASIC_STRAINER);
        all.add(Materials.ADVANCED_STRAINER);
        all.add(Materials.REINFORCED_STRAINER);
    }

    private static void addMachines(Set<SlimefunItemId> all) {
        all.add(Machines.VOID_HARVESTER);
        all.add(Machines.INFINITE_VOID_HARVESTER);
        all.add(Machines.COBBLE_PRESS);
        all.add(Machines.RESOURCE_SYNTHESIZER);
        all.add(Machines.SINGULARITY_CONSTRUCTOR);
        all.add(Machines.INFINITY_CONSTRUCTOR);
        all.add(Machines.BASIC_VIRTUAL_FARM);
        all.add(Machines.ADVANCED_VIRTUAL_FARM);
        all.add(Machines.INFINITY_VIRTUAL_FARM);
        all.add(Machines.BASIC_TREE_GROWER);
        all.add(Machines.ADVANCED_TREE_GROWER);
        all.add(Machines.INFINITY_TREE_GROWER);
        all.add(Machines.POWERED_BEDROCK);
        all.add(Machines.GEO_QUARRY);
        all.add(Machines.EXTREME_FREEZER);
        all.add(Machines.DUST_EXTRACTOR);
        all.add(Machines.INFINITY_DUST_EXTRACTOR);
        all.add(Machines.INGOT_FORMER);
        all.add(Machines.INFINITY_INGOT_FORMER);
        all.add(Machines.URANIUM_EXTRACTOR);
        all.add(Machines.DECOMPRESSOR);
        all.add(Machines.GEAR_TRANSFORMER);
        all.add(Machines.BASIC_COBBLE_GEN);
        all.add(Machines.ADVANCED_COBBLE_GEN);
        all.add(Machines.INFINITY_COBBLE_GEN);
        all.add(Machines.BASIC_OBSIDIAN_GEN);
        all.add(Machines.STONEWORKS_FACTORY);
    }

    private static void addGenerators(Set<SlimefunItemId> all) {
        all.add(Generators.HYDRO_GENERATOR);
        all.add(Generators.REINFORCED_HYDRO_GENERATOR);
        all.add(Generators.GEOTHERMAL_GENERATOR);
        all.add(Generators.REINFORCED_GEOTHERMAL_GENERATOR);
        all.add(Generators.BASIC_PANEL);
        all.add(Generators.ADVANCED_PANEL);
        all.add(Generators.CELESTIAL_PANEL);
        all.add(Generators.VOID_PANEL);
        all.add(Generators.INFINITE_PANEL);
        all.add(Generators.INFINITY_REACTOR);
    }

    private static void addGear(Set<SlimefunItemId> all) {
        all.add(Gear.ENDER_FLAME);
        all.add(Gear.INFINITY_CROWN);
        all.add(Gear.INFINITY_CHESTPLATE);
        all.add(Gear.INFINITY_LEGGINGS);
        all.add(Gear.INFINITY_BOOTS);
        all.add(Gear.INFINITY_MATRIX);
        all.add(Gear.INFINITY_SHIELD);
        all.add(Gear.INFINITY_BLADE);
        all.add(Gear.INFINITY_PICKAXE);
        all.add(Gear.INFINITY_AXE);
        all.add(Gear.INFINITY_SHOVEL);
        all.add(Gear.INFINITY_BOW);
        all.add(Gear.VEIN_MINER_RUNE);
    }

    private static void addStorage(Set<SlimefunItemId> all) {
        all.add(Storage.STORAGE_FORGE);
        all.add(Storage.BASIC_STORAGE);
        all.add(Storage.ADVANCED_STORAGE);
        all.add(Storage.REINFORCED_STORAGE);
        all.add(Storage.VOID_STORAGE);
        all.add(Storage.INFINITY_STORAGE);
    }

    private static void addBlocks(Set<SlimefunItemId> all) {
        all.add(Blocks.STRAINER_BASE);
        all.add(Blocks.ADVANCED_ANVIL);
        all.add(Blocks.INFINITY_FORGE);
    }

    private static void addQuarries(Set<SlimefunItemId> all) {
        all.add(Quarries.BASIC_QUARRY);
        all.add(Quarries.ADVANCED_QUARRY);
        all.add(Quarries.VOID_QUARRY);
        all.add(Quarries.INFINITY_QUARRY);
        all.add(Quarries.DIAMOND_OSCILLATOR);
        all.add(Quarries.REDSTONE_OSCILLATOR);
        all.add(Quarries.LAPIS_OSCILLATOR);
        all.add(Quarries.QUARTZ_OSCILLATOR);
        all.add(Quarries.EMERALD_OSCILLATOR);
    }

    private static void addMobData(Set<SlimefunItemId> all) {
        all.add(MobData.EMPTY_DATA_CARD);
        all.add(MobData.DATA_INFUSER);
        all.add(MobData.MOB_SIMULATION_CHAMBER);
        all.add(MobData.COW_DATA_CARD);
        all.add(MobData.SHEEP_DATA_CARD);
        all.add(MobData.CHICKEN_DATA_CARD);
        all.add(MobData.VILLAGER_DATA_CARD);
        all.add(MobData.BEE_DATA_CARD);
        all.add(MobData.SLIME_DATA_CARD);
        all.add(MobData.MAGMA_CUBE_DATA_CARD);
        all.add(MobData.WITCH_DATA_CARD);
        all.add(MobData.ZOMBIE_DATA_CARD);
        all.add(MobData.SPIDER_DATA_CARD);
        all.add(MobData.SKELETON_DATA_CARD);
        all.add(MobData.CREEPER_DATA_CARD);
        all.add(MobData.WITHER_SKELETON_DATA_CARD);
        all.add(MobData.ENDERMEN_DATA_CARD);
        all.add(MobData.GUARDIAN_DATA_CARD);
        all.add(MobData.IRON_GOLEM_DATA_CARD);
        all.add(MobData.BLAZE_DATA_CARD);
        all.add(MobData.WITHER_DATA_CARD);
        all.add(MobData.ENDER_DRAGON_DATA_CARD);
    }

    private static void addExtensions(Set<SlimefunItemId> all) {
        all.add(SlimefunExtension.ADVANCED_GEO_MINER);
        all.add(SlimefunExtension.ADVANCED_SMELTERY);
        all.add(SlimefunExtension.ADVANCED_CHARGER);
        all.add(SlimefunExtension.ADVANCED_ENCHANTER);
        all.add(SlimefunExtension.ADVANCED_DISENCHANTER);
        all.add(SlimefunExtension.ADVANCED_NETHER_STAR_REACTOR);
        all.add(SlimefunExtension.INFINITY_CHARGER);
        all.add(SlimefunExtension.INFINITY_ENCHANTER);
        all.add(SlimefunExtension.INFINITY_DISENCHANTER);
        all.add(SlimefunExtension.VOID_CAPACITOR);
        all.add(SlimefunExtension.INFINITY_CAPACITOR);
    }

    public static boolean isUpstream(SlimefunItemId id) {
        return id != null && InfinityExpansion.MOD_ID.equals(id.namespace()) && ALL.contains(id);
    }
}