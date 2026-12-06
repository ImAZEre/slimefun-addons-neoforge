package io.github.imazere.mechanization.gadgets;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.slimefun.api.item.ItemCharge;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Extreme Plasma Annihilator Cannon combat drain for {@link Gadgets#EPAC}.
 *
 * <p>Each shot consumes charge and returns a damage / range payload for combat bridges.
 */
public final class MechEpacLogic {
    public static final float CAPACITY = 200f;
    public static final float COST_PER_SHOT = 4f;
    public static final double DAMAGE = 12.0d;
    public static final double RANGE = 32.0d;

    private MechEpacLogic() {}

    public record ShotResult(double damage, double range, float chargeRemaining) {}

    public static boolean isEpac(SlimefunItemId id) {
        return Gadgets.EPAC.equals(Objects.requireNonNull(id, "id"));
    }

    public static Optional<ShotResult> tryShoot(ItemCharge charge) {
        Objects.requireNonNull(charge, "charge");
        if (!charge.remove(COST_PER_SHOT)) {
            return Optional.empty();
        }
        return Optional.of(new ShotResult(DAMAGE, RANGE, charge.stored()));
    }

    public static ItemCharge fullCharge() {
        return new ItemCharge(CAPACITY, CAPACITY);
    }
}
