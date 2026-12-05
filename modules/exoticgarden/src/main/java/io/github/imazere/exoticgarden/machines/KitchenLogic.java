package io.github.imazere.exoticgarden.machines;

import io.github.imazere.exoticgarden.items.Tools;
import io.github.imazere.slimefun.api.item.SlimefunItemId;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Kitchen processor: advances craft progress with no energy cost.
 *
 * <p>After {@link #TICKS_PER_CRAFT} ticks, increments {@link #craftsCompleted()}. World multiblock
 * interaction / furnace output remain TODO.
 */
public final class KitchenLogic implements TickingMachine {
    public static final int TICKS_PER_CRAFT = 20;

    private final SlimefunItemId machineId;
    private int progress;
    private int craftsCompleted;

    public KitchenLogic() {
        this.machineId = Tools.KITCHEN;
    }

    public SlimefunItemId machineId() {
        return machineId;
    }

    public int progress() {
        return progress;
    }

    public int craftsCompleted() {
        return craftsCompleted;
    }

    @Override
    public int tick() {
        progress++;
        if (progress >= TICKS_PER_CRAFT) {
            progress = 0;
            craftsCompleted++;
        }
        return 1;
    }
}
