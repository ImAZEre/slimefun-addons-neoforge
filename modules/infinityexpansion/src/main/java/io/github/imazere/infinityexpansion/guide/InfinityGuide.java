package io.github.imazere.infinityexpansion.guide;

import io.github.imazere.infinityexpansion.InfinityExpansion;
import io.github.imazere.infinityexpansion.items.Gear;
import io.github.imazere.infinityexpansion.items.Generators;
import io.github.imazere.infinityexpansion.items.Machines;
import io.github.imazere.infinityexpansion.items.Materials;
import io.github.imazere.infinityexpansion.items.MobData;
import io.github.imazere.infinityexpansion.items.Quarries;
import io.github.imazere.infinityexpansion.items.SlimefunExtension;
import io.github.imazere.infinityexpansion.items.Storage;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for InfinityExpansion. */
public final class InfinityGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MATERIALS = id("guide_materials");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_GENERATORS = id("guide_generators");
    public static final SlimefunItemId GROUP_GEAR = id("guide_gear");
    public static final SlimefunItemId GROUP_STORAGE = id("guide_storage");
    public static final SlimefunItemId GROUP_MOB_DATA = id("guide_mob_data");

    public static final SlimefunItemId RESEARCH_VOID = id("research_void");
    public static final SlimefunItemId RESEARCH_INFINITY = id("research_infinity");
    public static final SlimefunItemId RESEARCH_GEAR = id("research_gear");

    private InfinityGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Infinity Expansion")
                                .tier(0)
                                .item(Materials.VOID_INGOT)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MATERIALS)
                                .displayName("Materials")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Materials.VOID_BIT,
                                        Materials.VOID_DUST,
                                        Materials.VOID_INGOT,
                                        Materials.MACHINE_CIRCUIT,
                                        Materials.MACHINE_CORE,
                                        Materials.MACHINE_PLATE,
                                        Materials.INFINITY_INGOT,
                                        Materials.INFINITY_CIRCUIT,
                                        Materials.INFINITY_CORE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.VOID_HARVESTER,
                                        Machines.INFINITE_VOID_HARVESTER,
                                        Machines.COBBLE_PRESS,
                                        Machines.RESOURCE_SYNTHESIZER,
                                        Machines.SINGULARITY_CONSTRUCTOR,
                                        Machines.BASIC_VIRTUAL_FARM,
                                        Machines.GEO_QUARRY,
                                        Quarries.BASIC_QUARRY,
                                        Quarries.INFINITY_QUARRY)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_GENERATORS)
                                .displayName("Generators")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Generators.HYDRO_GENERATOR,
                                        Generators.BASIC_PANEL,
                                        Generators.ADVANCED_PANEL,
                                        Generators.CELESTIAL_PANEL,
                                        Generators.VOID_PANEL,
                                        Generators.INFINITE_PANEL,
                                        Generators.INFINITY_REACTOR,
                                        SlimefunExtension.VOID_CAPACITOR,
                                        SlimefunExtension.INFINITY_CAPACITOR)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_GEAR)
                                .displayName("Gear")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Gear.INFINITY_PICKAXE,
                                        Gear.INFINITY_AXE,
                                        Gear.INFINITY_BLADE,
                                        Gear.INFINITY_BOW,
                                        Gear.VEIN_MINER_RUNE,
                                        Gear.INFINITY_MATRIX)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_STORAGE)
                                .displayName("Storage")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Storage.STORAGE_FORGE,
                                        Storage.BASIC_STORAGE,
                                        Storage.ADVANCED_STORAGE,
                                        Storage.INFINITY_STORAGE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MOB_DATA)
                                .displayName("Mob Data")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        MobData.EMPTY_DATA_CARD,
                                        MobData.DATA_INFUSER,
                                        MobData.MOB_SIMULATION_CHAMBER,
                                        MobData.ENDER_DRAGON_DATA_CARD)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_VOID)
                                .displayName("Void Technology")
                                .cost(25)
                                .unlock(Materials.VOID_BIT, Machines.VOID_HARVESTER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_INFINITY)
                                .displayName("Infinity Tier")
                                .cost(50)
                                .unlock(Materials.INFINITY_INGOT, Generators.INFINITE_PANEL)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_GEAR)
                                .displayName("Infinity Gear")
                                .cost(40)
                                .unlock(Gear.INFINITY_PICKAXE, Gear.VEIN_MINER_RUNE)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(InfinityExpansion.MOD_ID, path);
    }
}
