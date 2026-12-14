package io.github.imazere.gastronomicon.items;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Slimefun core and ExoticGarden item ids referenced by upstream Gastronomicon recipes. */
public final class GastroCrossAddonIds {
    public static final SlimefunItemId WHEAT_FLOUR = slimefun("wheat_flour");
    public static final SlimefunItemId BUTTER = slimefun("butter");
    public static final SlimefunItemId CHEESE = slimefun("cheese");
    public static final SlimefunItemId SALT = slimefun("salt");
    public static final SlimefunItemId HEAVY_CREAM = slimefun("heavy_cream");
    public static final SlimefunItemId TIN_CAN = slimefun("tin_can");
    public static final SlimefunItemId GOLD_24K_BLOCK = slimefun("gold_24k_block");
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
    public static final SlimefunItemId EG_ORANGE = exotic("orange");
    public static final SlimefunItemId EG_LETTUCE = exotic("lettuce");
    public static final SlimefunItemId EG_GARLIC = exotic("garlic");
    public static final SlimefunItemId EG_ONION = exotic("onion");
    public static final SlimefunItemId EG_BACON = exotic("bacon");
    public static final SlimefunItemId EG_MAYO = exotic("mayo");
    public static final SlimefunItemId EG_CORN = exotic("corn");
    public static final SlimefunItemId EG_BBQ_SAUCE = exotic("bbq_sauce");
    public static final SlimefunItemId EG_CURRY_LEAF = exotic("curry_leaf");
    public static final SlimefunItemId EG_CILANTRO = exotic("cilantro");
    public static final SlimefunItemId EG_BLUEBERRY = exotic("blueberry");
    public static final SlimefunItemId EG_CRANBERRY = exotic("cranberry");
    public static final SlimefunItemId EG_GRAPE = exotic("grape");
    public static final SlimefunItemId EG_TEA_LEAF = exotic("tea_leaf");
    public static final SlimefunItemId EG_STRAWBERRY = exotic("strawberry");
    public static final SlimefunItemId EG_COWBERRY = exotic("cowberry");
    public static final SlimefunItemId EG_COCONUT = exotic("coconut");
    public static final SlimefunItemId EG_CHERRY = exotic("cherry");
    public static final SlimefunItemId EG_RASPBERRY = exotic("raspberry");
    public static final SlimefunItemId EG_PEACH = exotic("peach");
    public static final SlimefunItemId EG_PINEAPPLE = exotic("pineapple");
    public static final SlimefunItemId EG_LEMON = exotic("lemon");
    public static final SlimefunItemId EG_BROWN_SUGAR = exotic("brown_sugar");

    private GastroCrossAddonIds() {}

    public static SlimefunItemId slimefun(String path) {
        return SlimefunItemId.parse("slimefun:" + path);
    }

    public static SlimefunItemId exotic(String path) {
        return SlimefunItemId.parse("exoticgarden:" + path);
    }
}
