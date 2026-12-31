package io.github.imazere.supreme.gameplay;

import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Parity entry: independent survival-shaped production only. */
public final class SupremeProductionProbe {
    private SupremeProductionProbe() {}

    public static boolean demonstratesProduction(SlimefunItemId id, SlimefunApi api, MachineBehaviors behaviors) {
        return SupremeSurvivalProductionProbe.demonstrates(id, api, behaviors);
    }
}