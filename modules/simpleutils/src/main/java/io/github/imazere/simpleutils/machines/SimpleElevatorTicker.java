package io.github.imazere.simpleutils.machines;

import java.util.Objects;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/** Per-placed-elevator camouflage ticker backed by {@link WorldEnvironmentView}. */
public final class SimpleElevatorTicker implements TickingMachine {
    private final MachineLocation location;
    private final Supplier<WorldEnvironmentView> environment;
    private final int minY;
    private int ticks;

    public SimpleElevatorTicker(MachineLocation location, Supplier<WorldEnvironmentView> environment, int minY) {
        this.location = Objects.requireNonNull(location, "location");
        this.environment = Objects.requireNonNull(environment, "environment");
        this.minY = minY;
    }

    @Override
    public int tick() {
        ticks++;
        SimpleElevatorLogic.tickCamouflage(
                environment.get(),
                location.x().orElse(0),
                location.y().orElse(64),
                location.z().orElse(0),
                ticks,
                minY);
        return 1;
    }
}