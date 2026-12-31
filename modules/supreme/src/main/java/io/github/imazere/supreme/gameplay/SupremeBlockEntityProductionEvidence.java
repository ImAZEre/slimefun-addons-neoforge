package io.github.imazere.supreme.gameplay;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Pass-8 independent FULL: recorded only after {@link MachineBlockEntity} survival production, not harness
 * {@code worldMachines().place} shortcuts.
 */
public final class SupremeBlockEntityProductionEvidence {
    /** In-memory only — cleared each GameTest; never written to disk or shared with JUnit JVMs. */
    private static final Map<SlimefunItemId, Record> VERIFIED = new ConcurrentHashMap<>();

    private SupremeBlockEntityProductionEvidence() {}

    public record Record(
            boolean machineBlockEntityOnServerLevel,
            boolean levelWorldEnvironmentViewOnly,
            boolean blockEntityAttachedMenu,
            boolean livingDeathMobCollection,
            boolean quarryMultiblockInWorld,
            boolean demonstratedOutput) {}

    /** Parity probe FULL may only reflect ids with complete independent evidence. */
    public static boolean probeMayCountAsFull(SlimefunItemId productId) {
        Record record = VERIFIED.get(productId);
        if (record == null || !record.demonstratedOutput) {
            return false;
        }
        if (!record.machineBlockEntityOnServerLevel
                || !record.levelWorldEnvironmentViewOnly
                || !record.blockEntityAttachedMenu) {
            return false;
        }
        if (SupremeIndependentProductionBar.requiresLivingDeathEvidence(productId)
                && !record.livingDeathMobCollection) {
            return false;
        }
        if (SupremeIndependentProductionBar.requiresQuarryMultiblockEvidence(productId)
                && !record.quarryMultiblockInWorld) {
            return false;
        }
        return true;
    }

    public static void clear() {
        VERIFIED.clear();
    }

    public static long verifiedFullCount() {
        return VERIFIED.keySet().stream().filter(SupremeBlockEntityProductionEvidence::probeMayCountAsFull).count();
    }

    public static void record(SlimefunItemId productId, Record record) {
        VERIFIED.put(productId, record);
    }
}