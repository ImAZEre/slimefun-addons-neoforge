package io.github.imazere.slimefunwarfare.machines;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Logical Bullet Press: drains SF energy each tick and produces rounds on a cadence.
 *
 * <p>World BlockEntity / inventory wiring is still TODO; this exercises core
 * {@link TickingMachine} + {@link EnergyNode} APIs.
 */
public final class BulletPressLogic implements TickingMachine {
    public static final long ENERGY_PER_TICK = 40L;
    public static final int TICKS_PER_ROUND = 10;

    private final EnergyNode energy;
    private int progress;
    private int roundsProduced;
    private int menuCrafts;
    private volatile boolean menuHookRegistered;

    public BulletPressLogic(EnergyNode energy) {
        this.energy = energy;
    }

    public void markMenuHook() {
        menuHookRegistered = true;
    }

    public boolean menuHookRegistered() {
        return menuHookRegistered;
    }

    public void recordCraft(io.github.imazere.slimefun.api.item.SlimefunItemId result) {
        menuCrafts++;
        roundsProduced++;
    }

    public int menuCrafts() {
        return menuCrafts;
    }

    public EnergyNode energy() {
        return energy;
    }

    public int roundsProduced() {
        return roundsProduced;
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
        if (progress >= TICKS_PER_ROUND) {
            progress = 0;
            roundsProduced++;
        }
        return 1;
    }
}
