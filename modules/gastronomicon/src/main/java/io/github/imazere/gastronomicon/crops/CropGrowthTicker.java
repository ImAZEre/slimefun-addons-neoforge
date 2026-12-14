package io.github.imazere.gastronomicon.crops;

import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Advances planted gastro crop maturity on the global Slimefun ticker. */
public final class CropGrowthTicker implements TickingMachine {
    @Override
    public int tick() {
        CropGrowthTracker.tickGrowth();
        return 1;
    }
}