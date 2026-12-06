package io.github.imazere.gastronomicon.guide;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.gastronomicon.items.Crops;
import io.github.imazere.gastronomicon.items.Foods;
import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.gastronomicon.items.Materials;
import io.github.imazere.gastronomicon.items.Tools;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for Gastronomicon. */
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
                                .items(Crops.ASPARAGUS, Materials.FLOUR)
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
                                        Machines.GRAIN_MILL,
                                        Machines.ELECTRIC_KITCHEN,
                                        Machines.CULINARY_WORKBENCH,
                                        Machines.REFRIGERATOR,
                                        Machines.MULTI_STOVE)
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
                                        Foods.TEMPURA_SHRIMP)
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
                                .unlock(Foods.GREEK_SALAD, Foods.CHICKEN_PESTO_PASTA)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(Gastronomicon.MOD_ID, path);
    }
}
