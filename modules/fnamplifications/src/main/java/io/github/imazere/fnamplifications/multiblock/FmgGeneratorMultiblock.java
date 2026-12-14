package io.github.imazere.fnamplifications.multiblock;

import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/** Upstream FMG multiblock preview (chest over FN material generator). */
public final class FmgGeneratorMultiblock {
    private FmgGeneratorMultiblock() {}

    public static void register(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(UpstreamFnResidual.FMG_GENERATOR_DIRT))
                        .at(0, 1, 0, StructureBlockMatcher.vanilla("minecraft:chest"))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(UpstreamFnResidual.FMG_GENERATOR_MULTIBLOCK)
                        .displayName("FN Material Generator Multiblock")
                        .pattern(pattern)
                        .handler(interaction -> true)
                        .build());
    }
}