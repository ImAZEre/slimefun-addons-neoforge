package io.github.imazere.fluffymachines.multiblock;

import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.fluffymachines.items.Machines;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/**
 * Simple crank generator multiblock: crank block at origin with an iron block below.
 */
public final class CrankGeneratorMultiblock {
    public static final AtomicInteger CRANK_USES = new AtomicInteger();

    private CrankGeneratorMultiblock() {}

    public static void register(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Machines.CRANK_GENERATOR))
                        .at(0, -1, 0, StructureBlockMatcher.vanilla("minecraft:iron_block"))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(Machines.CRANK_GENERATOR)
                        .displayName("Crank Generator")
                        .pattern(pattern)
                        .handler(interaction -> {
                            CRANK_USES.incrementAndGet();
                            return true;
                        })
                        .build());
    }
}
