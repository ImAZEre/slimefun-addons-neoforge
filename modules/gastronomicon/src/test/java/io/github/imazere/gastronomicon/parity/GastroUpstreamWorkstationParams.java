package io.github.imazere.gastronomicon.parity;

import io.github.imazere.gastronomicon.items.Machines;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Frozen upstream workstation timing / energy constants (partial parity matrix). */
public final class GastroUpstreamWorkstationParams {
    private GastroUpstreamWorkstationParams() {}

    public record TierParams(long energyPerTick, int ticksPerCycle, int batchCount) {}

    public static TierParams fishingNet(SlimefunItemId id) {
        if (id.equals(Machines.FISHING_NET)) {
            return new TierParams(8L, 40, 1);
        }
        if (id.equals(Machines.FISHING_NET_I)) {
            return new TierParams(8L, 32, 1);
        }
        if (id.equals(Machines.FISHING_NET_II)) {
            return new TierParams(12L, 24, 2);
        }
        if (id.equals(Machines.FISHING_NET_III)) {
            return new TierParams(16L, 16, 4);
        }
        throw new IllegalArgumentException("not a fishing net: " + id);
    }

    public static TierParams electricKitchen(SlimefunItemId id) {
        if (id.equals(Machines.ELECTRIC_KITCHEN) || id.equals(Machines.ELECTRIC_KITCHEN_I)) {
            return new TierParams(32L, 16, 1);
        }
        if (id.equals(Machines.ELECTRIC_KITCHEN_II)) {
            return new TierParams(48L, 12, 1);
        }
        if (id.equals(Machines.ELECTRIC_KITCHEN_III)) {
            return new TierParams(64L, 8, 1);
        }
        throw new IllegalArgumentException("not an electric kitchen: " + id);
    }

    public static int huntingTrapTicks() {
        return 60;
    }

    public static int crabTrapTicks() {
        return 48;
    }
}