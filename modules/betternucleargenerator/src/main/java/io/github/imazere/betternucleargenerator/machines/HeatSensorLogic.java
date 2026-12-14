package io.github.imazere.betternucleargenerator.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Supplier;

import io.github.imazere.betternucleargenerator.items.UpstreamReactor;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.machine.PlacedMachine;
import io.github.imazere.slimefun.api.machine.WorldMachineTracker;
import io.github.imazere.slimefun.api.tick.TickingMachine;

/**
 * Upstream heat sensor: when linked {@link ReactorCoreLogic} temperature exceeds {@link #HEAT_THRESHOLD},
 * emits strong redstone (signal 15).
 */
public final class HeatSensorLogic implements TickingMachine {
  /** Upstream ReactorCore high-heat warning / redstone output threshold. */
  public static final long HEAT_THRESHOLD = 5600L;

  private final Supplier<MachineLocation> self;
  private final WorldMachineTracker machines;
  private int redstoneOutput;

  public HeatSensorLogic(Supplier<MachineLocation> self, WorldMachineTracker machines) {
    this.self = Objects.requireNonNull(self, "self");
    this.machines = Objects.requireNonNull(machines, "machines");
  }

  public int redstoneOutput() {
    return redstoneOutput;
  }

  public boolean highHeat() {
    return redstoneOutput > 0;
  }

  @Override
  public int tick() {
    MachineLocation here = self.get();
    long temp = findCoreTemperature(here).orElse(0L);
    redstoneOutput = temp > HEAT_THRESHOLD ? 15 : 0;
    return redstoneOutput > 0 ? 1 : 0;
  }

  private Optional<Long> findCoreTemperature(MachineLocation here) {
    for (int dx = -6; dx <= 6; dx++) {
      for (int dy = -6; dy <= 6; dy++) {
        for (int dz = -6; dz <= 6; dz++) {
          Optional<MachineLocation> candidate = here.offset(dx, dy, dz);
          if (candidate.isEmpty()) {
            continue;
          }
          Optional<PlacedMachine> placed = machines.get(candidate.get());
          if (placed.isEmpty() || !UpstreamReactor.REACTOR_CORE.equals(placed.get().itemId())) {
            continue;
          }
          Optional<TickingMachine> logic = placed.get().logic();
          if (logic.isPresent() && logic.get() instanceof ReactorCoreLogic core) {
            return Optional.of(core.temperature());
          }
        }
      }
    }
    return Optional.empty();
  }
}