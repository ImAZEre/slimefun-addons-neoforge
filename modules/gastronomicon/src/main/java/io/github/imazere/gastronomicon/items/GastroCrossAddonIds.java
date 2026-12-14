package io.github.imazere.gastronomicon.items;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Slimefun core and ExoticGarden item ids referenced by upstream Gastronomicon recipes. */
public final class GastroCrossAddonIds {
    public static final SlimefunItemId WHEAT_FLOUR = slimefun("wheat_flour");
    public static final SlimefunItemId BUTTER = slimefun("butter");
    public static final SlimefunItemId CHEESE = slimefun("cheese");
    public static final SlimefunItemId STEEL_INGOT = slimefun("steel_ingot");
    public static final SlimefunItemId STEEL_PLATE = slimefun("steel_plate");
    public static final SlimefunItemId REINFORCED_PLATE = slimefun("reinforced_plate");
    public static final SlimefunItemId ELECTRIC_MOTOR = slimefun("electric_motor");
    public static final SlimefunItemId HEATING_COIL = slimefun("heating_coil");
    public static final SlimefunItemId SMALL_CAPACITOR = slimefun("small_capacitor");
    public static final SlimefunItemId MEDIUM_CAPACITOR = slimefun("medium_capacitor");
    public static final SlimefunItemId COOLING_UNIT = slimefun("cooling_unit");
    public static final SlimefunItemId DAMASCUS_STEEL_INGOT = slimefun("damascus_steel_ingot");
    public static final SlimefunItemId REINFORCED_ALLOY_INGOT = slimefun("reinforced_alloy_ingot");
    public static final SlimefunItemId CARBONADO_EDGED_CAPACITOR = slimefun("carbonado_edged_capacitor");
    public static final SlimefunItemId BLISTERING_INGOT_3 = slimefun("blistering_ingot_3");
    public static final SlimefunItemId CARGO_MOTOR = slimefun("cargo_motor");
    public static final SlimefunItemId POWER_CRYSTAL = slimefun("power_crystal");
    public static final SlimefunItemId PROGRAMMABLE_ANDROID_2 = slimefun("programmable_android_2");
    public static final SlimefunItemId CLOTH = slimefun("cloth");

    public static final SlimefunItemId EG_TOMATO = exotic("tomato");
    public static final SlimefunItemId EG_YEAST = exotic("yeast");

    private GastroCrossAddonIds() {}

    public static SlimefunItemId slimefun(String path) {
        return SlimefunItemId.parse("slimefun:" + path);
    }

    public static SlimefunItemId exotic(String path) {
        return SlimefunItemId.parse("exoticgarden:" + path);
    }
}