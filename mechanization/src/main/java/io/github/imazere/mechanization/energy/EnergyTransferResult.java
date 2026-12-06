package io.github.imazere.mechanization.energy;

/**
 * Outcome of a (possibly multi-hop) energy transfer with cable-loss accounting.
 *
 * @param requested caller-requested amount
 * @param extracted energy removed from the source
 * @param delivered energy inserted into the sink
 * @param lost energy destroyed by cable resistance along the path
 * @param hops number of edges traversed (0 when from == to)
 */
public record EnergyTransferResult(long requested, long extracted, long delivered, long lost, int hops) {
    public static final EnergyTransferResult NONE = new EnergyTransferResult(0, 0, 0, 0, 0);

    public EnergyTransferResult {
        if (requested < 0 || extracted < 0 || delivered < 0 || lost < 0 || hops < 0) {
            throw new IllegalArgumentException("amounts and hops must be >= 0");
        }
    }

    public boolean moved() {
        return extracted > 0;
    }
}
