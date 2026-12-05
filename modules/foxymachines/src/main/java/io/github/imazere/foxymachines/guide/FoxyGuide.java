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

/** Guide ItemGroups + starter researches for FoxyMachines. */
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
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(FoxyMachines.MOD_ID, path);
    }
}
