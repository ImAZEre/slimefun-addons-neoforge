package io.github.imazere.slimefunwarfare.content;

import java.util.List;

import io.github.imazere.slimefunwarfare.items.Ammo;
import io.github.imazere.slimefunwarfare.items.ChemicalGrenades;
import io.github.imazere.slimefunwarfare.items.Components;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefunwarfare.items.Guns;
import io.github.imazere.slimefunwarfare.items.Machines;
import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefunwarfare.items.PowerSuitModules;
import io.github.imazere.slimefunwarfare.items.PowerSuits;
import io.github.imazere.slimefunwarfare.items.RareEarths;
import io.github.imazere.slimefunwarfare.items.SpaceResources;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Frozen upstream fillable roster: 79 Items.java + 11 modules + 6 filled grenades = 96. */
public final class WarfareFillableBar {
    public static final int FILLABLE_COUNT = 96;

    public static final List<SlimefunItemId> ALL = List.of(
            // explosives (12)
            Explosives.PYRO_POWDER,
            Explosives.LIQUID_AIR,
            Explosives.LIQUID_NITROGEN,
            Explosives.PURIFIED_LIQUID_NITROGEN,
            Explosives.THIOACETONE,
            Explosives.NITROGEN_TRIIODIDE,
            Explosives.AZIDOAZIDE_AZIDE,
            Explosives.ARSENIC,
            Explosives.ENRICHED_URANIUM,
            Explosives.GRENADE,
            Explosives.REINFORCED_CONCRETE,
            Explosives.NUCLEAR_BOMB,
            // general / machines / ammo / space (35)
            Components.BORAX,
            Components.BORON,
            Components.SLIMESTEEL_INGOT,
            Components.REINFORCED_SLIMESTEEL_INGOT,
            Components.SCOPE,
            Components.BARREL,
            Components.ADVANCED_BARREL,
            Machines.BULLET_PRESS,
            Machines.AIR_LIQUEFIER,
            Machines.EXPLOSIVE_SYNTHESIZER,
            Machines.BOOMINATOR_9000,
            Ammo.IRON_BULLET,
            Ammo.LEAD_BULLET,
            Ammo.DU_BULLET,
            Ammo.GOLD_BULLET,
            Ammo.TRINITROBULLETENE_BULLET,
            Components.GUN_CASE,
            SpaceResources.OSMIUM_METEOR,
            Components.OSMIUM_DUST,
            Components.OSMIUM_INGOT,
            Components.OSMIUM_SUPERALLOY,
            SpaceResources.SEGGANESSON_METEOR,
            Components.SEGGANESSON,
            Components.ENERGY_RECTIFIER,
            Machines.METEOR_ATTRACTOR,
            Machines.ELEMENTAL_REACTOR,
            Components.FIBER_OPTIC_GLASS,
            Components.FIBER_OPTIC_CABLE,
            Components.LASER_DIODE,
            Components.ULTRA_MAGNET,
            Components.RADIO,
            // rare earths (14)
            Machines.ION_EXCHANGE_SEPARATOR,
            RareEarths.MONAZITE,
            RareEarths.LANTHANUM_INGOT,
            RareEarths.NEODYMIUM_INGOT,
            RareEarths.GADOLINIUM_INGOT,
            RareEarths.TERBIUM_INGOT,
            RareEarths.DYSPROSIUM_INGOT,
            RareEarths.HOLMIUM_INGOT,
            RareEarths.ERBIUM_INGOT,
            RareEarths.YTTERBIUM_INGOT,
            RareEarths.TERFENOL_D,
            RareEarths.TERFENOL_D_BLOCK,
            RareEarths.NDFEB_ALLOY,
            RareEarths.NDFEB_ALLOY_BLOCK,
            // suits (9)
            PowerSuits.UNPATENTABLIUM,
            PowerSuits.POWER_SUIT_GENERATOR,
            Machines.ELEMENT_FORGE,
            PowerSuits.POWER_SUIT_HELMET,
            PowerSuits.POWER_SUIT_CHESTPLATE,
            PowerSuits.POWER_SUIT_LEGGINGS,
            PowerSuits.POWER_SUIT_BOOTS,
            Machines.MODULE_MANIPULATOR,
            PowerSuits.MODULE_CASE,
            // guns (9)
            Guns.GUN_PISTOL,
            Guns.GUN_REVOLVER,
            Guns.GUN_MACHINE_GUN,
            Guns.GUN_MINIGUN,
            Guns.GUN_RIFLE,
            Guns.GUN_SHOTGUN,
            Guns.GUN_ASSAULT_RIFLE,
            Guns.GUN_SNIPER,
            Guns.GUN_ENERGY_RIFLE,
            // melee (4)
            Melee.ENERGY_BLADE,
            Melee.BATTLE_AXE,
            Melee.OSMIUM_SWORD,
            Melee.DUMMY,
            // modules (11)
            PowerSuitModules.NANOFIBER_CUSHION,
            PowerSuitModules.MINI_JETS,
            PowerSuitModules.LIFE_SUPPORT,
            PowerSuitModules.HEAT_SINKS,
            PowerSuitModules.HYDRAULICS,
            PowerSuitModules.REACTION_WHEELS,
            PowerSuitModules.ENERGY_SHIELD,
            PowerSuitModules.AQUAMASK,
            PowerSuitModules.AUXILIARY_GENERATOR,
            PowerSuitModules.ELECTRONIC_SPRINGS,
            PowerSuitModules.MINI_PISTONS,
            // filled grenades (6)
            ChemicalGrenades.NITROGEN_TRIIODIDE_GRENADE,
            ChemicalGrenades.AZIDOAZIDE_AZIDE_GRENADE,
            ChemicalGrenades.ARSENIC_GRENADE,
            ChemicalGrenades.PYRO_POWDER_GRENADE,
            ChemicalGrenades.THIOACETONE_GRENADE,
            ChemicalGrenades.OSMIUM_DUST_GRENADE);

    private WarfareFillableBar() {}

    public static boolean isPortOnly(SlimefunItemId id) {
        return switch (id.path()) {
            case "gun_barrel",
                    "bullet_casing",
                    "gunpowder_charge",
                    "explosive_dust",
                    "reinforced_cloth",
                    "lead_ingot",
                    "steel_plate",
                    "scope_lens",
                    "basic_round",
                    "explosive_charge",
                    "armory_bench" -> true;
            default -> false;
        };
    }
}