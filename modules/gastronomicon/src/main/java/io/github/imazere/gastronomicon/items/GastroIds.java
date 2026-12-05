package io.github.imazere.gastronomicon.items;

import io.github.imazere.gastronomicon.Gastronomicon;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Shared ID helpers for Gastronomicon catalog classes. */
public final class GastroIds {
    private GastroIds() {}

    public static SlimefunItemId id(String path) {
        return new SlimefunItemId(Gastronomicon.MOD_ID, path);
    }

    public static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }
}
