package io.github.imazere.dynatech.machines;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.inventory.BlockMenu;
import io.github.imazere.slimefun.api.inventory.LogicalItemStack;
import io.github.imazere.slimefun.api.machine.MachineLocation;
import io.github.imazere.slimefun.api.tick.TickingMachine;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Area-effect tickers: weather writes world rain/thunder; other machines apply zone FX via
 * {@link DynaAreaEffectHooks}.
 */
public final class AreaEffectLogic implements TickingMachine {
    public enum Kind {
        WEATHER,
        ANTIGRAVITY,
        POTION_SPRINKLER,
        BARBED_WIRE,
        EXTERNAL_HEATER
    }

  public enum WeatherMode {
    CLEAR("minecraft:sunflower"),
    RAIN("minecraft:lilac", "minecraft:water_bucket"),
    THUNDER("minecraft:creeper_head", "minecraft:gunpowder");

    private final String[] catalysts;

    WeatherMode(String... catalysts) {
      this.catalysts = catalysts;
    }

    public static Optional<WeatherMode> fromStack(LogicalItemStack stack) {
      if (stack.isEmpty()) {
        return Optional.empty();
      }
      Optional<String> vanilla = stack.vanillaItemId();
      if (vanilla.isEmpty()) {
        return Optional.empty();
      }
      for (WeatherMode mode : values()) {
        for (String id : mode.catalysts) {
          if (id.equals(vanilla.get())) {
            return Optional.of(mode);
          }
        }
      }
      return Optional.empty();
    }
  }

  private final String key;
  private final Kind kind;
  private final EnergyNode energy;
  private final long energyPerTick;
  private final int ticksPerCycle;
  private final Supplier<Optional<BlockMenu>> menu;
  private final Supplier<WorldEnvironmentView> environment;
  private final Supplier<MachineLocation> location;
  private final int weatherSlot;
  private final int radius;
  private int progress;
  private int cycles;
  private int effectApplications;
  private WeatherMode lastWeather;

  public AreaEffectLogic(
      String key,
      Kind kind,
      EnergyNode energy,
      long energyPerTick,
      int ticksPerCycle,
      Supplier<Optional<BlockMenu>> menu,
      Supplier<WorldEnvironmentView> environment,
      Supplier<MachineLocation> location,
      int weatherSlot,
      int radius) {
    this.key = Objects.requireNonNull(key, "key");
    this.kind = Objects.requireNonNull(kind, "kind");
    this.energy = Objects.requireNonNull(energy, "energy");
    this.energyPerTick = energyPerTick;
    this.ticksPerCycle = Math.max(1, ticksPerCycle);
    this.menu = Objects.requireNonNull(menu, "menu");
    this.environment = Objects.requireNonNull(environment, "environment");
    this.location = Objects.requireNonNull(location, "location");
    this.weatherSlot = weatherSlot;
    this.radius = Math.max(1, radius);
  }

  public String key() {
    return key;
  }

  public Kind kind() {
    return kind;
  }

  public EnergyNode energy() {
    return energy;
  }

  public int cycles() {
    return cycles;
  }

  public int effectApplications() {
    return effectApplications;
  }

  public Optional<WeatherMode> lastWeather() {
    return Optional.ofNullable(lastWeather);
  }

  @Override
  public int tick() {
    if (energy.extract(energyPerTick) < energyPerTick) {
      return 0;
    }
    if (kind == Kind.WEATHER) {
      return tickWeather();
    }
    progress++;
    if (progress >= ticksPerCycle) {
      progress = 0;
      cycles++;
      BlockMenu blockMenu = menu.get().orElse(null);
      effectApplications +=
          DynaAreaEffectHooks.apply(kind, location.get(), radius, blockMenu);
    }
    return 1;
  }

  private int tickWeather() {
    Optional<BlockMenu> live = menu.get();
    if (live.isEmpty()) {
      return 1;
    }
    LogicalItemStack catalyst = live.get().get(weatherSlot);
    Optional<WeatherMode> mode = WeatherMode.fromStack(catalyst);
    if (mode.isEmpty()) {
      return 1;
    }
    WorldEnvironmentView world = environment.get();
  boolean changed =
        switch (mode.get()) {
          case CLEAR -> {
            if (world.isRaining() || world.isThundering()) {
              yield world.setWeather(false, false);
            }
            yield false;
          }
          case RAIN -> {
            if (!world.isRaining() || world.isThundering()) {
              yield world.setWeather(true, false);
            }
            yield false;
          }
          case THUNDER -> {
            if (!world.isThundering()) {
              yield world.setWeather(true, true);
            }
            yield false;
          }
        };
    if (changed) {
      cycles++;
      lastWeather = mode.get();
    }
    return 1;
  }
}