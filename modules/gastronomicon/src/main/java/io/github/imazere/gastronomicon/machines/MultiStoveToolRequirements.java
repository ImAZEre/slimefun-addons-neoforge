package io.github.imazere.gastronomicon.machines;

import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Multi-stove tool gating (delegates to {@link GastroStationTools}). */
public final class MultiStoveToolRequirements {
    public static final int TOOL_SLOT = 10;

    private MultiStoveToolRequirements() {}

    public static boolean hasRequiredTool(BlockMenu menu, SlimefunItemId result) {
        return GastroStationTools.hasRequiredTools(menu, result, GastroStationToolSlots.COMPACT);
    }
}