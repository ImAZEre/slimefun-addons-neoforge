package io.github.imazere.slimefunwarfare.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Explosive Synthesizer: drains SF energy each tick and produces charges on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class ExplosiveSynthesizerLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 80L;
    public static final int TICKS_PER_CHARGE = 20;

    private final EnergyNode energy;
    private int progress;
    private int chargesProduced;
    private int menuCrafts;
    private volatile boolean menuHookRegistered;

    public ExplosiveSynthesizerLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public void markMenuHook() {
        menuHookRegistered = true;
    }

    public boolean menuHookRegistered() {
        return menuHookRegistered;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int chargesProduced() {
        return chargesProduced;
    }

    public int menuCrafts() {
        return menuCrafts;
    }

    public void recordMenuCraft(io.github.imazere.slimefun.api.item.SlimefunItemId result) {
        menuCrafts++;
        chargesProduced++;
    }

    public int progress() {
        return progress;
    }

    @Override
    public int tick() {
        if (energy.extract(ENERGY_PER_TICK) < ENERGY_PER_TICK) {
            return 0;
        }
        progress++;
        if (progress >= TICKS_PER_CHARGE) {
            progress = 0;
            chargesProduced++;
        }
        return 1;
    }
}
