package io.github.imazere.dynatech.content;

import java.util.LinkedHashSet;
import java.util.Set;

import io.github.imazere.dynatech.items.Machines;
import io.github.imazere.dynatech.items.Materials;
import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Explicit 53-id upstream mechanics roster for strict probes. */
final class DynaMechanicsRoster {
    private DynaMechanicsRoster() {}

    static Set<SlimefunItemId> ids() {
        LinkedHashSet<SlimefunItemId> roster = new LinkedHashSet<>();
        roster.add(Machines.WATER_MILL);
        roster.add(Machines.WIND_MILL);
        roster.add(Machines.HYDRO_TURBINE);
        roster.add(Machines.WIND_MILL_2);
        roster.add(Machines.EGG_MILL);
        roster.add(Machines.EGG_MILL_2);
        roster.add(Machines.CHIPPING_GENERATOR);
        roster.add(Machines.CULINARY_GENERATOR);
        roster.add(Machines.STARDUST_REACTOR);
        roster.add(Machines.GROWTH_CHAMBER);
        roster.add(Machines.GROWTH_CHAMBER_OCEAN);
        roster.add(Machines.GROWTH_CHAMBER_NETHER);
        roster.add(Machines.GROWTH_CHAMBER_END);
        roster.add(Machines.GROWTH_CHAMBER_MK2);
        roster.add(Machines.GROWTH_CHAMBER_MK2_OCEAN);
        roster.add(Machines.GROWTH_CHAMBER_MK2_NETHER);
        roster.add(Machines.GROWTH_CHAMBER_MK2_END);
        roster.add(Machines.MATERIAL_HIVE);
        roster.add(Machines.COAL_COKE_OVEN);
        roster.add(Machines.AUTO_KITCHEN);
        roster.add(Machines.KITCHEN_AUTO_CRAFTER);
        roster.add(Machines.ORECHID);
        roster.add(Machines.PETAL_APOTHECARY);
        roster.add(Machines.SEED_PLUCKER);
        roster.add(Machines.WEATHER_CONTROLLER);
        roster.add(Machines.ANTIGRAVITY_BUBBLE);
        roster.add(Machines.POTION_SPRINKLER);
        roster.add(Machines.BARBED_WIRE);
        roster.add(Machines.EXTERNAL_HEATER);
        roster.add(Machines.BANDAID_MANAGER);
        roster.add(Machines.WIRELESS_CHARGER);
        roster.add(Machines.WIRELESS_ENERGY_POINT);
        roster.add(Machines.WIRELESS_ENERGY_BANK);
        roster.add(Machines.TESSERACT);
        roster.add(Machines.WIRELESS_ITEM_INPUT);
        roster.add(Machines.WIRELESS_ITEM_OUTPUT);
        roster.add(Tools.ELECTRICAL_STIMULATOR);
        roster.add(Tools.ANGEL_GEM);
        roster.add(Tools.INVENTORY_FILTER);
        roster.add(Tools.RECIPE_BOOK);
        roster.add(Tools.AUTO_INPUT_UPGRADE);
        roster.add(Tools.AUTO_OUTPUT_UPGRADE);
        roster.add(Tools.FLUID_TANK);
        roster.add(Tools.LIQUID_TANK);
        roster.add(Tools.PICNIC_BASKET);
        roster.add(Tools.SOUL_BOUND_PICNIC_BASKET);
        roster.add(Tools.DIMENSIONAL_HOME);
        roster.add(Tools.ITEM_BAND_HASTE);
        roster.add(Tools.ITEM_BAND_HEALTH);
        roster.add(Tools.TESSERACT_BINDER);
        roster.add(Tools.WITHER_SKELETON_GOLEM);
        roster.add(Materials.SCOOP);
        roster.add(Materials.STARDUST_METEOR);
        return Set.copyOf(roster);
    }
}