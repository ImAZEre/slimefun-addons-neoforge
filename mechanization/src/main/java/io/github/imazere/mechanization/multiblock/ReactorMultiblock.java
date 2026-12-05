package io.github.imazere.mechanization.multiblock;

import java.util.Objects;

import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/**
 * Simplified reactor multiblock: core at origin with adjacent reactor cells.
 *
 * <p>Upstream datapack uses a much richer nuclear layout; full geometry parity needs world
 * structure APIs and heat/fluid simulation (see port gaps).
 */
public final class ReactorMultiblock {
    private ReactorMultiblock() {}

    public static void register(MultiblockRegistry multiblocks, GuideIndex guide) {
        Objects.requireNonNull(guide, "guide");
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Nuclear.REACTOR_CORE))
                        .at(1, 0, 0, StructureBlockMatcher.slimefun(Nuclear.REACTOR_CELL))
                        .at(-1, 0, 0, StructureBlockMatcher.slimefun(Nuclear.REACTOR_CELL))
                        .at(0, 0, 1, StructureBlockMatcher.slimefun(Nuclear.CONTROL_ROD))
                        .at(0, 0, -1, StructureBlockMatcher.slimefun(Nuclear.HEAT_EXCHANGER))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(Nuclear.REACTOR_CORE)
                        .displayName("Nuclear Reactor")
                        .pattern(pattern)
                        .handler(
                                interaction ->
                                        guide.progress()
                                                .of(interaction.playerId())
                                                .canAccessItem(
                                                        guide.researches(), Nuclear.REACTOR_CORE))
                        .build());
    }
}
