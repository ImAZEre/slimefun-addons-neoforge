package io.github.imazere.foxymachines.multiblock;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.altar.AncientAltarRitual;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.inventory.BlockMenuRegistry;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.multiblock.MatchedMultiblock;
import io.github.imazere.slimefun.api.multiblock.RelativeBlockPos;
import io.github.imazere.slimefun.api.recipe.RecipeRegistry;
import io.github.imazere.slimefun.api.recipe.SlimefunRecipe;

/**
 * World-bound sacrificial altar ritual: mat catalyst + ring-brick pedestal menus.
 *
 * <p>Ring bricks act as pedestals (1-slot INPUT). The mat holds catalyst INPUT + result OUTPUT.
 * Dimension candidates cover unit-test keys ({@code overworld}) and live BE keys
 * ({@code minecraft:overworld}).
 *
 * <p>Held-item catalyst deposit uses {@link #tryDepositHeldCatalyst} from block interact; automatic
 * player-give (no held context) remains unsupported for {@code MultiblockInteraction}.
 */
public final class SacrificialAltarRitual {
    /** Catalyst INPUT slot on the sacrificial mat menu. */
    public static final int MAT_CATALYST_SLOT = 11;
    /** Result OUTPUT slot on the sacrificial mat menu. */
    public static final int MAT_OUTPUT_SLOT = 15;
    /** Offering INPUT slot on each ring-brick pedestal menu. */
    public static final int PEDESTAL_SLOT = 4;

    private static final int[][] PEDESTAL_OFFSETS = {
        {1, 0, 0},
        {-1, 0, 0},
        {0, 0, 1},
        {0, 0, -1}
    };

    private static final List<String> DIMENSION_CANDIDATES = List.of(
            "overworld",
            "minecraft:overworld",
            "the_nether",
            "minecraft:the_nether",
            "the_end",
            "minecraft:the_end");

    private SacrificialAltarRitual() {}

    /**
     * Reads mat/pedestal menus around {@code matched}, runs {@link AncientAltarRitual}, and on
     * success consumes catalyst + offerings then writes the result to the mat OUTPUT slot.
     *
     * @return the matched recipe when a craft was applied
     */
    public static Optional<SlimefunRecipe> tryCraft(
            BlockMenuRegistry menus, RecipeRegistry recipes, MatchedMultiblock matched) {
        Objects.requireNonNull(menus, "menus");
        Objects.requireNonNull(recipes, "recipes");
        Objects.requireNonNull(matched, "matched");

        Optional<BlockMenu> matMenu = findMenu(menus, matched.originX(), matched.originY(), matched.originZ());
        if (matMenu.isEmpty()) {
            return Optional.empty();
        }

        LogicalItemStack catalyst = matMenu.get().get(MAT_CATALYST_SLOT);
        List<LogicalItemStack> pedestals = new ArrayList<>(4);
        List<BlockMenu> pedestalMenus = new ArrayList<>(4);
        for (int[] offset : PEDESTAL_OFFSETS) {
            RelativeBlockPos rotated =
                    RelativeBlockPos.of(offset[0], offset[1], offset[2]).rotateY(matched.facing());
            Optional<BlockMenu> pedestal = findMenu(
                    menus,
                    matched.originX() + rotated.x(),
                    matched.originY() + rotated.y(),
                    matched.originZ() + rotated.z());
            if (pedestal.isEmpty()) {
                continue;
            }
            LogicalItemStack stack = pedestal.get().get(PEDESTAL_SLOT);
            if (!stack.isEmpty()) {
                pedestals.add(stack);
                pedestalMenus.add(pedestal.get());
            }
        }

        Optional<SlimefunRecipe> recipe = AncientAltarRitual.findRecipe(recipes, catalyst, pedestals);
        if (recipe.isEmpty()) {
            return Optional.empty();
        }

        matMenu.get().clear(MAT_CATALYST_SLOT);
        for (BlockMenu pedestal : pedestalMenus) {
            pedestal.clear(PEDESTAL_SLOT);
        }
        matMenu.get().set(MAT_OUTPUT_SLOT, LogicalItemStack.ofSlimefun(recipe.get().result(), 1));
        return recipe;
    }

    /** Probe-only match without mutating menus (used when menus are absent). */
    public static boolean hasProbeRecipe(RecipeRegistry recipes) {
        return AncientAltarRitual.findRecipe(
                                recipes,
                                LogicalItemStack.ofSlimefun(
                                        io.github.imazere.foxymachines.items.Materials.BLOOD, 1),
                                List.of())
                        .isPresent()
                || AncientAltarRitual.findRecipe(
                                recipes,
                                LogicalItemStack.ofSlimefun(
                                        io.github.imazere.foxymachines.items.Materials.POSEIDONS_BLESSING,
                                        1),
                                List.of())
                        .isPresent();
    }

    /**
     * Deposits one held Slimefun item into the mat {@link #MAT_CATALYST_SLOT} when empty.
     *
     * @return true when an item was deposited
     */
    public static boolean tryDepositHeldCatalyst(
            BlockMenuRegistry menus, int originX, int originY, int originZ, SlimefunItemId heldItemId) {
        Objects.requireNonNull(menus, "menus");
        Objects.requireNonNull(heldItemId, "heldItemId");
        Optional<BlockMenu> matMenu = findMenu(menus, originX, originY, originZ);
        if (matMenu.isEmpty()) {
            return false;
        }
        if (!matMenu.get().get(MAT_CATALYST_SLOT).isEmpty()) {
            return false;
        }
        matMenu.get().set(MAT_CATALYST_SLOT, LogicalItemStack.ofSlimefun(heldItemId, 1));
        return true;
    }

    static Optional<BlockMenu> findMenu(BlockMenuRegistry menus, int x, int y, int z) {
        for (String dimension : DIMENSION_CANDIDATES) {
            Optional<BlockMenu> menu = menus.get(MachineLocation.of(dimension, x, y, z));
            if (menu.isPresent()) {
                return menu;
            }
        }
        return Optional.empty();
    }
}
