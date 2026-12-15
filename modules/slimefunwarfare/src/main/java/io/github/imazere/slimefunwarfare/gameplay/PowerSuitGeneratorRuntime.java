package io.github.imazere.slimefunwarfare.gameplay;

import java.util.UUID;

import io.github.imazere.slimefunwarfare.items.PowerSuits;

/** Recharges {@link PowerSuitEnergy} while a player carries a power suit generator. */
public final class PowerSuitGeneratorRuntime {
    public static final long RECHARGE_J_PER_TICK = 2L;

    private static volatile boolean generationLoopWired;

    private PowerSuitGeneratorRuntime() {}

    public static void markGenerationLoopWired() {
        generationLoopWired = true;
    }

    public static boolean wired() {
        return generationLoopWired;
    }

    public static void tickPlayer(UUID player, boolean carryingGenerator, boolean wearingSuitPiece) {
        if (player == null || !carryingGenerator || !wearingSuitPiece) {
            return;
        }
        markGenerationLoopWired();
        PowerSuitEnergy.addJoules(player, RECHARGE_J_PER_TICK);
    }

    public static boolean isGeneratorItem(io.github.imazere.slimefun.api.item.SlimefunItemId id) {
        return PowerSuits.POWER_SUIT_GENERATOR.equals(id);
    }
}