package io.github.imazere.fluffymachines.machines;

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
    public static final long DUST_FABRICATOR_CAPACITY = 5_000L;
    public static final long CHARGING_BENCH_CAPACITY = 10_000L;
    public static final long GENERATOR_CORE_CAPACITY = 8_000L;
    public static final long WATER_SPRINKLER_CAPACITY = 1_000L;

    private final List<Object> behaviors = new ArrayList<>();
    private DustFabricatorLogic dustFabricator;
    private ChargingBenchLogic chargingBench;
    private GeneratorCoreLogic generatorCore;
    private WaterSprinklerLogic waterSprinkler;

    public DustFabricatorLogic dustFabricator() {
        return dustFabricator;
    }

    public ChargingBenchLogic chargingBench() {
        return chargingBench;
    }

    public GeneratorCoreLogic generatorCore() {
        return generatorCore;
    }

    public WaterSprinklerLogic waterSprinkler() {
        return waterSprinkler;
    }

    public List<Object> behaviors() {
        return Collections.unmodifiableList(behaviors);
    }

    public static MachineBehaviors register(SlimefunApi api) {
        MachineBehaviors pack = new MachineBehaviors();

        EnergyNode dust = EnergyNode.create(EnergyNodeType.CONSUMER, DUST_FABRICATOR_CAPACITY);
        api.energy().addNode(dust);
        pack.dustFabricator = new DustFabricatorLogic(dust);
        api.ticker().register(pack.dustFabricator);
        pack.behaviors.add(pack.dustFabricator);

        EnergyNode bench = EnergyNode.create(EnergyNodeType.CONSUMER, CHARGING_BENCH_CAPACITY);
        api.energy().addNode(bench);
        pack.chargingBench = new ChargingBenchLogic(bench);
        api.ticker().register(pack.chargingBench);
        pack.behaviors.add(pack.chargingBench);

        EnergyNode generator = EnergyNode.create(EnergyNodeType.GENERATOR, GENERATOR_CORE_CAPACITY);
        api.energy().addNode(generator);
        pack.generatorCore = new GeneratorCoreLogic(generator);
        api.ticker().register(pack.generatorCore);
        pack.behaviors.add(pack.generatorCore);

        EnergyNode sprinkler = EnergyNode.create(EnergyNodeType.CONSUMER, WATER_SPRINKLER_CAPACITY);
        api.energy().addNode(sprinkler);
        pack.waterSprinkler = new WaterSprinklerLogic(sprinkler);
        api.ticker().register(pack.waterSprinkler);
        pack.behaviors.add(pack.waterSprinkler);

        return pack;
    }
}
