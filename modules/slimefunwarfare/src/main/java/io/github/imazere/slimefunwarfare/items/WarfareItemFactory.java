package io.github.imazere.slimefunwarfare.items;

import io.github.imazere.slimefunwarfare.SlimefunWarfare;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Shared Slimefun item constructors for the warfare catalog. */
public final class WarfareItemFactory {
    private WarfareItemFactory() {}

    public static SlimefunItemId id(String path) {
        return new SlimefunItemId(SlimefunWarfare.MOD_ID, path);
    }

    public static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
