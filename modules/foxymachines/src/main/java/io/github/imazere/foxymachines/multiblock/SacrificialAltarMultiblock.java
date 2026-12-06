package io.github.imazere.foxymachines.multiblock;

import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;

/**
 * Sacrificial altar: pressure-plate mat at origin with brick-ring pedestals + soul torch.
 *
 * <p>Ring bricks host 1-slot pedestal menus; the mat holds catalyst + result. Interact runs
 * {@link SacrificialAltarRitual} against live menus when present, otherwise falls back to a
 * catalyst-only recipe probe.
 */
public final class SacrificialAltarMultiblock {
    private SacrificialAltarMultiblock() {}

    public static void register(
            MultiblockRegistry multiblocks, RecipeRegistry recipes, BlockMenuRegistry menus) {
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
                        .handler(interaction -> {
                            if (SacrificialAltarRitual.tryCraft(
                                            menus,
                                            recipes,
                                            interaction.matched(),
                                            interaction.playerId())
                                    .isPresent()) {
                                return true;
                            }
                            // Menus absent / empty: still acknowledge when catalyst recipes exist.
                            return SacrificialAltarRitual.hasProbeRecipe(recipes);
                        })
                        .build());
    }
}
