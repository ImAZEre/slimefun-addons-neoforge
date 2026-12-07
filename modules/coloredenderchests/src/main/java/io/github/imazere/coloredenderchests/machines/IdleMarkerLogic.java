package io.github.imazere.coloredenderchests.machines;

import java.util.Objects;

import io.github.imazere.slimefun.api.tick.TickingMachine;

/** Placeable no-op marker (PORT_ONLY linker / structure hooks). */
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
