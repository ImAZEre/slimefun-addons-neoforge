package io.github.imazere.supreme.gameplay;

import io.github.imazere.supreme.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Independent-bar production probe: FULL only for ids with {@link SupremeBlockEntityProductionEvidence}
 * from {@link io.github.imazere.slimefun.bridge.machine.MachineBlockEntity} survival runs — not
 * {@code worldMachines().place} harness paths ({@link SupremeHarnessProductionProbe}).
 */
public final class SupremeSurvivalProductionProbe {
    private SupremeSurvivalProductionProbe() {}

    public static boolean demonstrates(SlimefunItemId id, SlimefunApi api, MachineBehaviors behaviors) {
        return SupremeBlockEntityProductionEvidence.probeMayCountAsFull(id);
    }
}