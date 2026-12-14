package io.github.imazere.dynatech.multiblock;

import java.util.concurrent.atomic.AtomicInteger;

import io.github.imazere.dynatech.items.Tools;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/**
 * Wither skeleton golem builder: carved pumpkin above polished blackstone pedestal (upstream layout).
 */
public final class WitherGolemMultiblock {
    public static final AtomicInteger SPAWNS = new AtomicInteger();

    private WitherGolemMultiblock() {}

    public static void register(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Tools.WITHER_SKELETON_GOLEM))
                        .at(0, 1, 0, StructureBlockMatcher.vanilla("minecraft:carved_pumpkin"))
                        .at(0, -1, 0, StructureBlockMatcher.vanilla("minecraft:polished_blackstone"))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(Tools.WITHER_SKELETON_GOLEM)
                        .displayName("Wither Golem")
                        .pattern(pattern)
                        .handler(interaction -> {
                            SPAWNS.incrementAndGet();
                            return true;
                        })
                        .build());
    }
}