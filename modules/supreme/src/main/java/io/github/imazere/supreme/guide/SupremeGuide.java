package io.github.imazere.supreme.guide;

import io.github.imazere.supreme.Supreme;
import io.github.imazere.supreme.items.BasicTools;
import io.github.imazere.supreme.items.Cards;
import io.github.imazere.supreme.items.Machines;
import io.github.imazere.supreme.items.Materials;
import io.github.imazere.supreme.items.ThorniumGear;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for Supreme. */
public final class SupremeGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MATERIALS = id("guide_materials");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_ENERGY = id("guide_energy");
    public static final SlimefunItemId GROUP_GEAR = id("guide_gear");
    public static final SlimefunItemId GROUP_CARDS = id("guide_cards");

    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_FORGE = id("research_forge");
    public static final SlimefunItemId RESEARCH_POWER = id("research_power");
    public static final SlimefunItemId RESEARCH_GEAR = id("research_gear");
    public static final SlimefunItemId RESEARCH_CARDS = id("research_cards");

    private SupremeGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Supreme")
                                .tier(0)
                                .item(Materials.REFINED_CORE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MATERIALS)
                                .displayName("Materials")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Materials.TITANIUM_ALLOY,
                                        Materials.REFINED_CORE,
                                        Materials.ALLOY_TITANIUM,
                                        Materials.THORNIUM_INGOT,
                                        Materials.THORNIUM_ENERGIZED,
                                        Materials.CORE_OF_ALLOY)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.CORE_FORGE,
                                        Machines.SUPREME_SMELTERY,
                                        Machines.FORGE_INGOT_I,
                                        Machines.FOUNDRY_I,
                                        Machines.MAGIC_ALTAR_I,
                                        Machines.ELECTRIC_CRAFTER_I,
                                        Machines.COAL_QUARRY,
                                        Machines.MOB_COLLECTOR_MACHINE_I)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ENERGY)
                                .displayName("Energy")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.BASIC_AQUA_GENERATOR,
                                        Machines.AQUA_GENERATOR,
                                        Machines.THORNIUM_GENERATOR,
                                        Machines.SUPREME_GENERATOR,
                                        Machines.ADAMANTIUM_CAPACITOR,
                                        Machines.SUPREME_CAPACITOR)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_GEAR)
                                .displayName("Gear")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        Materials.ADAMANTIUM_SWORD,
                                        Materials.ADAMANTIUM_PICKAXE,
                                        Materials.TITANIUM_SWORD,
                                        Materials.AURUM_SWORD,
                                        ThorniumGear.THORNIUM_SWORD,
                                        ThorniumGear.THORNIUM_HELMET,
                                        ThorniumGear.THORNIUM_PICKAXE,
                                        BasicTools.ADAMANTIUM_AXE,
                                        Materials.MOB_COLLECTOR_TOOL_I)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_CARDS)
                                .displayName("Production Cards")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        Materials.CENTER_CARD_SIMPLE,
                                        Materials.CENTER_CARD_ADVANCED,
                                        Materials.CENTER_CARD_ULTIMATE,
                                        Cards.CARD_IRON,
                                        Cards.CARD_STEEL,
                                        Cards.CARD_ELECTRIC_MOTOR,
                                        Cards.CARD_DIAMOND,
                                        Cards.CARD_CARBONADO,
                                        Cards.CARD_BLAZE_ROD)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("Supreme Basics")
                                .cost(10)
                                .unlock(Materials.TITANIUM_ALLOY, Materials.REFINED_CORE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_FORGE)
                                .displayName("Core Forging")
                                .cost(25)
                                .unlock(Machines.CORE_FORGE, Machines.SUPREME_SMELTERY)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_POWER)
                                .displayName("Supreme Power")
                                .cost(50)
                                .unlock(Machines.AQUA_GENERATOR, Machines.SUPREME_GENERATOR)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_GEAR)
                                .displayName("Thornium Gear")
                                .cost(45)
                                .unlock(ThorniumGear.THORNIUM_SWORD, ThorniumGear.THORNIUM_CHESTPLATE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_CARDS)
                                .displayName("Machine Cards")
                                .cost(30)
                                .unlock(Cards.CARD_IRON, Cards.CARD_STEEL, Cards.CARD_CARBONADO)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Supreme.MOD_ID, path);
    }
}
