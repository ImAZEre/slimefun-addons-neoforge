package io.github.imazere.supreme.parity;

import io.github.imazere.supreme.bridge.SupremeMobKillSurvival;
import io.github.imazere.supreme.gameplay.SupremeMobDeathSimulator;

/** Parity harness routes mob kills through {@link SupremeMobKillSurvival} (not direct {@code collectFromKill}). */
public final class SupremeProbeMobKill {
    private SupremeProbeMobKill() {}

    public static SupremeMobDeathSimulator livingDeathSimulator() {
        return SupremeMobKillSurvival::deliverKillForParity;
    }
}