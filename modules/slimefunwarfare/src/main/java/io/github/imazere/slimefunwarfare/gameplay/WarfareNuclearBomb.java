package io.github.imazere.slimefunwarfare.gameplay;

import io.github.imazere.slimefunwarfare.combat.WarfareThrowableFire;
import io.github.imazere.slimefunwarfare.items.Explosives;
import io.github.imazere.slimefun.api.SlimefunApi;

/** Distinct nuclear explosive path (high-yield projectile, not empty-grenade alias). */
public final class WarfareNuclearBomb {
    private static volatile boolean detonationPathWired;

    private WarfareNuclearBomb() {}

    public static void markDetonationPathWired() {
        detonationPathWired = true;
    }

    public static boolean wired(SlimefunApi api) {
        return detonationPathWired
                && api.combat().getProjectile(Explosives.NUCLEAR_BOMB).isPresent()
                && WarfareThrowableFire.grenadeWired(api, Explosives.NUCLEAR_BOMB);
    }
}