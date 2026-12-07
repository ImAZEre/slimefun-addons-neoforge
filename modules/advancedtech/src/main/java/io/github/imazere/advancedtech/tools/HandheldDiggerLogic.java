package io.github.imazere.advancedtech.tools;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import io.github.imazere.advancedtech.items.UpstreamBaseItems;
import io.github.imazere.slimefun.api.item.SlimefunItemId;

/**
 * Area-break offsets for AdvancedTech handheld diggers.
 *
 * <p>Mirrors upstream ExplosiveTool4x4 / 5x5 / 7x7 ranges (center block excluded — broken by the
 * primary break event).
 */
public final class HandheldDiggerLogic {
    public record Offset(int dx, int dy, int dz) {}

    private HandheldDiggerLogic() {}

    public static boolean isDigger(SlimefunItemId id) {
        return UpstreamBaseItems.HANDHELD_DIGGER_1.equals(id)
                || UpstreamBaseItems.HANDHELD_DIGGER_2.equals(id)
                || UpstreamBaseItems.HANDHELD_DIGGER_3.equals(id);
    }

    /** Half-extent / max absolute offset for display; digger1 uses an asymmetric 4-wide box. */
    public static int radiusHint(SlimefunItemId id) {
        Objects.requireNonNull(id, "id");
        if (UpstreamBaseItems.HANDHELD_DIGGER_1.equals(id)) {
            return 2;
        }
        if (UpstreamBaseItems.HANDHELD_DIGGER_2.equals(id)) {
            return 2;
        }
        if (UpstreamBaseItems.HANDHELD_DIGGER_3.equals(id)) {
            return 3;
        }
        throw new IllegalArgumentException("not a digger: " + id);
    }

    public static List<Offset> offsets(SlimefunItemId id) {
        Objects.requireNonNull(id, "id");
        if (UpstreamBaseItems.HANDHELD_DIGGER_1.equals(id)) {
            // Upstream ExplosiveTool4x4: x/y/z in [-2, 1]
            return box(-2, 1, -2, 1, -2, 1);
        }
        if (UpstreamBaseItems.HANDHELD_DIGGER_2.equals(id)) {
            // Upstream ExplosiveTool5x5: x/y/z in [-2, 2]
            return box(-2, 2, -2, 2, -2, 2);
        }
        if (UpstreamBaseItems.HANDHELD_DIGGER_3.equals(id)) {
            // Upstream ExplosiveTool7x7: radius 3
            return box(-3, 3, -3, 3, -3, 3);
        }
        throw new IllegalArgumentException("not a digger: " + id);
    }

    private static List<Offset> box(int minX, int maxX, int minY, int maxY, int minZ, int maxZ) {
        List<Offset> out = new ArrayList<>();
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    if (x == 0 && y == 0 && z == 0) {
                        continue;
                    }
                    out.add(new Offset(x, y, z));
                }
            }
        }
        return List.copyOf(out);
    }
}
