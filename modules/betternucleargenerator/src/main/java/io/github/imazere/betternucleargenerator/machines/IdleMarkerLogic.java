package io.github.imazere.betternucleargenerator.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Placeable marker so {@code WorldMachineTracker} neighbor scans can see structure / cargo blocks.
 */
public final class IdleMarkerLogic implements TickingMachine {
    private final String name;

    public IdleMarkerLogic(String name) {
        this.name = Objects.requireNonNull(name, "name");
    }

    public String name() {
        return name;
    }

    @Override
    public int tick() {
        return 0;
    }
}
