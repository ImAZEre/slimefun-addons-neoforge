package io.github.imazere.foxymachines.multiblock;

import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;

/**
 * Simplified sacrificial altar: pressure-plate mat at origin with brick ring + soul torch.
 *
 * <p>Upstream uses a richer ritual layout; full parity needs world FX (see port gaps).
 */
public final class SacrificialAltarMultiblock {
    private SacrificialAltarMultiblock() {}

    public static void register(MultiblockRegistry multiblocks) {
        MultiblockPattern pattern =
                MultiblockPattern.builder()
                        .origin(
                                StructureBlockMatcher.slimefun(
                                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE))
                        .at(
                                1,
                                0,
                                0,
                                StructureBlockMatcher.slimefun(
                                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS))
                        .at(
                                -1,
                                0,
                                0,
                                StructureBlockMatcher.slimefun(
                                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS))
                        .at(
                                0,
                                0,
                                1,
                                StructureBlockMatcher.slimefun(
                                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS))
                        .at(
                                0,
                                0,
                                -1,
                                StructureBlockMatcher.slimefun(
                                        Machines.SACRIFICIAL_ALTAR_BLACKSTONE_BRICKS))
                        .at(
                                0,
                                1,
                                0,
                                StructureBlockMatcher.slimefun(Machines.SACRIFICIAL_ALTAR_SOUL_TORCH))
                        .rotatable(true)
                        .build();

        multiblocks.register(
                MultiblockDefinition.builder(Machines.SACRIFICIAL_ALTAR_BLACKSTONE_PRESSURE_PLATE)
                        .displayName("Sacrificial Altar")
                        .pattern(pattern)
                        .handler(interaction -> true)
                        .build());
    }
}
