package io.github.imazere.slimefunwarfare.recipe;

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
import io.github.imazere.slimefun.api.catalog.IngredientCatalog;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.recipe.RecipeIngredient;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.RecipeType;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/** Upstream Seggan {@code Setup.java} shaped grids for {@link RecipeRegistry#findCrafting}. */
public final class WarfareUpstreamRecipes {
    public static final RecipeType GEO_MINER = new RecipeType("slimefun", "geo_miner");

    private WarfareUpstreamRecipes() {}

    public static void register(RecipeRegistry recipes, IngredientCatalog catalog) {
        reg(recipes, Components.BORON, RecipeType.SMELTERY, sf(Components.BORAX), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Components.SLIMESTEEL_INGOT, RecipeType.SMELTERY, cat(catalog, "steel_ingot"), van("minecraft:slime_ball"), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Components.REINFORCED_SLIMESTEEL_INGOT, RecipeType.SMELTERY, sf(Components.SLIMESTEEL_INGOT), van("minecraft:slime_block"), cat(catalog, "damascus_steel_ingot"), cat(catalog, "hardened_metal_ingot"), cat(catalog, "corinthian_bronze_ingot"), cat(catalog, "aluminum_bronze_ingot"), e(), e(), e());
        reg(recipes, Components.SCOPE, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "plastic_sheet"), cat(catalog, "multimeter"), cat(catalog, "plastic_sheet"), cat(catalog, "hardened_glass"), e(), cat(catalog, "hardened_glass"), cat(catalog, "plastic_sheet"), cat(catalog, "plastic_sheet"), cat(catalog, "plastic_sheet"));
        reg(recipes, Components.BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), e(), e(), e(), sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT));
        reg(recipes, Components.ADVANCED_BARREL, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.BARREL), sf(Components.BARREL), sf(Components.BARREL), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.REINFORCED_SLIMESTEEL_INGOT));
        reg(recipes, Components.FIBER_OPTIC_GLASS, RecipeType.SMELTERY, sf(RareEarths.ERBIUM_INGOT), cat(catalog, "silicon"), van("minecraft:glass"), van("minecraft:glass_pane"), e(), e(), e(), e(), e());
        reg(recipes, Components.FIBER_OPTIC_CABLE, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "silver_ingot"), cat(catalog, "silver_ingot"), cat(catalog, "silver_ingot"), sf(Components.FIBER_OPTIC_GLASS), sf(Components.FIBER_OPTIC_GLASS), sf(Components.FIBER_OPTIC_GLASS), cat(catalog, "silver_ingot"), cat(catalog, "silver_ingot"), cat(catalog, "silver_ingot"));
        reg(recipes, Components.LASER_DIODE, RecipeType.SMELTERY, cat(catalog, "synthetic_sapphire"), van("minecraft:glowstone"), sf(RareEarths.YTTERBIUM_INGOT, 2), sf(Components.FIBER_OPTIC_GLASS), e(), e(), e(), e(), e());
        reg(recipes, Components.ULTRA_MAGNET, RecipeType.SMELTERY, cat(catalog, "magnet"), sf(RareEarths.NDFEB_ALLOY), sf(RareEarths.HOLMIUM_INGOT, 2), e(), e(), e(), e(), e(), e());
        reg(recipes, Components.GUN_CASE, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.SLIMESTEEL_INGOT), van("minecraft:gunpowder"), sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), van("minecraft:flint_and_steel"), sf(Components.SLIMESTEEL_INGOT), cat(catalog, "plastic_sheet"), van("minecraft:crossbow"), cat(catalog, "plastic_sheet"));
        reg(recipes, Guns.GUN_PISTOL, RecipeType.ENHANCED_CRAFTING_TABLE, e(), sf(Components.SLIMESTEEL_INGOT), e(), e(), sf(Components.GUN_CASE), sf(Components.SLIMESTEEL_INGOT), e(), sf(Components.SLIMESTEEL_INGOT), van("minecraft:stick"));
        reg(recipes, Guns.GUN_REVOLVER, RecipeType.ENHANCED_CRAFTING_TABLE, e(), sf(Components.SLIMESTEEL_INGOT), e(), e(), sf(Guns.GUN_PISTOL), sf(Components.SLIMESTEEL_INGOT), e(), sf(Components.SLIMESTEEL_INGOT), e());
        reg(recipes, Guns.GUN_MACHINE_GUN, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.SLIMESTEEL_INGOT), sf(Components.SCOPE), e(), sf(Components.BARREL), sf(Guns.GUN_REVOLVER), sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), cat(catalog, "plastic_sheet"));
        reg(recipes, Guns.GUN_MINIGUN, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.SCOPE), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.ADVANCED_BARREL), sf(Guns.GUN_MACHINE_GUN), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.REINFORCED_SLIMESTEEL_INGOT), cat(catalog, "plastic_sheet"), cat(catalog, "plastic_sheet"));
        reg(recipes, Guns.GUN_RIFLE, RecipeType.ENHANCED_CRAFTING_TABLE, e(), sf(Components.SCOPE), e(), sf(Components.BARREL), sf(Components.GUN_CASE), sf(Components.SLIMESTEEL_INGOT), e(), sf(Components.SLIMESTEEL_INGOT), cat(catalog, "plastic_sheet"));
        reg(recipes, Guns.GUN_SHOTGUN, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), e(), sf(Components.BARREL), sf(Components.BARREL), sf(Components.GUN_CASE), sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), cat(catalog, "plastic_sheet"));
        reg(recipes, Guns.GUN_ASSAULT_RIFLE, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.SLIMESTEEL_INGOT), sf(Components.SCOPE), van("minecraft:oak_planks"), sf(Components.BARREL), sf(Guns.GUN_RIFLE), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), sf(Components.SLIMESTEEL_INGOT), cat(catalog, "plastic_sheet"));
        reg(recipes, Guns.GUN_SNIPER, RecipeType.ENHANCED_CRAFTING_TABLE, e(), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.ADVANCED_BARREL), sf(Components.ADVANCED_BARREL), sf(Guns.GUN_ASSAULT_RIFLE), van("minecraft:stick"), sf(Components.REINFORCED_SLIMESTEEL_INGOT), cat(catalog, "plastic_sheet"));
        reg(recipes, Ammo.IRON_BULLET, Machines.BULLET_PRESS_TYPE, van("minecraft:iron_ingot"), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Ammo.LEAD_BULLET, Machines.BULLET_PRESS_TYPE, cat(catalog, "lead_ingot"), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Ammo.DU_BULLET, Machines.BULLET_PRESS_TYPE, cat(catalog, "small_uranium"), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Ammo.GOLD_BULLET, Machines.BULLET_PRESS_TYPE, cat(catalog, "gold_12k"), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Ammo.TRINITROBULLETENE_BULLET, Machines.BULLET_PRESS_TYPE, sf(Explosives.PYRO_POWDER), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Machines.BULLET_PRESS, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "reinforced_alloy_ingot"), van("minecraft:piston"), cat(catalog, "reinforced_alloy_ingot"), cat(catalog, "electric_motor"), e(), cat(catalog, "electric_motor"), cat(catalog, "reinforced_alloy_ingot"), van("minecraft:piston"), cat(catalog, "reinforced_alloy_ingot"));
        reg(recipes, Explosives.REINFORCED_CONCRETE, RecipeType.SMELTERY, cat(catalog, "iron_dust"), van("minecraft:gray_concrete_powder"), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Explosives.LIQUID_AIR, Machines.AIR_LIQUEFIER_TYPE, cat(catalog, "tin_ingot"), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Explosives.LIQUID_NITROGEN, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Explosives.LIQUID_AIR), sf(Explosives.LIQUID_AIR), sf(Explosives.LIQUID_AIR), sf(Explosives.LIQUID_AIR), sf(Explosives.LIQUID_AIR), sf(Explosives.LIQUID_AIR), sf(Explosives.LIQUID_AIR), e(), e());
        reg(recipes, Explosives.PURIFIED_LIQUID_NITROGEN, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Explosives.LIQUID_NITROGEN), sf(Explosives.LIQUID_NITROGEN), sf(Explosives.LIQUID_NITROGEN), sf(Explosives.LIQUID_NITROGEN), sf(Explosives.LIQUID_NITROGEN), sf(Explosives.LIQUID_NITROGEN), sf(Explosives.LIQUID_NITROGEN), sf(Explosives.LIQUID_NITROGEN), sf(Explosives.LIQUID_NITROGEN));
        reg(recipes, Explosives.NITROGEN_TRIIODIDE, Machines.EXPLOSIVE_SYNTH_TYPE, sf(Explosives.LIQUID_NITROGEN), van("minecraft:dried_kelp"), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Explosives.AZIDOAZIDE_AZIDE, Machines.EXPLOSIVE_SYNTH_TYPE, sf(Explosives.PURIFIED_LIQUID_NITROGEN), van("minecraft:coal"), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Explosives.ARSENIC, GEO_MINER, e(), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.MONAZITE, GEO_MINER, e(), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Explosives.THIOACETONE, Machines.EXPLOSIVE_SYNTH_TYPE, cat(catalog, "bucket_of_fuel"), cat(catalog, "sulfate"), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Explosives.PYRO_POWDER, RecipeType.GRIND_STONE, van("minecraft:tnt"), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Explosives.ENRICHED_URANIUM, Machines.BOOMINATOR_TYPE, cat(catalog, "boosted_uranium"), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Explosives.GRENADE, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Explosives.PYRO_POWDER), cat(catalog, "steel_ingot"), sf(Explosives.PYRO_POWDER), cat(catalog, "steel_ingot"), cat(catalog, "tin_ingot"), cat(catalog, "steel_ingot"), sf(Explosives.PYRO_POWDER), cat(catalog, "steel_ingot"), sf(Explosives.PYRO_POWDER));
        reg(recipes, Explosives.NUCLEAR_BOMB, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "steel_plate"), sf(Explosives.ENRICHED_URANIUM), cat(catalog, "steel_plate"), van("minecraft:piston"), sf(Explosives.ENRICHED_URANIUM), van("minecraft:piston"), cat(catalog, "steel_plate"), sf(Explosives.ENRICHED_URANIUM), cat(catalog, "steel_plate"));
        reg(recipes, Components.OSMIUM_DUST, RecipeType.ORE_CRUSHER, sf(SpaceResources.OSMIUM_METEOR), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Components.OSMIUM_INGOT, RecipeType.SMELTERY, sf(Components.OSMIUM_DUST), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, Components.SEGGANESSON, RecipeType.ORE_CRUSHER, sf(SpaceResources.SEGGANESSON_METEOR), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.LANTHANUM_INGOT, Machines.ION_SEPARATOR_TYPE, sf(RareEarths.MONAZITE), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.NEODYMIUM_INGOT, Machines.ION_SEPARATOR_TYPE, sf(RareEarths.MONAZITE), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.GADOLINIUM_INGOT, Machines.ION_SEPARATOR_TYPE, sf(RareEarths.MONAZITE), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.TERBIUM_INGOT, Machines.ION_SEPARATOR_TYPE, sf(RareEarths.MONAZITE), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.DYSPROSIUM_INGOT, Machines.ION_SEPARATOR_TYPE, sf(RareEarths.MONAZITE), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.HOLMIUM_INGOT, Machines.ION_SEPARATOR_TYPE, sf(RareEarths.MONAZITE), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.ERBIUM_INGOT, Machines.ION_SEPARATOR_TYPE, sf(RareEarths.MONAZITE), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.YTTERBIUM_INGOT, Machines.ION_SEPARATOR_TYPE, sf(RareEarths.MONAZITE), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.TERFENOL_D, RecipeType.SMELTERY, sf(RareEarths.TERBIUM_INGOT, 3), sf(RareEarths.GADOLINIUM_INGOT, 2), van("minecraft:iron_ingot"), cat(catalog, "cobalt_ingot"), sf(RareEarths.DYSPROSIUM_INGOT, 2), e(), e(), e(), e());
        reg(recipes, RareEarths.TERFENOL_D_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, sf(RareEarths.TERFENOL_D), sf(RareEarths.TERFENOL_D), sf(RareEarths.TERFENOL_D), sf(RareEarths.TERFENOL_D), sf(RareEarths.TERFENOL_D), sf(RareEarths.TERFENOL_D), sf(RareEarths.TERFENOL_D), sf(RareEarths.TERFENOL_D), sf(RareEarths.TERFENOL_D));
        reg(recipes, RareEarths.NDFEB_ALLOY, RecipeType.SMELTERY, sf(RareEarths.NEODYMIUM_INGOT, 4), sf(Components.BORON), van("minecraft:iron_ingot"), sf(RareEarths.DYSPROSIUM_INGOT), e(), e(), e(), e(), e());
        reg(recipes, RareEarths.NDFEB_ALLOY_BLOCK, RecipeType.ENHANCED_CRAFTING_TABLE, sf(RareEarths.NDFEB_ALLOY), sf(RareEarths.NDFEB_ALLOY), sf(RareEarths.NDFEB_ALLOY), sf(RareEarths.NDFEB_ALLOY), sf(RareEarths.NDFEB_ALLOY), sf(RareEarths.NDFEB_ALLOY), sf(RareEarths.NDFEB_ALLOY), sf(RareEarths.NDFEB_ALLOY), sf(RareEarths.NDFEB_ALLOY));
        reg(recipes, PowerSuits.UNPATENTABLIUM, Machines.ELEMENT_FORGE_TYPE, sf(Components.SEGGANESSON), sf(Explosives.ARSENIC), sf(Components.SEGGANESSON), sf(Components.OSMIUM_DUST), sf(Components.OSMIUM_INGOT), sf(Components.OSMIUM_DUST), sf(Components.SEGGANESSON), sf(Explosives.ARSENIC), sf(Components.SEGGANESSON));
        reg(recipes, PowerSuits.POWER_SUIT_GENERATOR, RecipeType.ENHANCED_CRAFTING_TABLE, sf(PowerSuits.UNPATENTABLIUM), sf(PowerSuits.UNPATENTABLIUM), sf(PowerSuits.UNPATENTABLIUM), sf(Components.SEGGANESSON), cat(catalog, "netherstar_reactor"), sf(Components.SEGGANESSON), sf(PowerSuits.UNPATENTABLIUM), sf(Components.LASER_DIODE), sf(PowerSuits.UNPATENTABLIUM));
        reg(recipes, PowerSuits.MODULE_CASE, RecipeType.ENHANCED_CRAFTING_TABLE, e(), sf(Components.OSMIUM_INGOT), e(), sf(Components.FIBER_OPTIC_CABLE), sf(PowerSuits.POWER_SUIT_GENERATOR), sf(Components.FIBER_OPTIC_CABLE), e(), sf(Components.OSMIUM_INGOT), e());
        reg(recipes, Components.OSMIUM_SUPERALLOY, RecipeType.SMELTERY, sf(Components.OSMIUM_INGOT), sf(Components.REINFORCED_SLIMESTEEL_INGOT), cat(catalog, "reinforced_alloy_ingot"), sf(Components.OSMIUM_DUST), sf(RareEarths.GADOLINIUM_INGOT), sf(RareEarths.TERBIUM_INGOT), e(), e(), e());
        reg(recipes, Components.ENERGY_RECTIFIER, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.OSMIUM_SUPERALLOY), cat(catalog, "carbonado_edged_capacitor"), sf(Components.OSMIUM_SUPERALLOY), cat(catalog, "power_crystal"), cat(catalog, "energy_regulator"), cat(catalog, "power_crystal"), sf(Components.OSMIUM_SUPERALLOY), cat(catalog, "carbonado_edged_capacitor"), sf(Components.OSMIUM_SUPERALLOY));
        reg(recipes, Melee.BATTLE_AXE, RecipeType.ENHANCED_CRAFTING_TABLE, van("minecraft:iron_axe"), van("minecraft:iron_ingot"), van("minecraft:iron_axe"), e(), van("minecraft:stick"), e(), e(), van("minecraft:stick"), e());
        reg(recipes, Melee.OSMIUM_SWORD, RecipeType.ENHANCED_CRAFTING_TABLE, e(), sf(Components.OSMIUM_INGOT), e(), e(), sf(Components.OSMIUM_INGOT), e(), e(), van("minecraft:stick"), e());
        reg(recipes, Guns.GUN_ENERGY_RIFLE, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.ENERGY_RECTIFIER), sf(Guns.GUN_RIFLE), sf(Components.LASER_DIODE), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.OSMIUM_SUPERALLOY), sf(Components.REINFORCED_SLIMESTEEL_INGOT), cat(catalog, "plastic_sheet"), sf(Components.FIBER_OPTIC_CABLE), cat(catalog, "plastic_sheet"));
        reg(recipes, Melee.ENERGY_BLADE, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.ENERGY_RECTIFIER), cat(catalog, "synthetic_emerald"), sf(Components.ENERGY_RECTIFIER), sf(Components.OSMIUM_SUPERALLOY), van("minecraft:nether_star"), sf(Components.OSMIUM_SUPERALLOY), sf(Components.OSMIUM_SUPERALLOY), sf(Components.SEGGANESSON), sf(Components.OSMIUM_SUPERALLOY));
        reg(recipes, Melee.DUMMY, RecipeType.ENHANCED_CRAFTING_TABLE, van("minecraft:armor_stand"), cat(catalog, "hardened_metal_ingot"), van("minecraft:armor_stand"), cat(catalog, "hardened_metal_ingot"), van("minecraft:player_head"), cat(catalog, "hardened_metal_ingot"), van("minecraft:armor_stand"), cat(catalog, "hardened_metal_ingot"), van("minecraft:armor_stand"));
        reg(recipes, Components.RADIO, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "plastic_sheet"), van("minecraft:redstone_torch"), cat(catalog, "plastic_sheet"), cat(catalog, "plastic_sheet"), cat(catalog, "energy_regulator"), cat(catalog, "plastic_sheet"), cat(catalog, "plastic_sheet"), van("minecraft:redstone_torch"), cat(catalog, "plastic_sheet"));
        reg(recipes, PowerSuits.POWER_SUIT_HELMET, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "advanced_circuit_board"), sf(PowerSuits.POWER_SUIT_GENERATOR), cat(catalog, "advanced_circuit_board"), sf(Components.OSMIUM_SUPERALLOY), cat(catalog, "scuba_helmet"), sf(Components.OSMIUM_SUPERALLOY), sf(Components.FIBER_OPTIC_CABLE), sf(Components.OSMIUM_SUPERALLOY), sf(Components.FIBER_OPTIC_CABLE));
        reg(recipes, PowerSuits.POWER_SUIT_CHESTPLATE, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.OSMIUM_SUPERALLOY), sf(Components.ULTRA_MAGNET), sf(Components.OSMIUM_SUPERALLOY), sf(PowerSuits.POWER_SUIT_GENERATOR), cat(catalog, "hazmat_chestplate"), sf(PowerSuits.POWER_SUIT_GENERATOR), sf(Components.LASER_DIODE), sf(Components.SEGGANESSON), sf(Components.LASER_DIODE));
        reg(recipes, PowerSuits.POWER_SUIT_LEGGINGS, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "electric_motor"), sf(PowerSuits.POWER_SUIT_GENERATOR), cat(catalog, "electric_motor"), sf(Components.OSMIUM_SUPERALLOY), cat(catalog, "hazmat_leggings"), sf(Components.OSMIUM_SUPERALLOY), sf(Components.FIBER_OPTIC_CABLE), e(), sf(Components.FIBER_OPTIC_CABLE));
        reg(recipes, PowerSuits.POWER_SUIT_BOOTS, RecipeType.ENHANCED_CRAFTING_TABLE, e(), e(), e(), sf(Components.OSMIUM_SUPERALLOY), cat(catalog, "rubber_boots"), sf(Components.OSMIUM_SUPERALLOY), sf(Components.OSMIUM_SUPERALLOY), sf(PowerSuits.POWER_SUIT_GENERATOR), sf(Components.OSMIUM_SUPERALLOY));
        reg(recipes, Machines.EXPLOSIVE_SYNTHESIZER, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "reinforced_alloy_ingot"), van("minecraft:tnt"), cat(catalog, "reinforced_alloy_ingot"), cat(catalog, "electric_motor"), cat(catalog, "hardened_glass"), cat(catalog, "electric_motor"), cat(catalog, "reinforced_alloy_ingot"), van("minecraft:tnt"), cat(catalog, "reinforced_alloy_ingot"));
        reg(recipes, Machines.AIR_LIQUEFIER, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "reinforced_alloy_ingot"), van("minecraft:beacon"), cat(catalog, "reinforced_alloy_ingot"), cat(catalog, "electric_motor"), cat(catalog, "cooling_unit"), cat(catalog, "electric_motor"), cat(catalog, "reinforced_alloy_ingot"), van("minecraft:blue_ice"), cat(catalog, "reinforced_alloy_ingot"));
        reg(recipes, Machines.BOOMINATOR_9000, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "reinforced_alloy_ingot"), sf(Explosives.ENRICHED_URANIUM), cat(catalog, "reinforced_alloy_ingot"), van("minecraft:smithing_table"), cat(catalog, "nuclear_reactor"), van("minecraft:smithing_table"), cat(catalog, "reinforced_alloy_ingot"), sf(Explosives.ENRICHED_URANIUM), cat(catalog, "reinforced_alloy_ingot"));
        reg(recipes, Machines.ION_EXCHANGE_SEPARATOR, RecipeType.ENHANCED_CRAFTING_TABLE, cat(catalog, "reinforced_alloy_ingot"), sf(RareEarths.MONAZITE), cat(catalog, "reinforced_alloy_ingot"), van("minecraft:sea_lantern"), cat(catalog, "electric_motor"), van("minecraft:sea_lantern"), cat(catalog, "reinforced_alloy_ingot"), sf(RareEarths.MONAZITE), cat(catalog, "reinforced_alloy_ingot"));
        reg(recipes, Machines.METEOR_ATTRACTOR, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.ULTRA_MAGNET), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.ULTRA_MAGNET), sf(Components.OSMIUM_SUPERALLOY), cat(catalog, "energy_regulator"), sf(Components.OSMIUM_SUPERALLOY), sf(Components.ULTRA_MAGNET), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.ULTRA_MAGNET));
        reg(recipes, Machines.ELEMENTAL_REACTOR, RecipeType.ENHANCED_CRAFTING_TABLE, sf(PowerSuits.UNPATENTABLIUM), sf(Components.SEGGANESSON), sf(PowerSuits.UNPATENTABLIUM), cat(catalog, "energy_regulator"), cat(catalog, "nuclear_reactor"), cat(catalog, "energy_regulator"), sf(PowerSuits.UNPATENTABLIUM), sf(Components.SEGGANESSON), sf(PowerSuits.UNPATENTABLIUM));
        reg(recipes, Machines.ELEMENT_FORGE, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.OSMIUM_SUPERALLOY), van("minecraft:smithing_table"), sf(Components.OSMIUM_SUPERALLOY), sf(Components.REINFORCED_SLIMESTEEL_INGOT), cat(catalog, "electric_motor"), sf(Components.REINFORCED_SLIMESTEEL_INGOT), sf(Components.OSMIUM_SUPERALLOY), sf(Components.LASER_DIODE), sf(Components.OSMIUM_SUPERALLOY));
        reg(recipes, Machines.MODULE_MANIPULATOR, RecipeType.ENHANCED_CRAFTING_TABLE, sf(Components.OSMIUM_INGOT), sf(PowerSuits.MODULE_CASE), sf(Components.OSMIUM_INGOT), sf(Components.FIBER_OPTIC_CABLE), van("minecraft:crafting_table"), sf(Components.FIBER_OPTIC_CABLE), sf(Components.OSMIUM_INGOT), sf(PowerSuits.MODULE_CASE), sf(Components.OSMIUM_INGOT));
        reg(recipes, SpaceResources.OSMIUM_METEOR, Machines.METEOR_ATTRACTOR_TYPE, sf(Components.ULTRA_MAGNET), e(), e(), e(), e(), e(), e(), e(), e());
        reg(recipes, SpaceResources.SEGGANESSON_METEOR, Machines.METEOR_ATTRACTOR_TYPE, sf(Components.SEGGANESSON), e(), e(), e(), e(), e(), e(), e(), e());
        ChemicalGrenades.registerRecipes(recipes);
        PowerSuitModules.registerRecipes(recipes, catalog);
    }

    private static void reg(
            RecipeRegistry recipes, SlimefunItemId result, RecipeType type, RecipeIngredient... grid) {
        if (grid.length != 9) {
            throw new IllegalArgumentException("need 9 slots for " + result);
        }
        recipes.register(SlimefunRecipe.ofIngredients(result, type, List.of(grid)));
    }

    private static RecipeIngredient e() {
        return RecipeIngredient.EMPTY_SLOT;
    }

    private static RecipeIngredient sf(SlimefunItemId id) {
        return RecipeIngredient.ofSlimefun(id);
    }

    private static RecipeIngredient sf(SlimefunItemId id, int count) {
        return RecipeIngredient.ofSlimefun(id, count);
    }

    private static SlimefunItemId c(IngredientCatalog catalog, String path) {
        SlimefunItemId id = SlimefunItemId.parse("slimefun:" + path);
        return catalog.get(id).orElseThrow(() -> new IllegalStateException("missing " + id)).id();
    }

    private static RecipeIngredient cat(IngredientCatalog catalog, String path) {
        return RecipeIngredient.ofSlimefun(c(catalog, path));
    }

    private static RecipeIngredient cat(IngredientCatalog catalog, String path, int count) {
        return RecipeIngredient.ofSlimefun(c(catalog, path), count);
    }

    private static RecipeIngredient van(String id) {
        return RecipeIngredient.ofVanilla(id, 1);
    }
}
