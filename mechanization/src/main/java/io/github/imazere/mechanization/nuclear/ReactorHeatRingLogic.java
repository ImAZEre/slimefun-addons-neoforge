package io.github.imazere.mechanization.nuclear;

/**
 * Radial heat-ring dump thresholds from datapack {@code reactor_core.mcfunction}.
 *
 * <pre>
 * ring 1 (heat &gt;= 102): (heat-80)/90 shared across 4 cardinal neighbors
 * ring 2 (heat &gt;= 315): (heat-300)/120 style dump across ring-2 cells
 * ring 3 (heat &gt;= 609): (heat-600)/110 style dump across ring-3 cells
 * </pre>
 */
public final class ReactorHeatRingLogic {
    public static final int RING1_THRESHOLD = 102;
    public static final int RING2_THRESHOLD = 315;
    public static final int RING3_THRESHOLD = 609;

    private int ring1Dumped;
    private int ring2Dumped;
    private int ring3Dumped;
    private int lastTotalDump;

    public int ring1Dumped() {
        return ring1Dumped;
    }

    public int ring2Dumped() {
        return ring2Dumped;
    }

    public int ring3Dumped() {
        return ring3Dumped;
    }

    public int lastTotalDump() {
        return lastTotalDump;
    }

    /**
     * Computes heat removed by active rings for the current core heat value.
     *
     * @return total heat to subtract (does not mutate {@code heat} itself)
     */
    public int dumpForHeat(int heat) {
        int total = 0;
        // Datapack formulas are per-ring totals (then shared across neighbor cells).
        if (heat >= RING1_THRESHOLD) {
            int dump = Math.max(1, (heat - 80) / 90);
            ring1Dumped += dump;
            total += dump;
        }
        if (heat >= RING2_THRESHOLD) {
            int dump = Math.max(1, (heat - 300) / 120);
            ring2Dumped += dump;
            total += dump;
        }
        if (heat >= RING3_THRESHOLD) {
            int dump = Math.max(1, (heat - 600) / 110);
            ring3Dumped += dump;
            total += dump;
        }
        // Upstream always bleeds 3 heat after rings.
        if (heat > 20) {
            total += 3;
        }
        lastTotalDump = total;
        return total;
    }

    public int activeRingCount(int heat) {
        int n = 0;
        if (heat >= RING1_THRESHOLD) {
            n++;
        }
        if (heat >= RING2_THRESHOLD) {
            n++;
        }
        if (heat >= RING3_THRESHOLD) {
            n++;
        }
        return n;
    }
}
