package io.github.imazere.advancedtech.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.tick.TickingMachine;

/** No-op ticker so placeable marker blocks (Command Hub Engine) stay in WorldMachineTracker. */
public final class IdleMarkerLogic implements TickingMachine {
    private final String name;
    private int ticks;

    public IdleMarkerLogic(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public String name() {
        return name;
    }

    public int ticks() {
        return ticks;
    }

    @Override
    public int tick() {
        ticks++;
        return 0;
    }
}
