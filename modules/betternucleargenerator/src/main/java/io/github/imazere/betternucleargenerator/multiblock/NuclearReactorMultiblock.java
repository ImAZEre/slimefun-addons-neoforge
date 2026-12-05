package io.github.imazere.betternucleargenerator.multiblock;

import java.util.Objects;

import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/**
 * Simplified nuclear reactor multiblock: reactor core with iron-block supports.
 *
 * <p>Upstream Better-Nuclear-Generator layouts are richer; heat/coolant fidelity needs
 * further core world APIs.
 */
public final class NuclearReactorMultiblock {
    private NuclearReactorMultiblock() {}

    public static void register(MultiblockRegistry multiblocks, GuideIndex guide) {
        Objects.requireNonNull(guide, "guide");
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(Machines.NUCLEAR_REACTOR))
                        .at(0, -1, 0, StructureBlockMatcher.vanilla("minecraft:iron_block"))
                        .at(1, 0, 0, StructureBlockMatcher.vanilla("minecraft:iron_block"))
                        .at(-1, 0, 0, StructureBlockMatcher.vanilla("minecraft:iron_block"))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(Machines.NUCLEAR_REACTOR)
                        .displayName("Nuclear Reactor")
                        .pattern(pattern)
                        .handler(
                                interaction ->
                                        guide.progress()
                                                .of(interaction.playerId())
                                                .canAccessItem(
                                                        guide.researches(), Machines.NUCLEAR_REACTOR))
                        .build());
    }
}
