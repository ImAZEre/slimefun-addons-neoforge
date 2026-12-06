package io.github.imazere.exoticgarden.guide;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.exoticgarden.items.Foods;
import io.github.imazere.exoticgarden.items.MagicalPlants;
import io.github.imazere.exoticgarden.items.Plants;
import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.exoticgarden.items.Trees;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter researches for ExoticGarden. */
public final class ExoticGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_PLANTS = id("guide_plants");
    public static final SlimefunItemId GROUP_TREES = id("guide_trees");
    public static final SlimefunItemId GROUP_MAGICAL = id("guide_magical");
    public static final SlimefunItemId GROUP_FOODS = id("guide_foods");
    public static final SlimefunItemId GROUP_TOOLS = id("guide_tools");

    /** Upstream kitchen research path id (was research_kitchen stub). */
    public static final SlimefunItemId RESEARCH_KITCHEN = id("kitchen");
    public static final SlimefunItemId RESEARCH_MAGICAL = id("research_magical");

    private ExoticGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("Exotic Garden")
                                .tier(0)
                                .item(Plants.GRAPE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_PLANTS)
                                .displayName("Berry Bushes")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Plants.GRAPE_BUSH,
                                        Plants.BLUEBERRY_BUSH,
                                        Plants.STRAWBERRY_BUSH,
                                        Plants.TOMATO_BUSH,
                                        Plants.COWBERRY_BUSH,
                                        Plants.RED_BELL_PEPPER_BUSH)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_TREES)
                                .displayName("Fruit Trees")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(Trees.LEMON, Trees.LEMON_SAPLING, Trees.COCONUT, Trees.COCONUT_MILK)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MAGICAL)
                                .displayName("Magical Plants")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        MagicalPlants.DIRT_PLANT,
                                        MagicalPlants.DIRT_ESSENCE,
                                        MagicalPlants.NETHERITE_PLANT)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_FOODS)
                                .displayName("Foods")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(Foods.THAI_TEA, Foods.MAYO, Plants.GRAPE_JELLY_SANDWICH)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_TOOLS)
                                .displayName("Tools")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(Tools.KITCHEN, Tools.CROOK, Tools.GRASS_SEEDS)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_KITCHEN)
                                .displayName("Exotic Kitchen")
                                .cost(15)
                                .unlock(Tools.KITCHEN, Plants.GRAPE)
                                .build());
        guide.researches()
                .register(
                        Research.builder(RESEARCH_MAGICAL)
                                .displayName("Magical Botany")
                                .cost(30)
                                .unlock(MagicalPlants.DIRT_PLANT, MagicalPlants.NETHERITE_PLANT)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExoticGarden.MOD_ID, path);
    }
}
