package io.github.imazere.electricspawners.guide;

import io.github.imazere.electricspawners.ElectricSpawners;
import io.github.imazere.electricspawners.items.Materials;
import io.github.imazere.electricspawners.items.UpstreamSpawners;
import io.github.imazere.electricspawners.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for ElectricSpawners. */
public final class ElectricSpawnersGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");
    /** Upstream NamespacedKey {@code electric_spawners}. */
    public static final SlimefunItemId RESEARCH_ELECTRIC_SPAWNERS = id("electric_spawners");

    private ElectricSpawnersGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("ElectricSpawners")
                                .tier(0)
                                .item(Materials.SPAWNER_CORE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.ELECTRIC_SPAWNER_ZOMBIE,
                                        Machines.ELECTRIC_SPAWNER_SKELETON,
                                        Machines.ELECTRIC_SPAWNER_COW,
                                        Machines.ESSENCE_EXTRACTOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("ElectricSpawners Basics")
                                .cost(10)
                                .unlock(Machines.ELECTRIC_SPAWNER_ZOMBIE, Machines.ELECTRIC_SPAWNER_SKELETON, UpstreamSpawners.ELECTRIC_SPAWNER_BLAZE, UpstreamSpawners.ELECTRIC_SPAWNER_CREEPER)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(UpstreamSpawners.ELECTRIC_SPAWNER_BLAZE, UpstreamSpawners.ELECTRIC_SPAWNER_CREEPER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamSpawners.ELECTRIC_SPAWNER_BLAZE, UpstreamSpawners.ELECTRIC_SPAWNER_CREEPER)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_ELECTRIC_SPAWNERS)
                                .displayName("Powered Spawners")
                                .cost(30)
                                .unlock(
                                        Machines.ELECTRIC_SPAWNER_ZOMBIE,
                                        UpstreamSpawners.ELECTRIC_SPAWNER_BLAZE,
                                        UpstreamSpawners.ELECTRIC_SPAWNER_CREEPER)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(ElectricSpawners.MOD_ID, path);
    }
}
