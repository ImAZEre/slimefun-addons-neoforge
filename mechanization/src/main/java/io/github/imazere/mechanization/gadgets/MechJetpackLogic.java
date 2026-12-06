package io.github.imazere.mechanization.gadgets;

import java.util.Objects;
import java.util.Optional;

import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.slimefun.api.catalog.gameplay.JetpackFlight;
import io.github.imazere.slimefun.api.catalog.gameplay.JetpackSpec;
import io.github.imazere.slimefun.api.item.ItemCharge;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Mechanization modular jetpack thrust using core {@link ItemCharge} / {@link JetpackFlight}
 * numbers, keyed on {@link Gadgets#JETPACK} (datapack modular jetpack).
 */
public final class MechJetpackLogic {
    /** Datapack-scaled thrust (between steel and damascus jetpacks). */
    public static final double THRUST = 0.55d;
    /** Energy capacity in charge units. */
    public static final float CAPACITY = 80f;

    private MechJetpackLogic() {}

    public static boolean isMechJetpack(SlimefunItemId id) {
        return Gadgets.JETPACK.equals(Objects.requireNonNull(id, "id"));
    }

    /**
     * Attempts one crouch-thrust tick. Uses the same cost as upstream Slimefun jetpacks ({@link
     * JetpackSpec#THRUST_COST}) against a Mechanization charge buffer.
     */
    public static Optional<JetpackFlight.ThrustResult> tryThrust(ItemCharge charge) {
        Objects.requireNonNull(charge, "charge");
        if (!charge.remove(JetpackSpec.THRUST_COST)) {
            return Optional.empty();
        }
        return Optional.of(new JetpackFlight.ThrustResult(THRUST, 0.2d, charge.stored()));
    }

    public static ItemCharge fullCharge() {
        return new ItemCharge(CAPACITY, CAPACITY);
    }
}
