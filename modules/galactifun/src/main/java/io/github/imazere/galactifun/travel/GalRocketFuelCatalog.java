package io.github.imazere.galactifun.travel;

import java.util.Map;
import java.util.Optional;

import io.github.imazere.galactifun.items.Gases;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Upstream {@code ChemicalRocket} / {@code IonRocket} allowed fuels and efficiencies. */
public final class GalRocketFuelCatalog {
    private static final SlimefunItemId OIL_BUCKET = SlimefunItemId.parse("slimefun:oil_bucket");
    private static final SlimefunItemId FUEL_BUCKET = SlimefunItemId.parse("slimefun:fuel_bucket");

    private static final Map<SlimefunItemId, Double> CHEMICAL =
            Map.ofEntries(
                    Map.entry(OIL_BUCKET, 0.5),
                    Map.entry(Gases.HYDROCARBONS, 0.5),
                    Map.entry(FUEL_BUCKET, 1.0),
                    Map.entry(Gases.HYDROGEN, 3.5),
                    Map.entry(Gases.AMMONIA, 4.0),
                    Map.entry(Gases.METHANE, 6.0));

    private static final Map<SlimefunItemId, Double> ION = Map.of(Gases.ARGON, 18.0);

    private GalRocketFuelCatalog() {}

    public static Optional<Double> efficiency(SlimefunItemId rocketId, SlimefunItemId fuelId) {
        if (GalRocketProfile.forRocket(rocketId).map(GalRocketProfile::ionRocket).orElse(false)) {
            return Optional.ofNullable(ION.get(fuelId));
        }
        return Optional.ofNullable(CHEMICAL.get(fuelId));
    }

    public static boolean acceptsFuel(SlimefunItemId rocketId, SlimefunItemId fuelId) {
        return efficiency(rocketId, fuelId).isPresent();
    }

    public static boolean isFuelItem(SlimefunItemId fuelId) {
        return CHEMICAL.containsKey(fuelId) || ION.containsKey(fuelId);
    }
}