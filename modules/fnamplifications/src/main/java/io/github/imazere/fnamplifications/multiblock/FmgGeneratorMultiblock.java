package io.github.imazere.fnamplifications.multiblock;

import io.github.imazere.fnamplifications.items.UpstreamFnResidual;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockInteraction;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/** Upstream FMG multiblock preview (chest over FN material generator). */
public final class FmgGeneratorMultiblock {
    private static final java.util.concurrent.atomic.AtomicBoolean STRUCTURE_HANDLER_WIRED =
            new java.util.concurrent.atomic.AtomicBoolean();

    private FmgGeneratorMultiblock() {}

    public static boolean structureHandlerWired() {
        return STRUCTURE_HANDLER_WIRED.get();
    }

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
                        .handler(FmgGeneratorMultiblock::onInteract)
                        .build());
        STRUCTURE_HANDLER_WIRED.set(true);
    }

    private static boolean onInteract(MultiblockInteraction interaction) {
        return interaction.matched() != null;
    }
}