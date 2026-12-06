package io.github.imazere.mechanization.multiblock;

import java.util.Objects;

import io.github.imazere.mechanization.items.Nuclear;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/**
 * Nuclear reactor multiblock: core with cells, control rod, heat exchanger, and a water cell.
 *
 * <p>Upstream datapack uses a much richer radial heat layout; this pattern covers the heat /
 * coolant / control loop pieces exercised by {@code ReactorHeatLogic}.
 */
public final class ReactorMultiblock {
    private ReactorMultiblock() {}

    public static void register(MultiblockRegistry multiblocks, GuideIndex guide) {
        Objects.requireNonNull(guide, "guide");
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Nuclear.REACTOR_CORE))
                        .at(1, 0, 0, StructureBlockMatcher.slimefun(Nuclear.REACTOR_CELL))
                        .at(-1, 0, 0, StructureBlockMatcher.slimefun(Nuclear.WATER_REACTOR_CELL))
                        .at(0, 0, 1, StructureBlockMatcher.slimefun(Nuclear.CONTROL_ROD))
                        .at(0, 0, -1, StructureBlockMatcher.slimefun(Nuclear.HEAT_EXCHANGER))
                        .at(0, 1, 0, StructureBlockMatcher.slimefun(Nuclear.STEAM_CONDENSER))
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
