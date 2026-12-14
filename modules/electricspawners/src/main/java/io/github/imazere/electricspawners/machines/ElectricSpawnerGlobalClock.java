package io.github.imazere.electricspawners.machines;

import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Shared upstream {@code uniqueTick} counter for all electric spawners (spawn attempt every 3 ticks). */
public final class ElectricSpawnerGlobalClock implements TickingMachine {
    private static int lifetime;

    private ElectricSpawnerGlobalClock() {}

    public static int lifetime() {
        return lifetime;
    }

    public static ElectricSpawnerGlobalClock instance() {
        return Holder.INSTANCE;
    }

    @Override
    public int tick() {
        lifetime++;
        return 0;
    }

    private static final class Holder {
        static final ElectricSpawnerGlobalClock INSTANCE = new ElectricSpawnerGlobalClock();
    }
}