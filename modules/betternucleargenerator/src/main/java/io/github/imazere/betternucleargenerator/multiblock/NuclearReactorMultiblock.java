package io.github.imazere.betternucleargenerator.multiblock;

import java.util.Objects;

import io.github.imazere.betternucleargenerator.items.Machines;
import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.guide.GuideIndex;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/**
 * Multiblock patterns for BetterNuclearGenerator.
 *
 * <p>Port-only demo {@code nuclear_reactor} keeps a small iron support. Upstream {@code
 * REACTOR_CORE} registers the CAPS123987 3D shell (lead / glass / rods / hatches / I/O).
 */
public final class NuclearReactorMultiblock {
    private NuclearReactorMultiblock() {}

    public static void register(MultiblockRegistry multiblocks, GuideIndex guide) {
        Objects.requireNonNull(guide, "guide");
        registerDemo(multiblocks, guide);
        registerUpstreamCore(multiblocks, guide);
    }

    private static void registerDemo(MultiblockRegistry multiblocks, GuideIndex guide) {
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

    private static void registerUpstreamCore(MultiblockRegistry multiblocks, GuideIndex guide) {
        MultiblockPattern.Builder builder =
                MultiblockPattern.builder()
                        .origin(StructureBlockMatcher.slimefun(UpstreamReactor.REACTOR_CORE))
                        .rotatable(true);

        // bottom / top lead slabs (y=-1 and y=5, x=-2..2, z=0..4)
        area(builder, -2, -1, 0, 2, -1, 4, UpstreamReactor.LEAD_BLOCK);
        area(builder, -2, 5, 0, 2, 5, 4, UpstreamReactor.LEAD_BLOCK);
        // glass sides
        area(builder, -1, 0, 4, 1, 4, 4, UpstreamReactor.LEAD_GLASS);
        area(builder, -2, 0, 1, -2, 4, 3, UpstreamReactor.LEAD_GLASS);
        area(builder, 2, 0, 1, 2, 4, 3, UpstreamReactor.LEAD_GLASS);
        area(builder, -1, 1, 0, 1, 4, 0, UpstreamReactor.LEAD_GLASS);
        // pillars
        area(builder, -2, 0, 0, -2, 4, 0, UpstreamReactor.LEAD_BLOCK);
        area(builder, 2, 0, 0, 2, 4, 0, UpstreamReactor.LEAD_BLOCK);
        area(builder, -2, 0, 4, -2, 4, 4, UpstreamReactor.LEAD_BLOCK);
        area(builder, 2, 0, 4, 2, 4, 4, UpstreamReactor.LEAD_BLOCK);
        // borium rods
        area(builder, -1, 0, 1, -1, 3, 1, UpstreamReactor.BORIUM_ROD);
        area(builder, 1, 0, 1, 1, 3, 1, UpstreamReactor.BORIUM_ROD);
        area(builder, 1, 0, 3, 1, 3, 3, UpstreamReactor.BORIUM_ROD);
        area(builder, -1, 0, 3, -1, 3, 3, UpstreamReactor.BORIUM_ROD);
        area(builder, 0, 0, 2, 0, 3, 2, UpstreamReactor.BORIUM_ROD);
        // hatches
        builder.at(-1, 4, 1, StructureBlockMatcher.slimefun(UpstreamReactor.REACTOR_HATCH));
        builder.at(1, 4, 1, StructureBlockMatcher.slimefun(UpstreamReactor.REACTOR_HATCH));
        builder.at(0, 4, 2, StructureBlockMatcher.slimefun(UpstreamReactor.REACTOR_HATCH));
        builder.at(-1, 4, 3, StructureBlockMatcher.slimefun(UpstreamReactor.REACTOR_HATCH));
        builder.at(1, 4, 3, StructureBlockMatcher.slimefun(UpstreamReactor.REACTOR_HATCH));
        // I/O
        builder.at(-1, 0, 0, StructureBlockMatcher.slimefun(UpstreamReactor.REACTOR_INPUT));
        builder.at(1, 0, 0, StructureBlockMatcher.slimefun(UpstreamReactor.REACTOR_OUTPUT));

        multiblocks.register(
                MultiblockDefinition.builder(UpstreamReactor.REACTOR_CORE)
                        .displayName("Reactor Core")
                        .pattern(builder.build())
                        .handler(
                                interaction ->
                                        guide.progress()
                                                .of(interaction.playerId())
                                                .canAccessItem(
                                                        guide.researches(),
                                                        UpstreamReactor.REACTOR_CORE))
                        .build());
    }

    private static void area(
            MultiblockPattern.Builder builder,
            int x1,
            int y1,
            int z1,
            int x2,
            int y2,
            int z2,
            io.github.imazere.slimefun.api.item.SlimefunItemId item) {
        for (int x = x1; x <= x2; x++) {
            for (int y = y1; y <= y2; y++) {
                for (int z = z1; z <= z2; z++) {
                    if (x == 0 && y == 0 && z == 0) {
                        continue; // origin is the core
                    }
                    builder.at(x, y, z, StructureBlockMatcher.slimefun(item));
                }
            }
        }
    }
}
