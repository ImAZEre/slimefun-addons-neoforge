package io.github.imazere.slimefunwarfare.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

public final class AirLiquefierLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 64L;
    public static final int TICKS_PER_BATCH = 5;

    private final EnergyNode energy;
    private int progress;
    private int liquidAirProduced;
    private int menuCrafts;
    private volatile boolean menuHookRegistered;

    public AirLiquefierLogic(EnergyNode energy) {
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

    public int liquidAirProduced() {
        return liquidAirProduced;
    }

    public int menuCrafts() {
        return menuCrafts;
    }

    public void recordMenuCraft(io.github.imazere.slimefun.api.item.SlimefunItemId result) {
        menuCrafts++;
        liquidAirProduced++;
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
        if (progress >= TICKS_PER_BATCH) {
            progress = 0;
            liquidAirProduced++;
        }
        return 1;
    }
}
