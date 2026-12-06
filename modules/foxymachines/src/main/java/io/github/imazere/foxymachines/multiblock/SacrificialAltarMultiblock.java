package io.github.imazere.foxymachines.multiblock;

import java.util.List;

import io.github.imazere.foxymachines.items.Machines;
import io.github.imazere.foxymachines.items.Materials;
import io.github.imazere.slimefun.api.altar.AncientAltarRitual;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.multiblock.MultiblockDefinition;
import io.github.imazere.slimefun.api.multiblock.MultiblockPattern;
import io.github.imazere.slimefun.api.multiblock.MultiblockRegistry;
import io.github.imazere.slimefun.api.multiblock.StructureBlockMatcher;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;

/**
 * Simplified sacrificial altar: pressure-plate mat at origin with brick ring + soul torch.
 *
 * <p>Interact handler probes {@link AncientAltarRitual} for cursed/celestial shard recipes; full
 * pedestal BE inventories remain future work.
 */
public final class SacrificialAltarMultiblock {
    private SacrificialAltarMultiblock() {}

    public static void register(MultiblockRegistry multiblocks, RecipeRegistry recipes) {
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
                        .handler(interaction -> AncientAltarRitual.findRecipe(
                                        recipes,
                                        LogicalItemStack.ofSlimefun(Materials.BLOOD, 1),
                                        List.of())
                                .isPresent()
                                || AncientAltarRitual.findRecipe(
                                                recipes,
                                                LogicalItemStack.ofSlimefun(
                                                        Materials.POSEIDONS_BLESSING, 1),
                                                List.of())
                                        .isPresent())
                        .build());
    }
}
