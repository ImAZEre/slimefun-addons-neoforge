package io.github.imazere.gastronomicon.machines;

import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Delegates to {@link GastroRecipeMeta} (upstream tool sets; tools sit outside the ingredient grid). */
public final class MultiStoveToolRequirements {
    public static final int TOOL_SLOT = GastroRecipeMeta.TOOL_SLOT;

    private MultiStoveToolRequirements() {}

    public static boolean hasRequiredTool(BlockMenu menu, SlimefunItemId result) {
        return GastroRecipeMeta.hasRequiredTools(menu, result);
    }
}
