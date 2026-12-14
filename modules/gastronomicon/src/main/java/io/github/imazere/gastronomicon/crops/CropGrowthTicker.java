package io.github.imazere.gastronomicon.crops;

import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical ticker kept for registration; real growth is {@link GastroCropGrowthGameEvents} with a
 * light check.
 */
public final class CropGrowthTicker implements TickingMachine {
    @Override
    public int tick() {
        return 0;
    }
}
