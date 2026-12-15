package io.github.imazere.slimefunwarfare.gameplay;

import io.github.imazere.slimefunwarfare.items.Melee;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

public final class WarfareMeleeRuntime {
    public static final long ENERGY_BLADE_HIT_J = 5L;

    private static volatile boolean energyBladeDebitWired;
    private static volatile boolean meleeListenersWired;

    private WarfareMeleeRuntime() {}

    public static void markEnergyBladeDebitWired() {
        energyBladeDebitWired = true;
    }

    public static void markMeleeListenersWired() {
        meleeListenersWired = true;
    }

    public static boolean tryConsumeEnergyBladeHit(java.util.UUID player) {
        if (!PowerSuitEnergy.tryConsumeJoules(player, ENERGY_BLADE_HIT_J)) {
            return false;
        }
        markEnergyBladeDebitWired();
        return true;
    }

    public static boolean energyBladeWired() {
        return meleeListenersWired && ENERGY_BLADE_HIT_J == 5L;
    }

    public static boolean battleAxeWired() {
        return meleeListenersWired;
    }

    public static boolean osmiumSwordWired() {
        return meleeListenersWired;
    }
}