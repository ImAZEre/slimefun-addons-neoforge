package io.github.imazere.dynatech.machines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.imazere.slimefun.api.SlimefunApi;
import io.github.imazere.slimefun.api.energy.EnergyNode;
import io.github.imazere.slimefun.api.energy.EnergyNodeType;

/**
 * Wires deepen-slice machine logics into the core ticker + energy network.
 *
 * <p>Call {@link #register(SlimefunApi)} once during content registration. Returns the live
 * behavior handles for tests; world placement still does not auto-spawn instances.
 */
public final class MachineBehaviors {
    public static final long WATER_MILL_CAPACITY = 5_000L;
    public static final long WIND_MILL_CAPACITY = 5_000L;
    public static final long HYDRO_TURBINE_CAPACITY = 16_000L;
    public static final long GROWTH_CHAMBER_CAPACITY = 8_000L;
    public static final long GROWTH_CHAMBER_MK2_CAPACITY = 12_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private WaterMillLogic waterMill;
    private WindMillLogic windMill;
    private HydroTurbineLogic hydroTurbine;
    private GrowthChamberLogic growthChamber;
    private GrowthChamberLogic growthChamberMk2;

    public WaterMillLogic waterMill() {
        return waterMill;
    }

    public WindMillLogic windMill() {
        return windMill;
    }

    public HydroTurbineLogic hydroTurbine() {
        return hydroTurbine;
    }

    public GrowthChamberLogic growthChamber() {
        return growthChamber;
    }

    public GrowthChamberLogic growthChamberMk2() {
        return growthChamberMk2;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode water = EnergyNode.create(EnergyNodeType.GENERATOR, WATER_MILL_CAPACITY);
        api.energy().addNode(water);
        pack.waterMill = new WaterMillLogic(water);
        api.ticker().register(pack.waterMill);
        pack.behaviors.add(pack.waterMill);

        EnergyNode wind = EnergyNode.create(EnergyNodeType.GENERATOR, WIND_MILL_CAPACITY);
        api.energy().addNode(wind);
        pack.windMill = new WindMillLogic(wind);
        api.ticker().register(pack.windMill);
        pack.behaviors.add(pack.windMill);

        EnergyNode hydro = EnergyNode.create(EnergyNodeType.GENERATOR, HYDRO_TURBINE_CAPACITY);
        api.energy().addNode(hydro);
        pack.hydroTurbine = new HydroTurbineLogic(hydro);
        api.ticker().register(pack.hydroTurbine);
        pack.behaviors.add(pack.hydroTurbine);

        EnergyNode growth = EnergyNode.create(EnergyNodeType.CONSUMER, GROWTH_CHAMBER_CAPACITY);
        api.energy().addNode(growth);
        pack.growthChamber = GrowthChamberLogic.mk1(growth);
        api.ticker().register(pack.growthChamber);
        pack.behaviors.add(pack.growthChamber);

        EnergyNode growthMk2 = EnergyNode.create(EnergyNodeType.CONSUMER, GROWTH_CHAMBER_MK2_CAPACITY);
        api.energy().addNode(growthMk2);
        pack.growthChamberMk2 = GrowthChamberLogic.mk2(growthMk2);
        api.ticker().register(pack.growthChamberMk2);
        pack.behaviors.add(pack.growthChamberMk2);

        return pack;
    }
}
