package io.github.imazere.supreme.bridge;

import io.github.imazere.supreme.gameplay.SupremeSurvivalProbeSession;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Survival mob collection entry shared by {@link SupremeMobCollectionGameEvents#onMobKill} and the
 * parity harness (harness must not call {@code collectFromKill} from {@code SupremeProductionProbe}).
 */
public final class SupremeMobKillSurvival {
    private SupremeMobKillSurvival() {}

    public static void deliverKillForParity(String entityKind, SlimefunItemId heldCollectorTool) {
        SupremeSurvivalProbeSession.markSyntheticLivingDeathDelivered();
        SupremeMobCollectionGameEvents.enqueueValidatedKill(entityKind, heldCollectorTool);
    }
}