package io.github.imazere.galactifun.atmosphere;

import java.util.Map;
import java.util.UUID;

import io.github.imazere.galactifun.universe.GalAtmosphere;
import io.github.imazere.galactifun.universe.GalAtmosphericEffect;
import io.github.imazere.galactifun.universe.GalPlanet;

public final class GalAtmosphereLogic {
    private GalAtmosphereLogic() {}

    public record TickResult(boolean suffocating, double damage, Map<GalAtmosphericEffect, Integer> effectDamage) {}

    public static TickResult tickPlanet(
            GalPlanet planet,
            GalSpaceSuitState suits,
            GalProtectionManager protection,
            String dimensionId,
            net.minecraft.core.BlockPos blockPos,
            UUID playerId,
            boolean sealed,
            int ticksSinceLastBreath) {
        GalAtmosphere atmosphere = planet.atmosphere();
        boolean suffocating = false;
        double damage = 0;
        java.util.EnumMap<GalAtmosphericEffect, Integer> effectDamage = new java.util.EnumMap<>(GalAtmosphericEffect.class);

        if (atmosphere.requiresOxygenTank() && !sealed) {
            boolean breathed = suits.consumeOxygen(playerId, ticksSinceLastBreath);
            if (!breathed) {
                suffocating = true;
                damage += Math.max(2, ticksSinceLastBreath / 10.0);
            }
        } else if (!atmosphere.requiresOxygenTank() && atmosphere.oxygenPercent() >= 16.0) {
            suits.setOxygen(playerId, 0);
        }

        for (var entry : atmosphere.effects().entrySet()) {
            GalSuitStat stat =
                    switch (entry.getKey()) {
                        case HEAT -> GalSuitStat.HEAT;
                        case COLD -> GalSuitStat.COLD;
                        case RADIATION -> GalSuitStat.RADIATION;
                    };
            int mitigation =
                    suits.protection(stat, playerId)
                            + protection.protectionAt(
                                    dimensionId,
                                    blockPos,
                                    entry.getKey());
            int applied = Math.max(0, entry.getValue() - mitigation);
            if (applied > 0) {
                effectDamage.put(entry.getKey(), applied);
                damage += applied;
            }
        }

        return new TickResult(suffocating, damage, effectDamage);
    }
}