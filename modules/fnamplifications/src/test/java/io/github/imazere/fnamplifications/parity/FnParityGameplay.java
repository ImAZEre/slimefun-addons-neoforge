package io.github.imazere.fnamplifications.parity;

import io.github.imazere.fnamplifications.gameplay.FnParityTier;
import io.github.imazere.fnamplifications.gameplay.FnParityTiers;
import io.github.imazere.fnamplifications.gameplay.FnStrictGameplay;
import io.github.imazere.fnamplifications.machines.MachineBehaviors;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Gameplay tier expectations for strict FULL (beyond recipe + obtainability). */
final class FnParityGameplay {
    private FnParityGameplay() {}

    static boolean isPortOnly(SlimefunItemId id) {
        return switch (id.path()) {
            case "scrap",
                    "metal_scrap",
                    "amplifier_chip",
                    "fal_alloy",
                    "power_crystal",
                    "scrap_recycler",
                    "amplifier_station",
                    "fal_generator" -> true;
            default -> false;
        };
    }

    static FnParityTier tier(SlimefunItemId id) {
        return FnParityTiers.tier(id);
    }

    static boolean satisfiesGameplay(SlimefunItemId id, FnParityTier tier, SlimefunApi api, MachineBehaviors behaviors) {
        return switch (tier) {
            case DOCUMENTED_RESIDUAL, ASSET -> true;
            default -> FnStrictGameplay.satisfies(id, tier, api, behaviors);
        };
    }
}