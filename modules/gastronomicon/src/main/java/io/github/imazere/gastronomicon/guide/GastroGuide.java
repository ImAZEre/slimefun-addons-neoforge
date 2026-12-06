package io.github.imazere.gastronomicon.guide;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.RemainingDishes;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + researches for Gastronomicon (upstream GastroResearch ids). */
public final class GastroGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_CROPS = id("guide_crops");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId GROUP_TOOLS = id("guide_tools");
    public static final SlimefunItemId GROUP_FOODS = id("guide_foods");

    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId RESEARCH_KITCHEN = id("research_kitchen");
    public static final SlimefunItemId RESEARCH_HARVEST = id("research_harvest");
    public static final SlimefunItemId RESEARCH_DISHES = id("research_dishes");

    /** Upstream GastroResearch path ids (inventory PARTIAL stubs). */
    public static final SlimefunItemId RESEARCH_CHEFS_HAT = id("chefs_hat");
    public static final SlimefunItemId RESEARCH_CULINARY_WORKBENCH = id("culinary_workbench");
    public static final SlimefunItemId RESEARCH_ELECTRIC_KITCHEN = id("electric_kitchen");
    public static final SlimefunItemId RESEARCH_FERMENTER = id("fermenter");
    public static final SlimefunItemId RESEARCH_GRAIN_MILL = id("grain_mill");
    public static final SlimefunItemId RESEARCH_MULTI_STOVE = id("multi_stove");

    /** Upstream GastroResearch keys still MISSING / PARTIAL in inventory. */
    public static final SlimefunItemId RESEARCH_WOODEN_TOOLS = id("wooden_tools");
    public static final SlimefunItemId RESEARCH_STEEL_TOOLS = id("steel_tools");
    public static final SlimefunItemId RESEARCH_REFRIDGERATOR = id("refridgerator");
    public static final SlimefunItemId RESEARCH_TRAPS = id("traps");
    public static final SlimefunItemId RESEARCH_FISHING_NETS = id("fishing_nets");
    public static final SlimefunItemId RESEARCH_CHEF_ANDROID = id("chef_android");
    public static final SlimefunItemId RESEARCH_SICKLES = id("sickles");
    public static final SlimefunItemId RESEARCH_RAW_INGREDIENTS = id("raw_ingredients");
    public static final SlimefunItemId RESEARCH_PROCESSED_INGREDIENTS = id("processed_ingredients");
    public static final SlimefunItemId RESEARCH_FOOD = id("food");

    private GastroGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Gastronomicon")
                                .tier(0)
                                .item(Tools.CHEFS_HAT)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_CROPS)
                                .displayName("Crops")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(Crops.ASPARAGUS, Materials.FLOUR, RemainingDishes.RICE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Kitchen Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.ELECTRIC_STOVE,
                                        Machines.FERMENTER,
                                        Machines.LARGE_FERMENTER,
                                        Machines.GRAIN_MILL,
                                        Machines.ELECTRIC_KITCHEN,
                                        Machines.CULINARY_WORKBENCH,
                                        Machines.REFRIGERATOR,
                                        Machines.MULTI_STOVE,
                                        Machines.CHEF_ANDROID)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_TOOLS)
                                .displayName("Tools")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Tools.ROLLING_PIN,
                                        Tools.BAKING_TRAY,
                                        Tools.FRYING_PAN,
                                        Tools.WOODEN_SICKLE,
                                        Tools.STEEL_SICKLE,
                                        Tools.REINFORCED_SICKLE,
                                        Tools.CHEFS_HAT)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_FOODS)
                                .displayName("Dishes")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Foods.GREEK_SALAD,
                                        Foods.PBJ_SANDWICH,
                                        Foods.AVOCADO_TOAST,
                                        Foods.PAN_SEARED_SALMON,
                                        Foods.CHICKEN_PESTO_PASTA,
                                        Foods.CHICKEN_NOODLE_SOUP,
                                        Foods.CREAM_OF_MUSHROOM_SOUP,
                                        Foods.TEMPURA_SHRIMP,
                                        RemainingDishes.BUTTER_CHICKEN,
                                        RemainingDishes.VANILLA_ICE_CREAM,
                                        RemainingDishes.TEMPURA_SHRIMP_ROLL,
                                        RemainingDishes.BEER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("Culinary Basics")
                                .cost(10)
                                .unlock(Tools.CHEFS_HAT, Materials.FLOUR)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_KITCHEN)
                                .displayName("Electric Kitchen")
                                .cost(25)
                                .unlock(Machines.ELECTRIC_STOVE, Machines.ELECTRIC_KITCHEN)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_HARVEST)
                                .displayName("Harvest Tools")
                                .cost(20)
                                .unlock(Tools.WOODEN_SICKLE, Tools.STEEL_SICKLE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_DISHES)
                                .displayName("Signature Dishes")
                                .cost(30)
                                .unlock(
                                        Foods.GREEK_SALAD,
                                        Foods.CHICKEN_PESTO_PASTA,
                                        RemainingDishes.BUTTER_CHICKEN,
                                        RemainingDishes.VANILLA_ICE_CREAM)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_CHEFS_HAT)
                                .displayName("Chef's Hat")
                                .cost(8)
                                .unlock(Tools.CHEFS_HAT)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_CULINARY_WORKBENCH)
                                .displayName("Culinary Workbench")
                                .cost(12)
                                .unlock(Machines.CULINARY_WORKBENCH)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_ELECTRIC_KITCHEN)
                                .displayName("Electric Kitchen Tier")
                                .cost(28)
                                .unlock(Machines.ELECTRIC_KITCHEN, Machines.ELECTRIC_KITCHEN_II)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_FERMENTER)
                                .displayName("Fermenter")
                                .cost(18)
                                .unlock(Machines.FERMENTER, Machines.LARGE_FERMENTER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_GRAIN_MILL)
                                .displayName("Grain Mill")
                                .cost(14)
                                .unlock(Machines.GRAIN_MILL)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_MULTI_STOVE)
                                .displayName("Multi-Stove")
                                .cost(16)
                                .unlock(Machines.MULTI_STOVE)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_WOODEN_TOOLS)
                                .displayName("Basic Tools")
                                .cost(10)
                                .unlock(Tools.ROLLING_PIN, Tools.BAKING_TRAY, Tools.FRYING_PAN)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_STEEL_TOOLS)
                                .displayName("Steel Tools")
                                .cost(15)
                                .unlock(Tools.STEEL_POT, Tools.STEEL_BOWL, Tools.STEEL_WIRE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_REFRIDGERATOR)
                                .displayName("Refrigerator")
                                .cost(17)
                                .unlock(Machines.REFRIGERATOR)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_TRAPS)
                                .displayName("Traps")
                                .cost(18)
                                .unlock(Machines.HUNTING_TRAP, Tools.CRAB_TRAP)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_FISHING_NETS)
                                .displayName("Fishing Nets")
                                .cost(10)
                                .unlock(Machines.FISHING_NET, Machines.FISHING_NET_II, Machines.FISHING_NET_III)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_CHEF_ANDROID)
                                .displayName("Chef Android")
                                .cost(20)
                                .unlock(Machines.CHEF_ANDROID, Machines.CHEF_ANDROID_TRAINER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_SICKLES)
                                .displayName("Gathering Tools")
                                .cost(18)
                                .unlock(Tools.WOODEN_SICKLE, Tools.STEEL_SICKLE, Tools.REINFORCED_SICKLE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_RAW_INGREDIENTS)
                                .displayName("Raw Ingredients")
                                .cost(11)
                                .unlock(Crops.ASPARAGUS, RemainingDishes.RICE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_PROCESSED_INGREDIENTS)
                                .displayName("Processed Ingredients")
                                .cost(19)
                                .unlock(Materials.FLOUR, Materials.DOUGH, Materials.BUTTER)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_FOOD)
                                .displayName("Haute Cuisine")
                                .cost(32)
                                .unlock(
                                        Foods.GREEK_SALAD,
                                        RemainingDishes.BUTTER_CHICKEN,
                                        RemainingDishes.VANILLA_ICE_CREAM,
                                        RemainingDishes.TEMPURA_SHRIMP_ROLL)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Gastronomicon.MOD_ID, path);
    }
}
