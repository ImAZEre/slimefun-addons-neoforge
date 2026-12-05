package io.github.imazere.exoticgarden.items;

import io.github.imazere.exoticgarden.ExoticGarden;
import io.github.imazere.slimefun.api.item.SlimefunItem;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Shared ID / item helpers for ExoticGarden catalog classes. */
public final class EgIds {
    private EgIds() {}

    public static SlimefunItemId id(String path) {
        return new SlimefunItemId(ExoticGarden.MOD_ID, path);
    }

    public static SlimefunItem item(SlimefunItemId id, String displayName) {
        return new SlimefunItem(id, displayName);
    }

    public static SlimefunItem item(String path, String displayName) {
        return item(id(path), displayName);
    }
}
