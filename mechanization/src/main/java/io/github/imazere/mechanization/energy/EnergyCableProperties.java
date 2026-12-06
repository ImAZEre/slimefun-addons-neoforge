package io.github.imazere.mechanization.energy;

/**
 * Per-edge cable metadata for multi-hop energy transfer (datapack {@code energy.transfer_rate}).
 *
 * @param throughput maximum SF energy that may cross this edge in one transfer
 * @param resistance loss factor in {@code [0, 1)}; delivered ≈ amount × ∏(1 − resistance)
 */
public record EnergyCableProperties(long throughput, double resistance) {
    /** Unlimited throughput, no loss (machine↔machine or super-conductive). */
    public static final EnergyCableProperties SUPER =
            new EnergyCableProperties(Long.MAX_VALUE, 0.0);

    /** Conductive cable: datapack rate 2048 with light loss. */
    public static final EnergyCableProperties CONDUCTIVE = new EnergyCableProperties(2_048L, 0.01);

    /** Copper cable: datapack rate 256 with higher loss. */
    public static final EnergyCableProperties COPPER = new EnergyCableProperties(256L, 0.05);

    /** Direct machine link (no cable intermediate). */
    public static final EnergyCableProperties DIRECT = new EnergyCableProperties(Long.MAX_VALUE, 0.0);

    public EnergyCableProperties {
        if (throughput < 0) {
            throw new IllegalArgumentException("throughput must be >= 0");
        }
        if (resistance < 0.0 || resistance >= 1.0) {
            throw new IllegalArgumentException("resistance must be in [0, 1)");
        }
    }

    public static EnergyCableProperties of(long throughput, double resistance) {
        return new EnergyCableProperties(throughput, resistance);
    }
}
