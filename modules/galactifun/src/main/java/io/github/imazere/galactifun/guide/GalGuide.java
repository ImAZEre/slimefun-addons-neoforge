package io.github.imazere.galactifun.guide;

import io.github.imazere.galactifun.Galactifun;
import io.github.imazere.galactifun.items.Machines;
import io.github.imazere.galactifun.items.Materials;
import io.github.imazere.galactifun.items.RocketsAndSuits;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for Galactifun. */
public final class GalGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MATERIALS = id("guide_materials");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_SPACE = id("guide_space");
    public static final SlimefunItemId GROUP_ROCKETS = id("guide_rockets");
    public static final SlimefunItemId GROUP_SUITS = id("guide_suits");

    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_WORKSHOP = id("research_workshop");
    public static final SlimefunItemId RESEARCH_FUSION = id("research_fusion");
    public static final SlimefunItemId RESEARCH_ROCKETS = id("research_rockets");
    public static final SlimefunItemId RESEARCH_SUITS = id("research_suits");

    private GalGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Galactifun")
                                .tier(0)
                                .item(Materials.HEAVY_DUTY_SHEET)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MATERIALS)
                                .displayName("Materials")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Materials.ALUMINUM_COMPOSITE,
                                        Materials.HEAVY_DUTY_SHEET,
                                        Materials.REDSTONE_CIRCUIT,
                                        Materials.DIAMOND_CIRCUIT,
                                        Materials.ADVANCED_PROCESSING_UNIT,
                                        Materials.OXYGEN_CANISTER,
                                        Materials.ION_ENGINE,
                                        Materials.FUSION_PELLET)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Workshop")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.ASSEMBLY_TABLE,
                                        Machines.CIRCUIT_PRESS,
                                        Machines.OXYGEN_COLLECTOR,
                                        Machines.DIAMOND_ANVIL,
                                        Machines.ATMOSPHERIC_HARVESTER,
                                        Machines.CHEMICAL_REACTOR,
                                        Machines.ELECTROLYZER,
                                        Machines.FUSION_REACTOR,
                                        Machines.TECHNOLOGICAL_SALVAGER)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_SPACE)
                                .displayName("Space Infrastructure")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        Machines.LAUNCH_PAD_CORE,
                                        Machines.LAUNCH_PAD_FLOOR,
                                        Machines.STARGATE_RING,
                                        Machines.STARGATE_CONTROLLER,
                                        Machines.OBSERVATORY,
                                        Machines.PLANETARY_ANALYZER,
                                        Machines.OXYGEN_SEALER,
                                        Machines.COOLING_UNIT_1,
                                        Machines.COOLING_UNIT_2,
                                        Machines.COOLING_UNIT_3,
                                        Machines.SPACE_HEATER_1,
                                        Machines.SPACE_HEATER_2,
                                        Machines.SPACE_HEATER_3,
                                        Machines.ION_DISPERSER_1,
                                        Machines.ION_DISPERSER_2,
                                        Machines.LANDING_HATCH,
                                        Machines.SUPER_FAN,
                                        Machines.AUTOMATIC_DOOR,
                                        Machines.ENVIRONMENTAL_FORCEFIELD_GENERATOR)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROCKETS)
                                .displayName("Rockets")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        RocketsAndSuits.ROCKET_TIER_ONE,
                                        RocketsAndSuits.ROCKET_TIER_TWO,
                                        RocketsAndSuits.ROCKET_TIER_THREE,
                                        RocketsAndSuits.ION_ROCKET)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_SUITS)
                                .displayName("Space Suits")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        RocketsAndSuits.SPACE_SUIT_HELMET,
                                        RocketsAndSuits.SPACE_SUIT_CHEST,
                                        RocketsAndSuits.SPACE_SUIT_PANTS,
                                        RocketsAndSuits.SPACE_SUIT_BOOTS,
                                        Machines.SPACE_SUIT_UPGRADER,
                                        RocketsAndSuits.HEAT_RESISTANCE_UPGRADE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("Galactifun Basics")
                                .cost(10)
                                .unlock(Materials.HEAVY_DUTY_SHEET, Materials.REDSTONE_CIRCUIT)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_WORKSHOP)
                                .displayName("Orbital Workshop")
                                .cost(25)
                                .unlock(Machines.CIRCUIT_PRESS, Machines.OXYGEN_COLLECTOR)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_FUSION)
                                .displayName("Fusion Power")
                                .cost(50)
                                .unlock(Machines.FUSION_REACTOR, Materials.FUSION_PELLET)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_ROCKETS)
                                .displayName("Chemical Rockets")
                                .cost(40)
                                .unlock(RocketsAndSuits.ROCKET_TIER_ONE, RocketsAndSuits.ROCKET_TIER_TWO)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_SUITS)
                                .displayName("Space Suit Systems")
                                .cost(35)
                                .unlock(RocketsAndSuits.SPACE_SUIT_CHEST, Machines.SPACE_SUIT_UPGRADER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Galactifun.MOD_ID, path);
    }
}
