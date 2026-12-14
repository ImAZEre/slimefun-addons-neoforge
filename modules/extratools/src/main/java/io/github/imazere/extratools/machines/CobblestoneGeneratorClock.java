package io.github.imazere.extratools.machines;

import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Shared upstream-style cadence for all cobblestone generators (every 2 global ticks). */
public final class CobblestoneGeneratorClock implements TickingMachine {
    private static int decrement = 2;

    private CobblestoneGeneratorClock() {}

    public static CobblestoneGeneratorClock instance() {
        return Holder.INSTANCE;
    }

    public static boolean ready() {
        return decrement == 2;
    }

    @Override
    public int tick() {
        if (decrement == 1) {
            decrement = 2;
            return 0;
        }
        decrement--;
        return 0;
    }

    private static final class Holder {
        static final CobblestoneGeneratorClock INSTANCE = new CobblestoneGeneratorClock();
    }
}