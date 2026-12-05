package io.github.imazere.dynatech.world;

import java.util.Objects;

import io.github.imazere.dynatech.machines.EnvironmentAwareMillLogic;
import io.github.imazere.dynatech.machines.HydroTurbineLogic;
import io.github.imazere.dynatech.machines.WaterMillLogic;
import io.github.imazere.dynatech.machines.WindMillLogic;
import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;
import io.github.imazere.slimefun.api.world.StaticWorldEnvironmentView;
import io.github.imazere.slimefun.api.world.WorldEnvironmentView;

/**
 * Demo / test wiring of hydro and weather generators against {@link WorldEnvironmentView}.
 *
 * <p>Prototype catalog tickers in {@code MachineBehaviors} stay env-agnostic; these nodes exercise
 * the core world API for water/sky/weather gating.
 */
public final class DynaEnvironmentWiring {
    private final WorldEnvironmentView world;
    private final EnvironmentAwareMillLogic waterMill;
    private final EnvironmentAwareMillLogic hydroTurbine;
    private final EnvironmentAwareMillLogic windMill;
    private final EnvironmentAwareMillLogic weatherMill;
    private final EnvironmentAwareMillLogic solarMill;

    private DynaEnvironmentWiring(
            WorldEnvironmentView world,
            EnvironmentAwareMillLogic waterMill,
            EnvironmentAwareMillLogic hydroTurbine,
            EnvironmentAwareMillLogic windMill,
            EnvironmentAwareMillLogic weatherMill,
            EnvironmentAwareMillLogic solarMill) {
        this.world = world;
        this.waterMill = waterMill;
        this.hydroTurbine = hydroTurbine;
        this.windMill = windMill;
        this.weatherMill = weatherMill;
        this.solarMill = solarMill;
    }

    public static DynaEnvironmentWiring register(SlimefunApi api) {
        return register(api, defaultWorld());
    }

    public static DynaEnvironmentWiring register(SlimefunApi api, WorldEnvironmentView world) {
        Objects.requireNonNull(api, "api");
        Objects.requireNonNull(world, "world");

        EnergyNode water = EnergyNode.create(EnergyNodeType.GENERATOR, 5_000L);
        api.energy().addNode(water);
        EnvironmentAwareMillLogic waterMill =
                new EnvironmentAwareMillLogic(
                        water,
                        world,
                        0,
                        64,
                        0,
                        EnvironmentAwareMillLogic.Mode.WATER,
                        WaterMillLogic.ENERGY_PER_TICK);
        api.ticker().register(waterMill);

        EnergyNode hydro = EnergyNode.create(EnergyNodeType.GENERATOR, 16_000L);
        api.energy().addNode(hydro);
        EnvironmentAwareMillLogic hydroTurbine =
                new EnvironmentAwareMillLogic(
                        hydro,
                        world,
                        2,
                        64,
                        0,
                        EnvironmentAwareMillLogic.Mode.HYDRO,
                        HydroTurbineLogic.ENERGY_PER_TICK);
        api.ticker().register(hydroTurbine);

        EnergyNode wind = EnergyNode.create(EnergyNodeType.GENERATOR, 5_000L);
        api.energy().addNode(wind);
        EnvironmentAwareMillLogic windMill =
                new EnvironmentAwareMillLogic(
                        wind,
                        world,
                        4,
                        80,
                        0,
                        EnvironmentAwareMillLogic.Mode.WIND,
                        WindMillLogic.ENERGY_PER_TICK);
        api.ticker().register(windMill);

        EnergyNode weather = EnergyNode.create(EnergyNodeType.GENERATOR, 8_000L);
        api.energy().addNode(weather);
        EnvironmentAwareMillLogic weatherMill =
                new EnvironmentAwareMillLogic(
                        weather,
                        world,
                        6,
                        80,
                        0,
                        EnvironmentAwareMillLogic.Mode.WEATHER,
                        32L);
        api.ticker().register(weatherMill);

        EnergyNode solar = EnergyNode.create(EnergyNodeType.GENERATOR, 8_000L);
        api.energy().addNode(solar);
        EnvironmentAwareMillLogic solarMill =
                new EnvironmentAwareMillLogic(
                        solar,
                        world,
                        8,
                        80,
                        0,
                        EnvironmentAwareMillLogic.Mode.SOLAR,
                        48L);
        api.ticker().register(solarMill);

        return new DynaEnvironmentWiring(
                world, waterMill, hydroTurbine, windMill, weatherMill, solarMill);
    }

    public static StaticWorldEnvironmentView defaultWorld() {
        StaticWorldEnvironmentView world = new StaticWorldEnvironmentView("minecraft:overworld");
        world.setCell(1, 64, 0, StaticWorldEnvironmentView.Cell.water());
        world.setCell(2, 64, 1, StaticWorldEnvironmentView.Cell.water());
        world.setCell(2, 64, -1, StaticWorldEnvironmentView.Cell.water());
        world.setCell(4, 80, 0, StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true));
        world.setCell(6, 80, 0, StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true));
        world.setCell(
                8,
                80,
                0,
                StaticWorldEnvironmentView.Cell.EMPTY.withSeeSky(true).withLight(15));
        world.raining(true);
        return world;
    }

    public WorldEnvironmentView world() {
        return world;
    }

    public EnvironmentAwareMillLogic waterMill() {
        return waterMill;
    }

    public EnvironmentAwareMillLogic hydroTurbine() {
        return hydroTurbine;
    }

    public EnvironmentAwareMillLogic windMill() {
        return windMill;
    }

    public EnvironmentAwareMillLogic weatherMill() {
        return weatherMill;
    }

    public EnvironmentAwareMillLogic solarMill() {
        return solarMill;
    }
}
