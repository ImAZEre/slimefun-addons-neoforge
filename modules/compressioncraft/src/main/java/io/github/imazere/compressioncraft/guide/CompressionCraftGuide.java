package io.github.imazere.compressioncraft.guide;

import io.github.imazere.compressioncraft.CompressionCraft;
import io.github.imazere.compressioncraft.items.Materials;
import io.github.imazere.compressioncraft.items.UpstreamCompressionCraft;
import io.github.imazere.compressioncraft.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.guide.ItemGroup;
import io.github.imazere.slimefun.api.guide.Research;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Guide ItemGroups + starter research for CompressionCraft. */
public final class CompressionCraftGuide {
    public static final SlimefunItemId GROUP_ROOT = id("guide_root");
    public static final SlimefunItemId GROUP_MACHINES = id("guide_machines");
    public static final SlimefunItemId RESEARCH_BASICS = id("research_basics");
    public static final SlimefunItemId GROUP_UPSTREAM = id("guide_upstream");
    public static final SlimefunItemId RESEARCH_UPSTREAM = id("research_upstream");

    private CompressionCraftGuide() {}

    public static void register(GuideIndex guide) {
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_ROOT)
                                .displayName("CompressionCraft")
                                .tier(0)
                                .item(Materials.COMPRESSED_COBBLESTONE)
                                .build());
        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_MACHINES)
                                .displayName("Machines")
                                .parent(GROUP_ROOT)
                                .tier(1)
                                .items(
                                        Machines.COMPACTOR,
                                        Machines.DECOMPRESSOR,
                                        Machines.AUTO_COMPRESSOR)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_BASICS)
                                .displayName("CompressionCraft Basics")
                                .cost(10)
                                .unlock(Machines.COMPACTOR, Machines.DECOMPRESSOR, UpstreamCompressionCraft.JC_COMPRESSOR_1, UpstreamCompressionCraft.JC_COBBLESTONE_1)
                                .build());

        guide.itemGroups()
                .register(
                        ItemGroup.builder(GROUP_UPSTREAM)
                                .displayName("Upstream Catalog")
                                .parent(GROUP_ROOT)
                                .tier(2)
                                .items(
                                        UpstreamCompressionCraft.JC_COMPRESSOR_1,
                                        UpstreamCompressionCraft.JC_DECOMPRESSOR_1,
                                        UpstreamCompressionCraft.JC_COBBLESTONE_1,
                                        UpstreamCompressionCraft.JC_COBBLESTONE_6)
                                .build());

        guide.researches()
                .register(
                        Research.builder(RESEARCH_UPSTREAM)
                                .displayName("Upstream Roster")
                                .cost(15)
                                .unlock(UpstreamCompressionCraft.JC_COMPRESSOR_1, UpstreamCompressionCraft.JC_COBBLESTONE_6)
                                .build());
    }

    private static SlimefunItemId id(String path) {
        return new SlimefunItemId(CompressionCraft.MOD_ID, path);
    }
}
