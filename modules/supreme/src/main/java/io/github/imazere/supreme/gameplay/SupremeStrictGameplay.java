package io.github.imazere.supreme.gameplay;

import io.github.imazere.supreme.items.UpstreamSupreme;
import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Production-path checks beyond recipe matching (Bound* / cycle-only husks ≠ FULL). */
public final class SupremeStrictGameplay {
    private SupremeStrictGameplay() {}

    public static boolean satisfies(SlimefunItemId id, SlimefunApi api, MachineBehaviors behaviors) {
        if (UpstreamSupreme.isPortOnly(id)) {
            return false;
        }
        return SupremeProductionProbe.demonstratesProduction(id, api, behaviors);
    }
}