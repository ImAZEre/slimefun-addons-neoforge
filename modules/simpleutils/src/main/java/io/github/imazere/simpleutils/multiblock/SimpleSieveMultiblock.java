package io.github.imazere.simpleutils.multiblock;

import io.github.imazere.simpleutils.items.UpstreamUtils;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/** Trapdoor-over-composter structure for {@link UpstreamUtils#SIMPLE_SIEVE}. */
public final class SimpleSieveMultiblock {
    private SimpleSieveMultiblock() {}

    public static void register(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(UpstreamUtils.SIMPLE_SIEVE))
                        .at(0, 1, 0, StructureBlockMatcher.vanilla("minecraft:oak_trapdoor"))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(UpstreamUtils.SIMPLE_SIEVE)
                        .displayName("Simple Sieve")
                        .pattern(pattern)
                        .handler(interaction -> false)
                        .build());
    }
}