package io.github.imazere.mechanization.gadgets;

import java.util.Objects;

import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.slimefun.api.item.ItemCharge;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Modular drill break-speed / charge drain for {@link Gadgets#DRILL}.
 *
 * <p>Each successful block break drains charge and reports a break-speed multiplier used by
 * listeners / NeoForge tool events.
 */
public final class MechDrillLogic {
    public static final float CAPACITY = 100f;
    public static final float COST_PER_BREAK = 0.5f;
    /** Multiplier vs vanilla diamond pick (datapack-scaled). */
    public static final float BREAK_SPEED = 2.5f;

    private MechDrillLogic() {}

    public static boolean isDrill(SlimefunItemId id) {
        return Gadgets.DRILL.equals(Objects.requireNonNull(id, "id"));
    }

    /**
     * @return break-speed multiplier when charge was available; {@code 0} when empty
     */
    public static float tryBreak(ItemCharge charge) {
        Objects.requireNonNull(charge, "charge");
        if (!charge.remove(COST_PER_BREAK)) {
            return 0f;
        }
        return BREAK_SPEED;
    }

    public static ItemCharge fullCharge() {
        return new ItemCharge(CAPACITY, CAPACITY);
    }
}
