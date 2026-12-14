package io.github.imazere.gastronomicon.machines;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.github.imazere.gastronomicon.items.GastroUpstreamStationMetadata;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Non-consumed upstream tools must be present in dedicated BOTH slots. */
public final class GastroStationTools {
    private GastroStationTools() {}

    public static boolean hasRequiredTools(BlockMenu menu, SlimefunItemId result, Set<Integer> toolSlots) {
        List<SlimefunItemId> required = requiredToolIds(result);
        if (required.isEmpty()) {
            return true;
        }
        List<Integer> slots = new ArrayList<>(toolSlots);
        boolean[] used = new boolean[slots.size()];
        for (SlimefunItemId need : required) {
            boolean matched = false;
            for (int i = 0; i < slots.size(); i++) {
                if (used[i]) {
                    continue;
                }
                LogicalItemStack held = menu.get(slots.get(i));
                if (held.slimefunId().filter(need::equals).isPresent()) {
                    used[i] = true;
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                return false;
            }
        }
        return true;
    }

    private static List<SlimefunItemId> requiredToolIds(SlimefunItemId result) {
        List<SlimefunItemId> ids = new ArrayList<>();
        for (String key : GastroUpstreamStationMetadata.toolKeys(result)) {
            ids.add(SlimefunItemId.parse(key));
        }
        return ids;
    }
}