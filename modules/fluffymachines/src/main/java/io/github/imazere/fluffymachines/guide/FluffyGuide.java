package io.github.imazere.fluffymachines.guide;

import io.github.imazere.fluffymachines.FluffyMachines;
import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.fluffymachines.items.ToolsAndMisc;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for FluffyMachines. */
public final class FluffyGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_TOOLS = id("guide_tools");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_MULTIBLOCKS = id("guide_multiblocks");
    public static final SlimefunItemId GROUP_BARRELS = id("guide_barrels");

    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_AUTOCRAFT = id("research_autocraft");

    private FluffyGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Fluffy Machines")
                                .tier(0)
                                .item(Machines.GENERATOR_CORE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_TOOLS)
                                .displayName("Tools")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        ToolsAndMisc.WATERING_CAN,
                                        ToolsAndMisc.SCYTHE,
                                        ToolsAndMisc.PAXEL,
                                        ToolsAndMisc.UPGRADED_EXPLOSIVE_PICKAXE,
                                        ToolsAndMisc.DOLLY,
                                        ToolsAndMisc.SMALL_PORTABLE_CHARGER)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Electric Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.DUST_FABRICATOR,
                                        Machines.CHARGING_BENCH,
                                        Machines.AUTO_CRAFTING_TABLE,
                                        Machines.SMART_FACTORY,
                                        Machines.WATER_SPRINKLER,
                                        Machines.DUST_RECYCLER)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MULTIBLOCKS)
                                .displayName("Multiblocks")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.CRANK_GENERATOR,
                                        Machines.GENERATOR_CORE,
                                        Machines.FOUNDRY,
                                        Machines.EXP_DISPENSER)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_BARRELS)
                                .displayName("Barrels & Cargo")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.MINI_FLUFFY_BARREL,
                                        Machines.BOTTOMLESS_FLUFFY_BARREL,
                                        Machines.WARP_PAD,
                                        Machines.ENDER_CHEST_INSERTION_NODE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("Fluffy Basics")
                                .cost(10)
                                .unlock(
                                        Machines.GENERATOR_CORE,
                                        ToolsAndMisc.WATERING_CAN,
                                        ToolsAndMisc.SCYTHE,
                                        ToolsAndMisc.FLUFFY_WRENCH)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_AUTOCRAFT)
                                .displayName("Automated Crafting")
                                .cost(25)
                                .unlock(Machines.AUTO_CRAFTING_TABLE, Machines.SMART_FACTORY)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FluffyMachines.MOD_ID, path);
    }
}
