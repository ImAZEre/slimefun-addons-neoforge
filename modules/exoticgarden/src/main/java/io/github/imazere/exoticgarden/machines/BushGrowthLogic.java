package io.github.imazere.exoticgarden.machines;

import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical bush growth ticker: advances growth each tick with no energy cost.
 *
 * <p>After {@link #TICKS_PER_HARVEST} ticks, increments {@link #harvestReady()}. World BlockEntity /
 * harvest listeners remain TODO; this exercises core {@link TickingMachine}.
 */
public final class BushGrowthLogic implements TickingMachine {
    public static final int TICKS_PER_HARVEST = 40;

    private final SlimefunItemId bushId;
    private int progress;
    private int harvestReady;

    public BushGrowthLogic(SlimefunItemId bushId) {
        this.bushId = bushId;
    }

    public SlimefunItemId bushId() {
        return bushId;
    }

    public int progress() {
        return progress;
    }

    public int harvestReady() {
        return harvestReady;
    }

    /** Consumes one ripe harvest cycle (world interact harvest). */
    public boolean consumeHarvest() {
        if (harvestReady <= 0) {
            return false;
        }
        harvestReady--;
        return true;
    }

    @Override
    public int tick() {
        progress++;
        if (progress >= TICKS_PER_HARVEST) {
            progress = 0;
            harvestReady++;
        }
        return 1;
    }
}
