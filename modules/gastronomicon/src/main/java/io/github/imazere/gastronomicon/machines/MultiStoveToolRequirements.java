package io.github.imazere.gastronomicon.machines;

import java.util.Optional;

import io.github.imazere.gastronomicon.items.GastroUpstreamStationMetadata;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Non-consumed tool in multi-stove slot 10 (upstream recipe tool sets). */
public final class MultiStoveToolRequirements {
    public static final int TOOL_SLOT = 10;

    private MultiStoveToolRequirements() {}

    public static boolean hasRequiredTool(BlockMenu menu, SlimefunItemId result) {
        Optional<SlimefunItemId> tool = GastroUpstreamStationMetadata.multiStoveTool(result);
        if (tool.isEmpty()) {
            return true;
        }
        LogicalItemStack held = menu.get(TOOL_SLOT);
        return held.slimefunId().filter(id -> id.equals(tool.get())).isPresent();
    }
}