package io.github.imazere.galactifun.travel;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.slimefun.api.item.SlimefunItemId;

/** Fuel stored on a launch pad (upstream rocket block {@code fuel} + {@code fuelType}). */
public final class GalLaunchPadFuelTank {
    private int fuel;
    private SlimefunItemId fuelType;

    public int fuel() {
        return fuel;
    }

    public Optional<SlimefunItemId> fuelType() {
        return Optional.ofNullable(fuelType);
    }

    public void clear() {
        fuel = 0;
        fuelType = null;
    }

    /** Returns false when the held fuel type conflicts with the tank's current type. */
    public boolean tryAdd(SlimefunItemId fuelId, int units, int capacity) {
        Objects.requireNonNull(fuelId, "fuelId");
        if (units <= 0) {
            return false;
        }
        if (fuelType != null && !fuelType.equals(fuelId)) {
            return false;
        }
        if (fuelType == null) {
            fuelType = fuelId;
        }
        fuel = Math.min(capacity, fuel + units);
        return true;
    }

    public int consume(int amount) {
        int used = Math.min(fuel, amount);
        fuel -= used;
        if (fuel <= 0) {
            clear();
        }
        return used;
    }

    public static String padKey(String dimensionId, int originX, int originY, int originZ) {
        return dimensionId + "@" + originX + "," + originY + "," + originZ;
    }
}