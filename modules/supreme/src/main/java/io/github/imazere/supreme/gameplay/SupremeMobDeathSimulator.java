package io.github.imazere.supreme.gameplay;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Routes mob collection through {@link io.github.imazere.supreme.bridge.SupremeMobCollectionGameEvents}
 * {@code onMobKill} (never {@code collectFromKill} from the parity probe).
 */
@FunctionalInterface
public interface SupremeMobDeathSimulator {
    void deliverKill(String entityKind, SlimefunItemId heldCollectorTool);
}