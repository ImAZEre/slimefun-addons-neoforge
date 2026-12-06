package io.github.imazere.slimefunwarfare.guide;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Materials;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for SlimefunWarfare. */
public final class WarfareGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MATERIALS = id("guide_materials");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_WEAPONS = id("guide_weapons");
    public static final SlimefunItemId GROUP_SUITS = id("guide_suits");

    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_FIREARMS = id("research_firearms");
    public static final SlimefunItemId RESEARCH_POWER_SUIT = id("research_power_suit");
    public static final SlimefunItemId RESEARCH_EXPLOSIVES = id("research_explosives");
    public static final SlimefunItemId RESEARCH_HEAVY_WEAPONS = id("research_heavy_weapons");

    private WarfareGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Slimefun Warfare")
                                .tier(0)
                                .item(Materials.GUN_BARREL)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MATERIALS)
                                .displayName("Materials")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Materials.GUN_BARREL,
                                        Materials.BULLET_CASING,
                                        Materials.GUNPOWDER_CHARGE,
                                        Materials.EXPLOSIVE_DUST,
                                        Explosives.PYRO_POWDER,
                                        Explosives.LIQUID_AIR)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.BULLET_PRESS,
                                        Machines.EXPLOSIVE_SYNTHESIZER,
                                        Machines.AIR_LIQUEFIER,
                                        Machines.ARMORY_BENCH,
                                        Machines.MODULE_MANIPULATOR)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_WEAPONS)
                                .displayName("Weapons")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Guns.GUN_PISTOL,
                                        Guns.GUN_RIFLE,
                                        Guns.GUN_SHOTGUN,
                                        Guns.GUN_SNIPER,
                                        Guns.GUN_ENERGY_RIFLE,
                                        Melee.ENERGY_BLADE,
                                        Melee.OSMIUM_SWORD,
                                        Explosives.GRENADE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_SUITS)
                                .displayName("Power Suits")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        PowerSuits.POWER_SUIT_HELMET,
                                        PowerSuits.POWER_SUIT_CHESTPLATE,
                                        PowerSuits.POWER_SUIT_LEGGINGS,
                                        PowerSuits.POWER_SUIT_BOOTS,
                                        PowerSuits.POWER_SUIT_GENERATOR,
                                        PowerSuits.MODULE_CASE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("Warfare Basics")
                                .cost(10)
                                .unlock(Materials.GUN_BARREL, Materials.BULLET_CASING, Materials.GUNPOWDER_CHARGE, Machines.ARMORY_BENCH)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_FIREARMS)
                                .displayName("Firearms")
                                .cost(25)
                                .unlock(
                                        Guns.GUN_PISTOL,
                                        Guns.GUN_REVOLVER,
                                        Guns.GUN_RIFLE,
                                        Guns.GUN_SHOTGUN,
                                        Machines.BULLET_PRESS)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_HEAVY_WEAPONS)
                                .displayName("Heavy Weapons")
                                .cost(40)
                                .unlock(
                                        Guns.GUN_ASSAULT_RIFLE,
                                        Guns.GUN_SNIPER,
                                        Guns.GUN_MACHINE_GUN,
                                        Guns.GUN_MINIGUN,
                                        Guns.GUN_ENERGY_RIFLE,
                                        Melee.ENERGY_BLADE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_EXPLOSIVES)
                                .displayName("Explosives")
                                .cost(30)
                                .unlock(
                                        Explosives.GRENADE,
                                        Explosives.PYRO_POWDER,
                                        Machines.EXPLOSIVE_SYNTHESIZER,
                                        Machines.AIR_LIQUEFIER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_POWER_SUIT)
                                .displayName("Power Suit Systems")
                                .cost(50)
                                .unlock(
                                        PowerSuits.POWER_SUIT_HELMET,
                                        PowerSuits.POWER_SUIT_CHESTPLATE,
                                        PowerSuits.POWER_SUIT_LEGGINGS,
                                        PowerSuits.POWER_SUIT_BOOTS,
                                        PowerSuits.MODULE_CASE)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunWarfare.MOD_ID, path);
    }
}
