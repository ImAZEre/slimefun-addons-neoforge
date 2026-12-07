package io.github.imazere.mechanization.gadgets;

import java.util.List;
import java.util.Objects;

import io.github.imazere.mechanization.items.Gadgets;
import io.github.imazere.slimefun.api.item.ItemCharge;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Modular drill break-speed / charge drain for {@link Gadgets#DRILL}.
 *
 * <p>Each successful block break drains charge and reports a break-speed multiplier used by
 * listeners / NeoForge tool events. Mining-area=1 adds the four cardinal neighbor offsets for a
 * 3×1 cross (center already broken by the vanilla event).
 */
public final class MechDrillLogic {
    public static final float CAPACITY = 100f;
    public static final float COST_PER_BREAK = 0.5f;
    /** Extra charge per area-mine neighbor. */
    public static final float COST_PER_AREA_NEIGHBOR = 0.25f;
    /** Multiplier vs vanilla diamond pick (datapack-scaled). */
    public static final float BREAK_SPEED = 2.5f;

    /** Relative XZ offsets for mining_area=1 (excluding the broken center block). */
    public static final List<int[]> AREA_MINE_OFFSETS =
            List.of(new int[] {1, 0, 0}, new int[] {-1, 0, 0}, new int[] {0, 0, 1}, new int[] {0, 0, -1});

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

    /**
     * Attempts an area-mine break: drains center cost plus one neighbor quantum per offset that
     * still has charge. Returns how many neighbor blocks should also break (0–4).
     */
    public static int tryAreaMine(ItemCharge charge) {
        Objects.requireNonNull(charge, "charge");
        if (tryBreak(charge) <= 0f) {
            return 0;
        }
        int neighbors = 0;
        for (int i = 0; i < AREA_MINE_OFFSETS.size(); i++) {
            if (!charge.remove(COST_PER_AREA_NEIGHBOR)) {
                break;
            }
            neighbors++;
        }
        return neighbors;
    }

    public static ItemCharge fullCharge() {
        return new ItemCharge(CAPACITY, CAPACITY);
    }
}
